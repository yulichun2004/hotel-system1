package com.project.platform.mapper;

import com.project.platform.entity.OrderInfo;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


public interface OrderInfoMapper {
    List<OrderInfo> queryPage(Integer offset, Integer pageSize, @Param("query") Map<String, Object> query);

    int queryCount(@Param("query") Map<String, Object> query);

    @Select("SELECT * FROM order_info WHERE id = #{id}")
    OrderInfo selectById(Integer id);

    @Select("SELECT * FROM order_info")
    List<OrderInfo> list();

    @Select("SELECT * FROM order_info where  user_id = #{userId} and status = #{status}")
    List<OrderInfo> lists(Integer userId, String status);

    int insert(OrderInfo entity);

    int updateById(OrderInfo entity);

    boolean removeByIds(List<Integer> ids);

    List<Map<String,Object>> selectByYearMoth(String year);
}