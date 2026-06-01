package com.project.platform.service.impl;

import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.entity.Hotel;
import com.project.platform.entity.Room;
import com.project.platform.entity.RoomType;
import com.project.platform.entity.StayHistory;
import com.project.platform.mapper.HotelMapper;
import com.project.platform.mapper.RoomMapper;
import com.project.platform.mapper.RoomTypeMapper;
import com.project.platform.mapper.StayHistoryMapper;
import com.project.platform.service.RoomTypeService;
import com.project.platform.utils.CurrentUserThreadLocal;
import com.project.platform.vo.PageVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 房型表
 */
@Service
public class RoomTypeServiceImpl implements RoomTypeService {
    @Resource
    private RoomTypeMapper roomTypeMapper;
    @Resource
    private StayHistoryMapper stayHistoryMapper;
    @Resource
    private RoomMapper roomMapper;
    @Resource
    private HotelMapper hotelMapper;

    @Override
    public PageVO<RoomType> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        PageVO<RoomType> page = new PageVO();
        List<RoomType> list = roomTypeMapper.queryPage((pageNum - 1) * pageSize, pageSize, query);
        list.forEach(roomType -> {
            if (roomType.getHotelId()!=null){
                Hotel hotel = hotelMapper.selectById(roomType.getHotelId());
                roomType.setHotelName(hotel.getName());
            }
        });
        page.setList(list);
        page.setTotal(roomTypeMapper.queryCount(query));
        return page;
    }

    @Override
    public PageVO<RoomType> homePage(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        CurrentUserDTO userDTO = CurrentUserThreadLocal.getCurrentUser();
        List<Integer> roomTypeIds = new ArrayList<>();
        Set<Integer> uniqueIds = new HashSet<>(); // 用于去重
        List<RoomType> roomTypes = new ArrayList<>();
        
        // 只有当用户已登录时才获取历史记录
        if (userDTO != null) {
            List<StayHistory> histories = stayHistoryMapper.selectByUserId(userDTO.getId());
            // 遍历 histories，直到 roomTypeIds 数量达到 pageSize 或遍历完所有元素
            for (StayHistory history : histories) {
                Room room = roomMapper.selectById(history.getRoomId());
                if (room == null) continue; // 跳过无效的 room
                Integer associationId = room.getAssociationId();
                // 检查是否已存在，若不存在则添加
                if (uniqueIds.add(associationId)) {
                    roomTypeIds.add(associationId);
                    // 数量达到 pageSize 时退出循环
                    if (roomTypeIds.size() >= pageSize) {
                        break;
                    }
                }
            }
        }
        
        if (roomTypeIds.size() > 0) {
            roomTypes = roomTypeMapper.selectByIds(roomTypeIds);
            if (roomTypeIds.size() < pageSize) {
                List<RoomType> list = roomTypeMapper.list();
                for (RoomType roomType : list) {
                    // 检查是否已存在，若不存在则添加
                    if (uniqueIds.add(roomType.getId())) {
                        roomTypes.add(roomType);
                        // 数量达到 pageSize 时退出循环
                        if (roomTypes.size() >= pageSize) {
                            break;
                        }
                    }
                }
            }
        } else {
            roomTypes = roomTypeMapper.list();
            // 如果列表长度超过pageSize，则截取
            if (roomTypes.size() > pageSize) {
                roomTypes = roomTypes.subList(0, pageSize);
            }
        }
        
        PageVO<RoomType> page = new PageVO();
        page.setList(roomTypes);
        page.setTotal(roomTypes.size());
        return page;
    }

    @Override
    public RoomType selectById(Integer id) {
        RoomType roomType = roomTypeMapper.selectById(id);
        return roomType;
    }

    @Override
    public Hotel selectByHotelId(Integer id) {
        RoomType roomType = roomTypeMapper.selectById(id);
        Hotel hotel = hotelMapper.selectById(roomType.getHotelId());
        return hotel;
    }

    @Override
    public List<RoomType> queryroomTypeByHotelId(Integer id) {
        return roomTypeMapper.selectByHotelidId(id);
    }

    @Override
    public List<RoomType> list() {
        return roomTypeMapper.list();
    }

    @Override
    public void insert(RoomType entity) {
        check(entity);
        roomTypeMapper.insert(entity);
    }

    @Override
    public void updateById(RoomType entity) {
        check(entity);
        roomTypeMapper.updateById(entity);
    }

    private void check(RoomType entity) {

    }

    @Override
    public void removeByIds(List<Integer> ids) {
        roomTypeMapper.removeByIds(ids);
    }
}
