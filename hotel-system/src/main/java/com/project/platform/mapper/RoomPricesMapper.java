package com.project.platform.mapper;

import com.project.platform.entity.RoomPrices;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


public interface RoomPricesMapper {
    List<RoomPrices> queryPage(Integer offset, Integer pageSize, @Param("query") Map<String, Object> query);

    int queryCount(@Param("query") Map<String, Object> query);

    @Select("SELECT * FROM room_prices WHERE id = #{id}")
    RoomPrices selectById(Integer id);

    @Select("SELECT * FROM room_prices")
    List<RoomPrices> list();

    int insert(RoomPrices entity);

    int updateById(RoomPrices entity);

    boolean removeByIds(List<Integer> ids);

    @Select("SELECT * FROM room_prices where  type_id = #{typeId} order by create_time desc")
    List<RoomPrices> selectByTypeId(Integer typeId);

    @Select("SELECT * FROM room_prices where  type_id = #{id} and time_str  LIKE CONCAT('%', #{yearDate}, '%') order by create_time desc")
    List<RoomPrices>  prices(Integer id,String yearDate);
}