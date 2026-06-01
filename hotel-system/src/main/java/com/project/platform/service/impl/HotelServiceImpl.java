package com.project.platform.service.impl;

import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.entity.Hotel;
import com.project.platform.entity.Room;
import com.project.platform.entity.RoomType;
import com.project.platform.entity.StayHistory;
import com.project.platform.mapper.HotelMapper;
import com.project.platform.mapper.RoomMapper;
import com.project.platform.mapper.StayHistoryMapper;
import com.project.platform.service.HotelService;
import com.project.platform.utils.CurrentUserThreadLocal;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import com.project.platform.vo.PageVO;

import java.util.*;

/**
 * 酒店信息表
 */
@Service
public class HotelServiceImpl  implements HotelService {
    @Resource
    private HotelMapper hotelMapper;
    @Resource
    private StayHistoryMapper stayHistoryMapper;
    @Resource
    private RoomMapper roomMapper;
    @Override
    public PageVO<Hotel> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        PageVO<Hotel> page = new PageVO();
        List<Hotel> list = hotelMapper.queryPage((pageNum - 1) * pageSize, pageSize, query);
        page.setList(list);
        page.setTotal(hotelMapper.queryCount(query));
        return page;
    }

    @Override
    public PageVO<Hotel> homePage(Map<String, Object> query, Integer pageNum, Integer pageSize) {

        CurrentUserDTO userDTO = CurrentUserThreadLocal.getCurrentUser();
        List<StayHistory> histories = stayHistoryMapper.selectByUserId(userDTO.getId());
        List<Integer> hotelIds = new ArrayList<>();
        Set<Integer> uniqueIds = new HashSet<>(); // 用于去重
        List<Hotel> hotels = new ArrayList<>();
        // 遍历 histories，直到 hotelIds 数量达到 pageSize 或遍历完所有元素
        for (StayHistory history : histories) {
            Hotel hotel = hotelMapper.selectById(history.getHotelId());
            if (hotel == null) continue; // 跳过无效的 room
            Integer hotelId = hotel.getId();
            // 检查是否已存在，若不存在则添加
            if (uniqueIds.add(hotelId)) {
                hotelIds.add(hotelId);
                // 数量达到 pageSize 时退出循环
                if (hotelIds.size() >= pageSize) {
                    break;
                }
            }
        }
        if (hotelIds.size() > 0) {
            hotels = hotelMapper.selectByIds(hotelIds);
            if (hotelIds.size() < pageSize) {
                List<Hotel> list = hotelMapper.list();
                for (Hotel hotel : list) {
                    // 检查是否已存在，若不存在则添加
                    if (uniqueIds.add(hotel.getId())) {
                        hotels.add(hotel);
                        // 数量达到 pageSize 时退出循环
                        if (hotels.size() >= pageSize) {
                            break;
                        }
                    }
                }
            }
        }else {
            hotels = hotelMapper.list();
        }
        PageVO<Hotel> page = new PageVO();
        page.setList(hotels);
        page.setTotal(hotels.size());
        return page;
    }

    @Override
    public Hotel selectById(Integer id) {
        Hotel hotel = hotelMapper.selectById(id);
        return hotel;
    }

    @Override
    public List<Hotel> list() {
        return hotelMapper.list();
    }
    @Override
    public void insert(Hotel entity) {
        check(entity);
        hotelMapper.insert(entity);
    }
    @Override
    public void updateById(Hotel entity) {
        check(entity);
        hotelMapper.updateById(entity);
    }
    private void check(Hotel entity) {

    }
    @Override
    public void removeByIds(List<Integer> ids) {
        hotelMapper.removeByIds(ids);
    }
}
