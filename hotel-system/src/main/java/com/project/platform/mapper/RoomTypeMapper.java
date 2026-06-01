package com.project.platform.mapper;

import com.project.platform.entity.RoomType;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


public interface RoomTypeMapper {
    List<RoomType> queryPage(Integer offset, Integer pageSize, @Param("query") Map<String, Object> query);

    int queryCount(@Param("query") Map<String, Object> query);

    @Select("SELECT * FROM room_type WHERE id = #{id}")
    RoomType selectById(Integer id);

    @Select("SELECT * FROM room_type WHERE hotel_id = #{id}")
    List<RoomType> selectByHotelidId(Integer id);

    @Select({
            "<script>",
            "SELECT * FROM room_type WHERE id IN ",
            "<foreach item='item' collection='list' open='(' separator=',' close=')'>",
            "#{item}",
            "</foreach>",
            "</script>"
    })
    List<RoomType> selectByIds(List<Integer> ids);

    @Select("SELECT * FROM room_type")
    List<RoomType> list();

    int insert(RoomType entity);

    int updateById(RoomType entity);

    boolean removeByIds(List<Integer> ids);

}