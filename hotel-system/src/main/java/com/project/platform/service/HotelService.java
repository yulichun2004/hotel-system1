package com.project.platform.service;

import com.project.platform.entity.Hotel;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

/**
 * 酒店信息表
 */
public interface HotelService {

    PageVO<Hotel> page(Map<String, Object> query, Integer pageNum, Integer pageSize);

    PageVO<Hotel> homePage(Map<String, Object> query, Integer pageNum, Integer pageSize);

    Hotel selectById(Integer id);

    List<Hotel> list();

    void insert(Hotel entity);

    void updateById(Hotel entity);

    void removeByIds(List<Integer> id);
}
