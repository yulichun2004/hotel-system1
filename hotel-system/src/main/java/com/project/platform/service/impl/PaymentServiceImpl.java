package com.project.platform.service.impl;

import com.project.platform.dto.PatmentDTO;
import com.project.platform.entity.*;
import com.project.platform.exception.CustomException;
import com.project.platform.mapper.*;
import com.project.platform.service.OrderInfoService;
import com.project.platform.service.PaymentService;
import com.project.platform.utils.CurrentUserThreadLocal;
import jakarta.annotation.Resource;
import org.aspectj.weaver.ast.Or;
import org.springframework.stereotype.Service;
import com.project.platform.vo.PageVO;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * 支付记录表
 */
@Service
public class PaymentServiceImpl  implements PaymentService {
    @Resource
    private PaymentMapper paymentMapper;
    @Resource
    private UserMapper userMapper;
    @Resource
    private RoomMapper roomMapper;
    @Resource
    private OrderInfoMapper orderInfoMapper;
    @Resource
    private StayHistoryMapper stayHistoryMapper;
    @Resource
    private RefundMapper refundMapper;
    @Override
    public PageVO<Payment> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        PageVO<Payment> page = new PageVO();
        List<Payment> list = paymentMapper.queryPage((pageNum - 1) * pageSize, pageSize, query);
        list.forEach(item -> {
            OrderInfo orderInfo = orderInfoMapper.selectById(item.getOrderId());
            if (orderInfo != null) {
                User user = userMapper.selectById(orderInfo.getUserId());
                if (user != null) {
                    item.setUsername(user.getUsername());
                }
            }
        });
        page.setList(list);
        page.setTotal(paymentMapper.queryCount(query));
        return page;
    }

    @Override
    public Payment selectById(Integer id) {
        Payment payment = paymentMapper.selectById(id);
        return payment;
    }

    @Override
    public List<Payment> list() {
        return paymentMapper.list();
    }
    @Override
    public void insert(Payment entity) {
        check(entity);
        paymentMapper.insert(entity);
    }
    @Override
    public void updateById(Payment entity) {
        check(entity);
        paymentMapper.updateById(entity);
    }
    private void check(Payment entity) {

    }
    @Override
    public void removeByIds(List<Integer> ids) {
        paymentMapper.removeByIds(ids);
    }

    /**
     * 消费
     *
     * @param
     * @param
     */
    public void consumption(PatmentDTO dto) {
        Integer userId = dto.getUserId();
        Integer hotelId = dto.getHotelId();
        Integer roomId = dto.getRoomId();
        String code = dto.getCode();
        String checkinTime = dto.getCheckinTime();
        String checkoutTime = dto.getCheckoutTime();
        Float amount = dto.getAmount();
        User user = userMapper.selectById(userId);
        if (code.equals("余额")){
            user.setBalance(user.getBalance() - amount);
            if (user.getBalance() < 0) {
                throw new CustomException("余额不足");
            }
            userMapper.updateById(user);
        }
        //修改房间状态
        Room room = roomMapper.selectById(roomId);
        room.setStatus("已入住 ");
        roomMapper.updateById(room);
        if (!code.equals("预定入住")){
            //生成订单，
            OrderInfo orderInfo = new OrderInfo();
            orderInfo.setUserId(userId);
            orderInfo.setHotelId(room.getHotelId());
            orderInfo.setRoomTypeId(room.getAssociationId());
            orderInfo.setRoomId(roomId);
            orderInfo.setCheckInDate(checkinTime);
            orderInfo.setCheckOutDate(checkoutTime);
            orderInfo.setTotalAmount(amount);
            orderInfo.setStatus("已支付");
            orderInfoMapper.insert(orderInfo);
            //支付记录
            Payment payment = new Payment();
            payment.setOrderId(orderInfo.getId());
            payment.setAmount(amount);
            payment.setHotelId(room.getHotelId());
            if (code.equals("余额")){
                payment.setPayMethod("余额");
            }else {
                payment.setPayMethod("现金");
            }
            payment.setTransactionId(UUID.randomUUID().toString());
            paymentMapper.insert(payment);
            //生成入住记录
            StayHistory stayHistory = new StayHistory();
            stayHistory.setUserId(userId);
            stayHistory.setHotelId(room.getHotelId());
            stayHistory.setRoomId(roomId);
            stayHistory.setStatus("入住中");
            stayHistory.setCheckinTime(checkinTime);
            stayHistory.setCheckoutTime(checkoutTime);
            stayHistory.setPayId(payment.getId());
            stayHistoryMapper.insert(stayHistory);
        }
        if (code.equals("预定入住")){
            Integer orderInfoId = dto.getOrderId();
            OrderInfo orderInfo = orderInfoMapper.selectById(orderInfoId);
            orderInfo.setRoomId(roomId);
            orderInfo.setStatus("已入住");
            orderInfoMapper.updateById(orderInfo);
            List<Payment> payment = paymentMapper.selectByOrderId(orderInfoId);
            //生成入住记录
            StayHistory stayHistory = new StayHistory();
            stayHistory.setUserId(userId);
            stayHistory.setHotelId(room.getHotelId());
            stayHistory.setRoomId(roomId);
            stayHistory.setStatus("入住中");
            stayHistory.setCheckinTime(checkinTime);
            stayHistory.setCheckoutTime(checkoutTime);
            stayHistory.setPayId(payment.get(0).getId());
            stayHistoryMapper.insert(stayHistory);
        }
    }

    @Override
    public void refund(Integer ordertId) {
        OrderInfo orderInfo = orderInfoMapper.selectById(ordertId);
        orderInfo.setStatus("已退款");
        String payStatus = orderInfo.getStatus();
        orderInfoMapper.updateById(orderInfo);
        List<Payment> payments =  paymentMapper.selectByOrderId(orderInfo.getId());
        Refund refund = new Refund();
        refund.setOrderId(ordertId);
        refund.setProcessedBy(CurrentUserThreadLocal.getCurrentUser().getUsername());
        refund.setStatus("已退款");
        refund.setReason("退款处理");
        List<Integer> roomIds = new ArrayList<>();
        if (payments!=null&&payments.size()>0){
            Float amount = payments.get(0).getAmount();
            String payMethod = payments.get(0).getPayMethod();
            if (payMethod.equals("余额")||payStatus.equals("预定")){
                User user = userMapper.selectById(orderInfo.getUserId());
                user.setBalance(user.getBalance() + amount);
                userMapper.updateById(user);
            }
            refund.setAmount(amount);
            Integer payId = payments.get(0).getId();
            Integer hotelId =orderInfo.getHotelId();
            Integer userId = orderInfo.getUserId();
            List<StayHistory> selectByRefs = stayHistoryMapper.selectByRef(payId,hotelId,userId);
            selectByRefs.forEach(stayHistory -> {
                stayHistory.setStatus("已退款");
                roomIds.add(stayHistory.getRoomId());
                stayHistoryMapper.updateById(stayHistory);
            });
        }
        refundMapper.insert(refund);
        //修改房间状态
        if (roomIds.size()>0){
            roomIds.forEach(roomId -> {
                Room room = roomMapper.selectById(roomId);
                room.setStatus("空闲");
                roomMapper.updateById(room);
            });
        }
    }

    @Override
    public void settle(Integer ordertId) {
        OrderInfo orderInfo = orderInfoMapper.selectById(ordertId);
        orderInfo.setStatus("已结算");
        orderInfoMapper.updateById(orderInfo);
        List<Payment> payment = paymentMapper.selectByOrderId(ordertId);
        Integer payId = payment.get(0).getId();
        Integer hotelId =orderInfo.getHotelId();
        Integer userId = orderInfo.getUserId();
        List<StayHistory> selectByRefs = stayHistoryMapper.selectByRef(payId,hotelId,userId);
        List<Integer> roomIds = new ArrayList<>();
        selectByRefs.forEach(stayHistory -> {
            stayHistory.setStatus("已结算");
            roomIds.add(stayHistory.getRoomId());
            stayHistoryMapper.updateById(stayHistory);
        });
        //修改房间状态
        if (roomIds.size()>0){
            roomIds.forEach(roomId -> {
                Room room = roomMapper.selectById(roomId);
                room.setStatus("空闲");
                roomMapper.updateById(room);
            });
        }
    }

    @Override
    public Boolean pay(Integer userId,Float amount) {
        User user = userMapper.selectById(userId);
        if (user.getBalance() < 0||user.getBalance()==null) {
            throw new CustomException("余额不足");
        }
        user.setBalance(user.getBalance() - amount);
        int res = userMapper.updateById(user);
        if (res <=0) {
            return false;
        }
        return true;
    }

}
