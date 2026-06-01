package com.project.platform.service;

import com.project.platform.dto.PatmentDTO;
import com.project.platform.entity.Payment;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

/**
 * 支付记录表
 */
public interface PaymentService {

    PageVO<Payment> page(Map<String, Object> query, Integer pageNum, Integer pageSize);

    Payment selectById(Integer id);

    List<Payment> list();

    void insert(Payment entity);

    void updateById(Payment entity);

    void removeByIds(List<Integer> id);

    void consumption(PatmentDTO dto);

    void refund(Integer ordertId);

    void settle(Integer ordertId);

    Boolean pay(Integer userId,Float amount);
}
