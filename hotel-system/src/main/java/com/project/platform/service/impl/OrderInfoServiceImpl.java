package com.project.platform.service.impl;

import com.project.platform.entity.*;
import com.project.platform.mapper.*;
import com.project.platform.service.OrderInfoService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

/**
 * 订单表
 */
@Service
public class OrderInfoServiceImpl  implements OrderInfoService {
    @Resource
    private OrderInfoMapper orderInfoMapper;
    @Resource
    private HotelMapper hotelMapper;
    @Resource
    private RoomTypeMapper roomTypeMapper;
    @Resource
    private RoomMapper roomMapper;
    @Resource
    private UserMapper userMapper;
    
    @Override
    public PageVO<OrderInfo> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        PageVO<OrderInfo> page = new PageVO();
        List<OrderInfo> list = orderInfoMapper.queryPage((pageNum - 1) * pageSize, pageSize, query);
        list.forEach(orderInfo -> {
            Hotel hotel = hotelMapper.selectById(orderInfo.getHotelId());
            RoomType roomType = roomTypeMapper.selectById(orderInfo.getRoomTypeId());
            User user = userMapper.selectById(orderInfo.getUserId());
            Room room = roomMapper.selectById(orderInfo.getRoomId());
            if (room != null) {
                orderInfo.setRoomCode(room.getRoomCode());
            }
            if (hotel != null) {
                orderInfo.setHotelName(hotel.getName());
                orderInfo.setHotel(hotel);
            }
            if (roomType != null) {
                orderInfo.setRoomTypeName(roomType.getName());
                orderInfo.setRoomType(roomType);
            }
            if (user != null) {
                orderInfo.setUserId(user.getId());
                orderInfo.setUserName(user.getUsername());
                orderInfo.setUser(user);
            }
            // 处理关联数据
        });
        page.setList(list);
        page.setTotal(orderInfoMapper.queryCount(query));
        return page;
    }

    @Override
    public OrderInfo selectById(Integer id) {
        OrderInfo orderInfo = orderInfoMapper.selectById(id);
        return orderInfo;
    }

    @Override
    public List<OrderInfo> list() {
        return orderInfoMapper.list();
    }

    @Override
    public List<OrderInfo> lists(OrderInfo entity) {
        String status = entity.getStatus();
        Integer userid = entity.getUserId();
        return orderInfoMapper.lists(userid, status);
    }

    @Override
    public void insert(OrderInfo entity) {
        check(entity);
        orderInfoMapper.insert(entity);
    }
    @Override
    public void updateById(OrderInfo entity) {
        check(entity);
        orderInfoMapper.updateById(entity);
    }
    private void check(OrderInfo entity) {

    }
    @Override
    public void removeByIds(List<Integer> ids) {
        orderInfoMapper.removeByIds(ids);
    }
}
