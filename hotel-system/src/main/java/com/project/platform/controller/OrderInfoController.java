package com.project.platform.controller;

import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.entity.OrderInfo;
import com.project.platform.entity.Payment;
import com.project.platform.entity.User;
import com.project.platform.exception.CustomException;
import com.project.platform.service.OrderInfoService;
import com.project.platform.service.PaymentService;
import com.project.platform.utils.CurrentUserThreadLocal;
import com.project.platform.vo.PageVO;
import com.project.platform.vo.ResponseVO;
import jakarta.annotation.Resource;
import org.apache.catalina.util.StringUtil;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * 订单表
 */
@RestController
@RequestMapping("/orderInfo")
public class OrderInfoController {
    @Resource
    private OrderInfoService orderInfoService;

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
    public ResponseVO<PageVO<OrderInfo>> page(@RequestParam Map<String, Object> query, @RequestParam(defaultValue = "1") Integer pageNum, @RequestParam(defaultValue = "10") Integer pageSize) {
        CurrentUserDTO dto = CurrentUserThreadLocal.getCurrentUser();
        if (dto != null) {
            if(dto.getType().equals("FRONT_DESK")||dto.getType().equals("STAFF")) {
                Integer hotelId = dto.getHotelId();
                if (hotelId != null) {
                    query.put("hotelId",hotelId);
                }
            }
        }
        PageVO<OrderInfo> page = orderInfoService.page(query, pageNum, pageSize);
        return ResponseVO.ok(page);

    }

    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    @GetMapping("selectById/{id}")
    public ResponseVO<OrderInfo> selectById(@PathVariable("id") Integer id) {
        OrderInfo entity = orderInfoService.selectById(id);
        return ResponseVO.ok(entity);
    }


    /**
     * 列表
     *
     * @return
     */
    @GetMapping("list")
    public ResponseVO<List<OrderInfo>> list() {
        return ResponseVO.ok(orderInfoService.list());
    }


    /**
     * 新增
     *
     * @param entity
     * @return
     */
    @PostMapping("add")
    public ResponseVO add(@RequestBody OrderInfo entity) {
        orderInfoService.insert(entity);
        return ResponseVO.ok();
    }

    /**
     * 查询预订订单
     *
     * @param entity
     * @return
     */
    @PostMapping("lists")
    public ResponseVO<List<OrderInfo>>  lists(@RequestBody OrderInfo entity) {
        return ResponseVO.ok(orderInfoService.lists(entity));
    }

    /**
     * 更新
     *
     * @param entity
     * @return
     */
    @PutMapping("update")
    public ResponseVO update(@RequestBody OrderInfo entity) {
        orderInfoService.updateById(entity);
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
        orderInfoService.removeByIds(ids);
        return ResponseVO.ok();
    }

    /**
     * 酒店预定
     *
     * @param entity
     * @return
     */
    @PostMapping("reserve")
    public ResponseVO reserve(@RequestBody OrderInfo entity) {
        if (!StringUtils.isEmpty(entity.getTypeCode())){
            String typeCode = entity.getTypeCode();
            if (typeCode.equals("预定")){
                CurrentUserDTO dto = CurrentUserThreadLocal.getCurrentUser();
                if (dto.getType().equals("USER")){
                    entity.setUserId(dto.getId());
                }
                paymentService.pay(dto.getId(),entity.getTotalAmount());
                orderInfoService.insert(entity);
                Payment payment = new Payment();
                payment.setOrderId(entity.getId());
                payment.setAmount(entity.getTotalAmount());
                payment.setPayMethod("余额");
                payment.setHotelId(dto.getHotelId());
                payment.setTransactionId(UUID.randomUUID().toString());
                paymentService.insert(payment);
                return ResponseVO.ok();
            }
        }
        return ResponseVO.fail(400,"失败");
    }

    /**
     * 预定确认
     *
     * @param entity
     * @return
     */
    @PostMapping("confirm")
    public ResponseVO confirm(@RequestBody OrderInfo entity) {
        entity.setStatus("已确认");
        orderInfoService.updateById(entity);
        return ResponseVO.ok();
    }

    /**
     * 预定取消
     *
     * @param entity
     * @return
     */
    @PostMapping("cancel")
    public ResponseVO cancel(@RequestBody OrderInfo entity) {
        entity.setStatus("已退款");
        paymentService.refund(entity.getId());
        orderInfoService.updateById(entity);
        return ResponseVO.ok();
    }
}
