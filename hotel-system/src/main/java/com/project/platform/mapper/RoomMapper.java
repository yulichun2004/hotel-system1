package com.project.platform.mapper;

import com.project.platform.entity.Room;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


public interface RoomMapper {
    List<Room> queryPage(Integer offset, Integer pageSize, @Param("query") Map<String, Object> query);

    int queryCount(@Param("query") Map<String, Object> query);

    @Select("SELECT * FROM room WHERE id = #{id}")
    Room selectById(Integer id);

    @Select("SELECT * FROM room")
    List<Room> list();

    List<Room> lists(@Param("query") Map<String, Object> query);


    @Select("SELECT * FROM room where hotel_id = #{id}")
    List<Room> hotelList(Integer id);

    @Select("SELECT count(*) FROM room where association_id = #{id}")
    Integer selectByTypeId(Integer id);

    @Select("SELECT count(*) FROM room where association_id = #{id} and status = '已入住'")
    Integer selectByTypeIdCcupancy(Integer id);

    @Select("SELECT id FROM room where association_id = #{id} and status = '已入住'")
    List<Integer> selectByTypeIdCcupancyIds(Integer id);

    int insert(Room entity);

    int updateById(Room entity);

    boolean removeByIds(List<Integer> ids);

}