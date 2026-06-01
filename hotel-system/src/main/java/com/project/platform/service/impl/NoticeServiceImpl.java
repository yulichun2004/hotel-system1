package com.project.platform.service.impl;

import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.entity.Admin;
import com.project.platform.entity.Notice;
import com.project.platform.mapper.AdminMapper;
import com.project.platform.mapper.HotelMapper;
import com.project.platform.mapper.NoticeMapper;
import com.project.platform.service.NoticeService;
import com.project.platform.utils.CurrentUserThreadLocal;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import com.project.platform.vo.PageVO;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 系统通知
 */
@Service
public class NoticeServiceImpl  implements NoticeService {
    @Resource
    private NoticeMapper noticeMapper;
    @Resource
    private AdminMapper adminMapper;
    @Resource
    private HotelMapper hotelMapper;

    @Override
    public PageVO<Notice> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        PageVO<Notice> page = new PageVO();
        List<Notice> list = noticeMapper.queryPage((pageNum - 1) * pageSize, pageSize, query);
        list.forEach(notice -> {
            Admin admin = adminMapper.selectById(notice.getUserId());
            if (admin != null) {
                notice.setUsername(admin.getUsername());
            }
            notice.setHotelName(hotelMapper.selectById(notice.getHotelId()).getName());
        });
        page.setList(list);
        page.setTotal(noticeMapper.queryCount(query));
        return page;
    }

    @Override
    public Notice selectById(Integer id) {
        Notice notice = noticeMapper.selectById(id);
        return notice;
    }

    @Override
    public List<Notice> list() {
        return noticeMapper.list();
    }
    @Override
    public void insert(Notice entity) {
        CurrentUserDTO dto = CurrentUserThreadLocal.getCurrentUser();
        entity.setUserId(dto.getId());
        if(entity.getIsPublished().equals("已发布")){
            entity.setPublishTime(new Date());
        }
        check(entity);
        noticeMapper.insert(entity);
    }
    @Override
    public void updateById(Notice entity) {
        check(entity);
        noticeMapper.updateById(entity);
    }
    private void check(Notice entity) {

    }
    @Override
    public void removeByIds(List<Integer> ids) {
        noticeMapper.removeByIds(ids);
    }
}
