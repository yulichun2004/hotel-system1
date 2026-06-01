package com.project.platform.controller;

import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.dto.PatmentDTO;
import com.project.platform.entity.Payment;
import com.project.platform.entity.User;
import com.project.platform.exception.CustomException;
import com.project.platform.service.PaymentService;
import com.project.platform.utils.CurrentUserThreadLocal;
import com.project.platform.vo.PageVO;
import com.project.platform.vo.ResponseVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 支付记录表
 */
@RestController
@RequestMapping("/payment")
public class PaymentController {
    @Resource
    private PaymentService paymentService;

    /**
     * 分页查询
     *
     * @param query
     * @param pageNum
     * @param pageSize
     * @return
     */
    @GetMapping("page")
    public ResponseVO<PageVO<Payment>> page(@RequestParam Map<String, Object> query, @RequestParam(defaultValue = "1") Integer pageNum, @RequestParam(defaultValue = "10") Integer pageSize) {
        CurrentUserDTO dto = CurrentUserThreadLocal.getCurrentUser();
        if (dto != null) {
            if(dto.getType().equals("FRONT_DESK")||dto.getType().equals("STAFF")) {
                Integer hotelId = dto.getHotelId();
                if (hotelId != null) {
                    query.put("hotelId",hotelId);
                }
            }
        }
        PageVO<Payment> page = paymentService.page(query, pageNum, pageSize);
        return ResponseVO.ok(page);

    }

    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    @GetMapping("selectById/{id}")
    public ResponseVO<Payment> selectById(@PathVariable("id") Integer id) {
        Payment entity = paymentService.selectById(id);
        return ResponseVO.ok(entity);
    }


    /**
     * 列表
     *
     * @return
     */
    @GetMapping("list")
    public ResponseVO<List<Payment>> list() {
        return ResponseVO.ok(paymentService.list());
    }


    /**
     * 新增
     *
     * @param entity
     * @return
     */
    @PostMapping("add")
    public ResponseVO add(@RequestBody Payment entity) {
        paymentService.insert(entity);
        return ResponseVO.ok();
    }

    /**
     * 更新
     *
     * @param entity
     * @return
     */
    @PutMapping("update")
    public ResponseVO update(@RequestBody Payment entity) {
        paymentService.updateById(entity);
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
        paymentService.removeByIds(ids);
        return ResponseVO.ok();
    }

    /**
     * 付款/入住
     *
     * @param
     * @return
     */
    @GetMapping("pay")
    public ResponseVO pay(PatmentDTO dto) {
        paymentService.consumption(dto);
        return ResponseVO.ok();
    }
    /**
     * 退款
     *
     * @param
     * @return
     */
    @GetMapping("refund/{ordertId}")
    public ResponseVO refund(@PathVariable("ordertId") Integer ordertId) {
        paymentService.refund(ordertId);
        return ResponseVO.ok();
    }
    /**
     * 结算
     *
     * @param
     * @return
     */
    @GetMapping("settle/{ordertId}")
    public ResponseVO settle(@PathVariable("ordertId") Integer ordertId) {
        paymentService.settle(ordertId);
        return ResponseVO.ok();
    }
}
