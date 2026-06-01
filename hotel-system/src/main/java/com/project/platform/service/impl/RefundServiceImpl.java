package com.project.platform.service.impl;

import com.project.platform.entity.OrderInfo;
import com.project.platform.entity.Refund;
import com.project.platform.entity.User;
import com.project.platform.mapper.OrderInfoMapper;
import com.project.platform.mapper.RefundMapper;
import com.project.platform.mapper.UserMapper;
import com.project.platform.service.RefundService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

/**
 * 退款记录表
 */
@Service
public class RefundServiceImpl  implements RefundService {
    @Resource
    private RefundMapper refundMapper;
    @Resource
    private UserMapper userMapper;
    @Resource
    private OrderInfoMapper orderInfoMapper;
    
    @Override
    public PageVO<Refund> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        PageVO<Refund> page = new PageVO();
        List<Refund> list = refundMapper.queryPage((pageNum - 1) * pageSize, pageSize, query);
        list.forEach(item -> {
            OrderInfo orderInfo = orderInfoMapper.selectById(item.getOrderId());
            if (orderInfo != null) {
                User user = userMapper.selectById(orderInfo.getUserId());
                if (user != null) {
                    item.setUsername(user.getUsername());
                }
            }
        });
        page.setList(list);
        page.setTotal(refundMapper.queryCount(query));
        return page;
    }

    @Override
    public Refund selectById(Integer id) {
        Refund refund = refundMapper.selectById(id);
        return refund;
    }

    @Override
    public List<Refund> list() {
        return refundMapper.list();
    }
    @Override
    public void insert(Refund entity) {
        check(entity);
        refundMapper.insert(entity);
    }
    @Override
    public void updateById(Refund entity) {
        check(entity);
        refundMapper.updateById(entity);
    }
    private void check(Refund entity) {

    }
    @Override
    public void removeByIds(List<Integer> ids) {
        refundMapper.removeByIds(ids);
    }
}
