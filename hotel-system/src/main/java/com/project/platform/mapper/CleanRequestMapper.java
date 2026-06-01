package com.project.platform.mapper;

import com.project.platform.entity.CleanRequest;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


public interface CleanRequestMapper {
    List<CleanRequest> queryPage(Integer offset, Integer pageSize, @Param("query") Map<String, Object> query);

    int queryCount(@Param("query") Map<String, Object> query);

    @Select("SELECT * FROM clean_request WHERE id = #{id}")
    CleanRequest selectById(Integer id);

    @Select("SELECT * FROM clean_request")
    List<CleanRequest> list();

    int insert(CleanRequest entity);

    int updateById(CleanRequest entity);

    boolean removeByIds(List<Integer> ids);

}