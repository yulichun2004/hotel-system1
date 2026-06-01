package com.project.platform.service;

import com.project.platform.entity.Refund;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

/**
 * 退款记录表
 */
public interface RefundService {

    PageVO<Refund> page(Map<String, Object> query, Integer pageNum, Integer pageSize);

    Refund selectById(Integer id);

    List<Refund> list();

    void insert(Refund entity);

    void updateById(Refund entity);

    void removeByIds(List<Integer> id);
}
