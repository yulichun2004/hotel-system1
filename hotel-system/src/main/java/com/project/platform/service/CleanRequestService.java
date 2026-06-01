package com.project.platform.service;

import com.project.platform.entity.CleanRequest;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

/**
 * 清理申请
 */
public interface CleanRequestService {

    PageVO<CleanRequest> page(Map<String, Object> query, Integer pageNum, Integer pageSize);

    CleanRequest selectById(Integer id);

    List<CleanRequest> list();

    void insert(CleanRequest entity);

    void updateById(CleanRequest entity);

    void removeByIds(List<Integer> id);
}
