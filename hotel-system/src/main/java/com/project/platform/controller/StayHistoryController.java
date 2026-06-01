package com.project.platform.controller;

import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.entity.StayHistory;
import com.project.platform.service.StayHistoryService;
import com.project.platform.utils.CurrentUserThreadLocal;
import com.project.platform.vo.PageVO;
import com.project.platform.vo.ResponseVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 入住历史记录
 */
@RestController
@RequestMapping("/stayHistory")
public class StayHistoryController {
    @Resource
    private StayHistoryService stayHistoryService;

    /**
     * 分页查询
     *
     * @param query
     * @param pageNum
     * @param pageSize
     * @return
     */
    @GetMapping("page")
    public ResponseVO<PageVO<StayHistory>> page(@RequestParam Map<String, Object> query, @RequestParam(defaultValue = "1") Integer pageNum, @RequestParam(defaultValue = "10") Integer pageSize) {
        CurrentUserDTO dto = CurrentUserThreadLocal.getCurrentUser();
        if (dto != null) {
            if(dto.getType().equals("FRONT_DESK")||dto.getType().equals("STAFF")) {
                Integer hotelId = dto.getHotelId();
                if (hotelId != null) {
                    query.put("hotelId",hotelId);
                }
            }
        }
        PageVO<StayHistory> page = stayHistoryService.page(query, pageNum, pageSize);
        return ResponseVO.ok(page);

    }

    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    @GetMapping("selectById/{id}")
    public ResponseVO<StayHistory> selectById(@PathVariable("id") Integer id) {
        StayHistory entity = stayHistoryService.selectById(id);
        return ResponseVO.ok(entity);
    }


    /**
     * 列表
     *
     * @return
     */
    @GetMapping("list")
    public ResponseVO<List<StayHistory>> list() {
        return ResponseVO.ok(stayHistoryService.list());
    }


    /**
     * 新增
     *
     * @param entity
     * @return
     */
    @PostMapping("add")
    public ResponseVO add(@RequestBody StayHistory entity) {
        stayHistoryService.insert(entity);
        return ResponseVO.ok();
    }

    /**
     * 更新
     *
     * @param entity
     * @return
     */
    @PutMapping("update")
    public ResponseVO update(@RequestBody StayHistory entity) {
        stayHistoryService.updateById(entity);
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
        stayHistoryService.removeByIds(ids);
        return ResponseVO.ok();
    }
}
