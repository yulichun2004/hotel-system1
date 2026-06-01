package com.project.platform.mapper;

import com.project.platform.entity.StayHistory;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


public interface StayHistoryMapper {
    List<StayHistory> queryPage(Integer offset, Integer pageSize, @Param("query") Map<String, Object> query);

    int queryCount(@Param("query") Map<String, Object> query);

    @Select("SELECT * FROM stay_history WHERE id = #{id}")
    StayHistory selectById(Integer id);

    @Select("SELECT * FROM stay_history")
    List<StayHistory> list();

    int insert(StayHistory entity);

    int updateById(StayHistory entity);

    boolean removeByIds(List<Integer> ids);

    @Select("SELECT * FROM stay_history where pay_id = #{payId} and hotel_id=#{hotelId} and user_id=#{userId}  and status='入住中'")
    List<StayHistory> selectByRef(Integer payId,Integer hotelId,Integer userId);

    @Select("SELECT * FROM stay_history where   1=1 and user_id=#{userId} order by id desc")
    List<StayHistory> selectByUserId(Integer userId);

    List<Map<String,Object>> selectByYearMothCheckIn(String yearMonth);

    List<Map<String,Object>> selectByYearMothCheckOut(String yearMonth);
}