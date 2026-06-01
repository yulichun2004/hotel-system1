package com.project.platform.service.impl;

import com.project.platform.entity.Hotel;
import com.project.platform.entity.Visitor;
import com.project.platform.mapper.HotelMapper;
import com.project.platform.mapper.VisitorMapper;
import com.project.platform.service.VisitorService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

/**
 * 访客登记表
 */
@Service
public class VisitorServiceImpl  implements VisitorService {
    @Resource
    private VisitorMapper visitorMapper;
    @Resource
    private HotelMapper hotelMapper;

    @Override
    public PageVO<Visitor> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        PageVO<Visitor> page = new PageVO();
        List<Visitor> list = visitorMapper.queryPage((pageNum - 1) * pageSize, pageSize, query);
        list.forEach(visitor -> {
            Hotel hotel = hotelMapper.selectById(visitor.getHotelId());
            if (hotel != null) {
                visitor.setHotelName(hotel.getName());
            }
        });
        page.setList(list);
        page.setTotal(visitorMapper.queryCount(query));
        return page;
    }

    @Override
    public Visitor selectById(Integer id) {
        Visitor visitor = visitorMapper.selectById(id);
        return visitor;
    }

    @Override
    public List<Visitor> list() {
        return visitorMapper.list();
    }
    @Override
    public void insert(Visitor entity) {
        check(entity);
        visitorMapper.insert(entity);
    }
    @Override
    public void updateById(Visitor entity) {
        check(entity);
        visitorMapper.updateById(entity);
    }
    private void check(Visitor entity) {

    }
    @Override
    public void removeByIds(List<Integer> ids) {
        visitorMapper.removeByIds(ids);
    }
}
