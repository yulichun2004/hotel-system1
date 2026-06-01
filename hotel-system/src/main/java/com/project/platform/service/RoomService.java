package com.project.platform.service;

import com.project.platform.entity.Room;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

/**
 * 房间表
 */
public interface RoomService {

    PageVO<Room> page(Map<String, Object> query, Integer pageNum, Integer pageSize);

    Room selectById(Integer id);

    List<Room> list();

    List<Room> lists(Map<String, Object> query);

    List<Room>  hotelList(Room room);

    void insert(Room entity);

    void updateById(Room entity);

    void removeByIds(List<Integer> id);
}
