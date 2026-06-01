package com.project.platform.service.impl;

import com.project.platform.entity.*;
import com.project.platform.mapper.*;
import com.project.platform.service.StayHistoryService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import com.project.platform.vo.PageVO;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * 入住历史记录
 */
@Service
public class StayHistoryServiceImpl  implements StayHistoryService {
    @Resource
    private StayHistoryMapper stayHistoryMapper;
    @Resource
    private PaymentMapper paymentMapper;
    @Resource
    private UserMapper userMapper;
    @Resource
    private RoomMapper roomMapper;
    @Resource
    private OrderInfoMapper orderInfoMapper;
    @Resource
    private HotelMapper hotelMapper;
    
    @Override
    public PageVO<StayHistory> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        // 定义日期格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        PageVO<StayHistory> page = new PageVO();
        List<StayHistory> list = stayHistoryMapper.queryPage((pageNum - 1) * pageSize, pageSize, query);
        list.forEach(stayHistory -> {
            User user = userMapper.selectById(stayHistory.getUserId());
            Room room = roomMapper.selectById(stayHistory.getRoomId());
            Payment payment = paymentMapper.selectById(stayHistory.getPayId());
            Hotel hotel = hotelMapper.selectById(stayHistory.getHotelId());
            if (hotel != null) {
                stayHistory.setHotelName(hotel.getName());
            }
            if (user != null) {
                stayHistory.setUsername(user.getUsername());
            }
            if (room != null) {
                stayHistory.setRoomCode(room.getRoomCode());
            }
            if (payment != null) {
                stayHistory.setPayAmount(payment.getAmount());
                stayHistory.setOrderId(payment.getOrderId());
            }
            // 解析字符串为日期对象
            LocalDate date1 = LocalDate.parse(stayHistory.getCheckinTime(), formatter);
            LocalDate date2 = LocalDate.parse(stayHistory.getCheckoutTime(), formatter);
            long daysBetween = ChronoUnit.DAYS.between(date1, date2);
            stayHistory.setDays(String.valueOf(daysBetween));
        });
        page.setList(list);
        page.setTotal(stayHistoryMapper.queryCount(query));
        return page;
    }

    @Override
    public StayHistory selectById(Integer id) {
        StayHistory stayHistory = stayHistoryMapper.selectById(id);
        return stayHistory;
    }

    @Override
    public List<StayHistory> list() {
        return stayHistoryMapper.list();
    }
    @Override
    public void insert(StayHistory entity) {
        check(entity);
        stayHistoryMapper.insert(entity);
    }
    @Override
    public void updateById(StayHistory entity) {
        check(entity);
        stayHistoryMapper.updateById(entity);
    }
    private void check(StayHistory entity) {

    }
    @Override
    public void removeByIds(List<Integer> ids) {
        stayHistoryMapper.removeByIds(ids);
    }
}
