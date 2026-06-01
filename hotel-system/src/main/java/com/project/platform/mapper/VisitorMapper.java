package com.project.platform.mapper;

import com.project.platform.entity.Visitor;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


public interface VisitorMapper {
    List<Visitor> queryPage(Integer offset, Integer pageSize, @Param("query") Map<String, Object> query);

    int queryCount(@Param("query") Map<String, Object> query);

    @Select("SELECT * FROM visitor WHERE id = #{id}")
    Visitor selectById(Integer id);

    @Select("SELECT * FROM visitor")
    List<Visitor> list();

    int insert(Visitor entity);

    int updateById(Visitor entity);

    boolean removeByIds(List<Integer> ids);

}