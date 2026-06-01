package com.project.platform.controller;

import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.dto.RoomPricesDTO;
import com.project.platform.entity.RoomPrices;
import com.project.platform.service.RoomPricesService;
import com.project.platform.utils.CurrentUserThreadLocal;
import com.project.platform.vo.PageVO;
import com.project.platform.vo.ResponseVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 动态房价表
 */
@RestController
@RequestMapping("/roomPrices")
public class RoomPricesController {
    @Resource
    private RoomPricesService roomPricesService;

    /**
     * 分页查询
     *
     * @param query
     * @param pageNum
     * @param pageSize
     * @return
     */
    @GetMapping("page")
    public ResponseVO<PageVO<RoomPrices>> page(@RequestParam Map<String, Object> query, @RequestParam(defaultValue = "1") Integer pageNum, @RequestParam(defaultValue = "10") Integer pageSize) {
        CurrentUserDTO dto = CurrentUserThreadLocal.getCurrentUser();
        if (dto != null) {
            if(dto.getType().equals("FRONT_DESK")||dto.getType().equals("STAFF")) {
                Integer hotelId = dto.getHotelId();
                if (hotelId != null) {
                    query.put("hotelId",hotelId);
                }
            }
        }
        PageVO<RoomPrices> page = roomPricesService.page(query, pageNum, pageSize);
        return ResponseVO.ok(page);

    }

    @PostMapping("prices")
    public ResponseVO prices(@RequestBody RoomPricesDTO entity) {
        List<RoomPrices> prices = roomPricesService.prices(entity);
        return ResponseVO.ok(prices);
    }
    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    @GetMapping("selectById/{id}")
    public ResponseVO<RoomPrices> selectById(@PathVariable("id") Integer id) {
        RoomPrices entity = roomPricesService.selectById(id);
        return ResponseVO.ok(entity);
    }


    /**
     * 列表
     *
     * @return
     */
    @GetMapping("list")
    public ResponseVO<List<RoomPrices>> list() {
        return ResponseVO.ok(roomPricesService.list());
    }


    /**
     * 新增
     *
     * @param entity
     * @return
     */
    @PostMapping("add")
    public ResponseVO add(@RequestBody RoomPrices entity) {
        roomPricesService.insert(entity);
        return ResponseVO.ok();
    }

    /**
     * 更新
     *
     * @param entity
     * @return
     */
    @PutMapping("update")
    public ResponseVO update(@RequestBody RoomPrices entity) {
        roomPricesService.updateById(entity);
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
        roomPricesService.removeByIds(ids);
        return ResponseVO.ok();
    }
}
