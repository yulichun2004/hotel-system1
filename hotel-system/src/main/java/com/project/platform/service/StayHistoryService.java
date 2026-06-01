package com.project.platform.service;

import com.project.platform.entity.StayHistory;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

/**
 * 入住历史记录
 */
public interface StayHistoryService {

    PageVO<StayHistory> page(Map<String, Object> query, Integer pageNum, Integer pageSize);

    StayHistory selectById(Integer id);

    List<StayHistory> list();

    void insert(StayHistory entity);

    void updateById(StayHistory entity);

    void removeByIds(List<Integer> id);
}
