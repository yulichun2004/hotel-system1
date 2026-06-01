package com.project.platform.service;

import com.project.platform.dto.RoomPricesDTO;
import com.project.platform.entity.RoomPrices;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

/**
 * 动态房价表
 */
public interface RoomPricesService {

    PageVO<RoomPrices> page(Map<String, Object> query, Integer pageNum, Integer pageSize);

    RoomPrices selectById(Integer id);

    List<RoomPrices> list();

    void insert(RoomPrices entity);

    void updateById(RoomPrices entity);

    void removeByIds(List<Integer> id);

    List<RoomPrices> prices(RoomPricesDTO entity);
}
