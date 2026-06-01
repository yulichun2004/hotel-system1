package com.project.platform.mapper;

import com.project.platform.entity.Hotel;
import com.project.platform.entity.RoomType;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


public interface HotelMapper {
    List<Hotel> queryPage(Integer offset, Integer pageSize, @Param("query") Map<String, Object> query);

    int queryCount(@Param("query") Map<String, Object> query);

    @Select("SELECT * FROM hotel WHERE id = #{id}")
    Hotel selectById(Integer id);

    @Select({
            "<script>",
            "SELECT * FROM hotel WHERE id IN ",
            "<foreach item='item' collection='list' open='(' separator=',' close=')'>",
            "#{item}",
            "</foreach>",
            "</script>"
    })
    List<Hotel> selectByIds(List<Integer> ids);

    @Select("SELECT * FROM hotel")
    List<Hotel> list();

    int insert(Hotel entity);

    int updateById(Hotel entity);

    boolean removeByIds(List<Integer> ids);

}