package com.project.platform.service.impl;

import com.project.platform.dto.RoomPricesDTO;
import com.project.platform.entity.Hotel;
import com.project.platform.entity.RoomPrices;
import com.project.platform.mapper.HotelMapper;
import com.project.platform.mapper.RoomPricesMapper;
import com.project.platform.mapper.RoomTypeMapper;
import com.project.platform.service.RoomPricesService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

/**
 * 动态房价表
 */
@Service
public class RoomPricesServiceImpl  implements RoomPricesService {
    @Resource
    private RoomPricesMapper roomPricesMapper;
    @Resource
    private RoomTypeMapper roomTypeMapper;
    @Resource
    private HotelMapper hotelMapper;

    @Override
    public PageVO<RoomPrices> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        PageVO<RoomPrices> page = new PageVO();
        List<RoomPrices> list = roomPricesMapper.queryPage((pageNum - 1) * pageSize, pageSize, query);
        list.forEach(roomPrices -> {
            roomPrices.setTypeName(roomTypeMapper.selectById(roomPrices.getTypeId()).getName());
            Hotel hotel = hotelMapper.selectById(roomPrices.getHotelId());
            if (hotel != null) {
                roomPrices.setHotelName(hotel.getName());
            }
        });
        page.setList(list);
        page.setTotal(roomPricesMapper.queryCount(query));
        return page;
    }

    @Override
    public RoomPrices selectById(Integer id) {
        RoomPrices roomPrices = roomPricesMapper.selectById(id);
        return roomPrices;
    }

    @Override
    public List<RoomPrices> list() {
        return roomPricesMapper.list();
    }
    @Override
    public void insert(RoomPrices entity) {
        check(entity);
        roomPricesMapper.insert(entity);
    }
    @Override
    public void updateById(RoomPrices entity) {
        check(entity);
        roomPricesMapper.updateById(entity);
    }
    private void check(RoomPrices entity) {

    }
    @Override
    public void removeByIds(List<Integer> ids) {
        roomPricesMapper.removeByIds(ids);
    }

    @Override
    public List<RoomPrices> prices(RoomPricesDTO entity) {
        Integer roomTypeId = entity.getRoomTypeId();
        String  yearDate = entity.getYearDate();
        List<RoomPrices> pricesList = roomPricesMapper.prices(roomTypeId,yearDate);
        return pricesList;
    }
}
