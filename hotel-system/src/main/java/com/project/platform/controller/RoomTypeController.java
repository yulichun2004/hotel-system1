package com.project.platform.controller;

import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.entity.Hotel;
import com.project.platform.entity.RoomType;
import com.project.platform.service.RoomTypeService;
import com.project.platform.utils.CurrentUserThreadLocal;
import com.project.platform.vo.PageVO;
import com.project.platform.vo.ResponseVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 房型表
 */
@RestController
@RequestMapping("/roomType")
public class RoomTypeController {
    @Resource
    private RoomTypeService roomTypeService;

    /**
     * 分页查询
     *
     * @param query
     * @param pageNum
     * @param pageSize
     * @return
     */
    @GetMapping("page")
    public ResponseVO<PageVO<RoomType>> page(@RequestParam Map<String, Object> query, @RequestParam(defaultValue = "1") Integer pageNum, @RequestParam(defaultValue = "10") Integer pageSize) {
        CurrentUserDTO dto = CurrentUserThreadLocal.getCurrentUser();
        if (dto != null) {
            if(dto.getType().equals("FRONT_DESK")||dto.getType().equals("STAFF")) {
                Integer hotelId = dto.getHotelId();
                if (hotelId != null) {
                    query.put("hotelId",hotelId);
                }
            }
        }
        PageVO<RoomType> page = roomTypeService.page(query, pageNum, pageSize);
        return ResponseVO.ok(page);

    }

    /**
     * 用户画像推荐分页查询
     *
     * @param query
     * @param pageNum
     * @param pageSize
     * @return
     */
    @GetMapping("homePage")
    public ResponseVO<PageVO<RoomType>> homePage(@RequestParam Map<String, Object> query, @RequestParam(defaultValue = "1") Integer pageNum, @RequestParam(defaultValue = "10") Integer pageSize) {
        PageVO<RoomType> page = roomTypeService.homePage(query, pageNum, pageSize);
        return ResponseVO.ok(page);

    }

    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    @GetMapping("selectById/{id}")
    public ResponseVO<RoomType> selectById(@PathVariable("id") Integer id) {
        RoomType entity = roomTypeService.selectById(id);
        return ResponseVO.ok(entity);
    }

    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    @GetMapping("queryroomTypeByHotelId/{id}")
    public ResponseVO<RoomType> queryroomTypeByHotelId(@PathVariable("id") Integer id) {
        List<RoomType> entitys = roomTypeService.queryroomTypeByHotelId(id);
        return ResponseVO.ok(entitys);
    }

    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    @GetMapping("selectByHotelId/{id}")
    public ResponseVO<Hotel> selectByHotelId(@PathVariable("id") Integer id) {
        Hotel entity = roomTypeService.selectByHotelId(id);
        return ResponseVO.ok(entity);
    }



    /**
     * 列表
     *
     * @return
     */
    @GetMapping("list")
    public ResponseVO<List<RoomType>> list() {
        CurrentUserDTO dto = CurrentUserThreadLocal.getCurrentUser();
        if (dto != null) {
            if(dto.getType().equals("FRONT_DESK")||dto.getType().equals("STAFF")) {
                Integer hotelId = dto.getHotelId();
                List<RoomType>  roomTypes = roomTypeService.list();
                List<RoomType>  retTypes = new ArrayList<>();
                for (RoomType roomType : roomTypes) {
                    if (roomType.getHotelId() == hotelId) {
                        retTypes.add(roomType);
                    }
                }
                return ResponseVO.ok(retTypes);
            }
        }
        return ResponseVO.ok(roomTypeService.list());
    }


    /**
     * 新增
     *
     * @param entity
     * @return
     */
    @PostMapping("add")
    public ResponseVO add(@RequestBody RoomType entity) {
        roomTypeService.insert(entity);
        return ResponseVO.ok();
    }

    /**
     * 更新
     *
     * @param entity
     * @return
     */
    @PutMapping("update")
    public ResponseVO update(@RequestBody RoomType entity) {
        roomTypeService.updateById(entity);
        return ResponseVO.ok();
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @DeleteMapping("delBatch")
    public ResponseVO delBatch(@RequestBody List<Integer> ids) {
        roomTypeService.removeByIds(ids);
        return ResponseVO.ok();
    }
}
