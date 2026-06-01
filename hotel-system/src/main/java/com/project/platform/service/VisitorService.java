package com.project.platform.service;

import com.project.platform.entity.Visitor;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

/**
 * 访客登记表
 */
public interface VisitorService {

    PageVO<Visitor> page(Map<String, Object> query, Integer pageNum, Integer pageSize);

    Visitor selectById(Integer id);

    List<Visitor> list();

    void insert(Visitor entity);

    void updateById(Visitor entity);

    void removeByIds(List<Integer> id);
}
