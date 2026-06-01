package com.project.platform.mapper;

import com.project.platform.entity.Refund;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


public interface RefundMapper {
    List<Refund> queryPage(Integer offset, Integer pageSize, @Param("query") Map<String, Object> query);

    int queryCount(@Param("query") Map<String, Object> query);

    @Select("SELECT * FROM refund WHERE id = #{id}")
    Refund selectById(Integer id);

    @Select("SELECT * FROM refund")
    List<Refund> list();

    int insert(Refund entity);

    int updateById(Refund entity);

    boolean removeByIds(List<Integer> ids);


}