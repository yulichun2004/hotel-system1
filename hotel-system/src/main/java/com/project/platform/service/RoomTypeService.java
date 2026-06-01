package com.project.platform.service;

import com.project.platform.entity.Hotel;
import com.project.platform.entity.RoomType;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

/**
 * 房型表
 */
public interface RoomTypeService {

    PageVO<RoomType> page(Map<String, Object> query, Integer pageNum, Integer pageSize);

    PageVO<RoomType> homePage(Map<String, Object> query, Integer pageNum, Integer pageSize);

    RoomType selectById(Integer id);

    Hotel selectByHotelId(Integer id);

    List<RoomType> queryroomTypeByHotelId(Integer id);

    List<RoomType> list();

    void insert(RoomType entity);

    void updateById(RoomType entity);

    void removeByIds(List<Integer> id);
}
