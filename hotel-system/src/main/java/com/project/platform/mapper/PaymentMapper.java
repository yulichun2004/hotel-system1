package com.project.platform.mapper;

import com.project.platform.entity.Payment;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


public interface PaymentMapper {
    List<Payment> queryPage(Integer offset, Integer pageSize, @Param("query") Map<String, Object> query);

    int queryCount(@Param("query") Map<String, Object> query);

    @Select("SELECT * FROM payment WHERE id = #{id}")
    Payment selectById(Integer id);

    @Select("SELECT * FROM payment")
    List<Payment> list();

    int insert(Payment entity);

    int updateById(Payment entity);

    boolean removeByIds(List<Integer> ids);

    @Select("SELECT * FROM payment where order_id=#{id}")
    List<Payment> selectByOrderId(Integer id);

}