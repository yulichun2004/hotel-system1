package com.project.platform.service.impl;

import com.project.platform.entity.Hotel;
import com.project.platform.entity.Room;
import com.project.platform.entity.RoomPrices;
import com.project.platform.entity.RoomType;
import com.project.platform.mapper.HotelMapper;
import com.project.platform.mapper.RoomMapper;
import com.project.platform.mapper.RoomPricesMapper;
import com.project.platform.mapper.RoomTypeMapper;
import com.project.platform.service.HotelService;
import com.project.platform.service.RoomService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import com.project.platform.vo.PageVO;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 房间表
 */
@Service
public class RoomServiceImpl  implements RoomService {
    @Resource
    private RoomMapper roomMapper;
    @Resource
    private HotelMapper hotelMapper;
    @Resource
    private RoomTypeMapper roomTypeMapper;
    @Resource
    private RoomPricesMapper roomPricesMapper;
    
    @Override
    public PageVO<Room> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        PageVO<Room> page = new PageVO();
        List<Room> list = roomMapper.queryPage((pageNum - 1) * pageSize, pageSize, query);
        list.forEach(room -> {
            Hotel hotel = hotelMapper.selectById(room.getHotelId());
            room.setHotelName(hotel.getName());
            RoomType type = roomTypeMapper.selectById(room.getAssociationId());
            room.setAssociationName(type.getName());
            List<RoomPrices>  prices = roomPricesMapper.selectByTypeId(room.getAssociationId());
            if (prices.size() > 0) {
                room.setPrice(prices.get(0).getPrice());
            }else {
                room.setPrice("0");
            }
        });
        page.setList(list);
        page.setTotal(roomMapper.queryCount(query));
        return page;
    }

    @Override
    public Room selectById(Integer id) {
        Room room = roomMapper.selectById(id);
        return room;
    }

    @Override
    public List<Room> list() {
        return roomMapper.list();
    }

    @Override
    public List<Room> lists(Map<String, Object> query){
        List<Room> rooms = roomMapper.lists(query);
        rooms.forEach(room -> {
            Hotel hotel = hotelMapper.selectById(room.getHotelId());
            room.setHotelName(hotel.getName());
            RoomType type = roomTypeMapper.selectById(room.getAssociationId());
            room.setAssociationName(type.getName());
            List<RoomPrices>  prices = roomPricesMapper.selectByTypeId(room.getAssociationId());
            if (prices.size() > 0) {
                room.setPrice(prices.get(0).getPrice());
            }else {
                room.setPrice("0");
            }
        });
        return rooms;
    }

    @Override
    public List<Room> hotelList(Room room) {
        return roomMapper.hotelList(room.getHotelId());
    }

    @Override
    public void insert(Room entity) {
        check(entity);
        roomMapper.insert(entity);
    }
    @Override
    public void updateById(Room entity) {
        check(entity);
        roomMapper.updateById(entity);
    }
    private void check(Room entity) {

    }
    @Override
    public void removeByIds(List<Integer> ids) {
        roomMapper.removeByIds(ids);
    }
}
