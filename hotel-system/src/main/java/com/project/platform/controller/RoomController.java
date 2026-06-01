package com.project.platform.controller;

import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.entity.Room;
import com.project.platform.service.RoomService;
import com.project.platform.utils.CurrentUserThreadLocal;
import com.project.platform.vo.PageVO;
import com.project.platform.vo.ResponseVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 房间表
 */
@RestController
@RequestMapping("/room")
public class RoomController {
    @Resource
    private RoomService roomService;

    /**
     * 分页查询
     *
     * @param query
     * @param pageNum
     * @param pageSize
     * @return
     */
    @GetMapping("page")
    public ResponseVO<PageVO<Room>> page(@RequestParam Map<String, Object> query, @RequestParam(defaultValue = "1") Integer pageNum, @RequestParam(defaultValue = "10") Integer pageSize) {
        CurrentUserDTO dto = CurrentUserThreadLocal.getCurrentUser();
        if (dto != null) {
            if(dto.getType().equals("FRONT_DESK")||dto.getType().equals("STAFF")) {
               Integer hotelId = dto.getHotelId();
               if (hotelId != null) {
                   query.put("hotelId",hotelId);
               }
            }
        }
        PageVO<Room> page = roomService.page(query, pageNum, pageSize);
        return ResponseVO.ok(page);

    }

    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    @GetMapping("selectById/{id}")
    public ResponseVO<Room> selectById(@PathVariable("id") Integer id) {
        Room entity = roomService.selectById(id);
        return ResponseVO.ok(entity);
    }


    /**
     * 列表
     *
     * @return
     */
    @GetMapping("list")
    public ResponseVO<List<Room>> list() {
        return ResponseVO.ok(roomService.list());
    }

    /**
     * 列表
     *
     * @return
     */
    @GetMapping("lists")
    public ResponseVO<List<Room>> lists(@RequestParam Map<String, Object> query) {
        CurrentUserDTO dto = CurrentUserThreadLocal.getCurrentUser();
        if (dto != null) {
            if(dto.getType().equals("FRONT_DESK")||dto.getType().equals("STAFF")) {
                Integer hotelId = dto.getHotelId();
                if (hotelId != null) {
                    query.put("hotelId",hotelId);
                }
            }
        }
        return ResponseVO.ok(roomService.lists(query));
    }

    /**
     * 酒店房间列表
     *
     * @return
     */
    @PostMapping("hotelList")
    public ResponseVO<List<Room>> hotelList(@RequestBody Room entity) {
        return ResponseVO.ok(roomService.hotelList(entity));
    }


    /**
     * 新增
     *
     * @param entity
     * @return
     */
    @PostMapping("add")
    public ResponseVO add(@RequestBody Room entity) {
        roomService.insert(entity);
        return ResponseVO.ok();
    }

    /**
     * 更新
     *
     * @param entity
     * @return
     */
    @PutMapping("update")
    public ResponseVO update(@RequestBody Room entity) {
        roomService.updateById(entity);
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
        roomService.removeByIds(ids);
        return ResponseVO.ok();
    }
}
