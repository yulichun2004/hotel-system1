package com.project.platform.service.impl;

import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.entity.CleanRequest;
import com.project.platform.entity.Hotel;
import com.project.platform.entity.Room;
import com.project.platform.entity.User;
import com.project.platform.mapper.CleanRequestMapper;
import com.project.platform.mapper.HotelMapper;
import com.project.platform.mapper.RoomMapper;
import com.project.platform.mapper.UserMapper;
import com.project.platform.service.CleanRequestService;
import com.project.platform.utils.CurrentUserThreadLocal;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

/**
 * 清理申请
 */
@Service
public class CleanRequestServiceImpl  implements CleanRequestService {
    @Resource
    private CleanRequestMapper cleanRequestMapper;
    @Resource
    private HotelMapper hotelMapper;
    @Resource
    private RoomMapper roomMapper;
    @Resource
    private UserMapper userMapper;
    
    @Override
    public PageVO<CleanRequest> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        CurrentUserDTO dto = CurrentUserThreadLocal.getCurrentUser();
        if (dto != null) {
            if (dto.getType().equals("USER")){
                query.put("requesterId",dto.getId());
            }
        }
        PageVO<CleanRequest> page = new PageVO();
        List<CleanRequest> list = cleanRequestMapper.queryPage((pageNum - 1) * pageSize, pageSize, query);
        list.forEach(cleanRequest -> {
           Hotel hotel =  hotelMapper.selectById(cleanRequest.getHotelId());
           if (hotel != null){
               cleanRequest.setHotelName(hotel.getName());
           }
            Room room =  roomMapper.selectById(cleanRequest.getRelevanceId());
            if (room != null){
                cleanRequest.setRelevancename(room.getRoomCode());
            }
            User user =  userMapper.selectById(cleanRequest.getRequesterId());
            if (user != null){
                cleanRequest.setRequesterName(user.getUsername());
            }
        });
        page.setList(list);
        page.setTotal(cleanRequestMapper.queryCount(query));
        return page;
    }

    @Override
    public CleanRequest selectById(Integer id) {
        CleanRequest cleanRequest = cleanRequestMapper.selectById(id);
        return cleanRequest;
    }

    @Override
    public List<CleanRequest> list() {
        return cleanRequestMapper.list();
    }
    @Override
    public void insert(CleanRequest entity) {
        check(entity);
        cleanRequestMapper.insert(entity);
    }
    @Override
    public void updateById(CleanRequest entity) {
        check(entity);
        cleanRequestMapper.updateById(entity);
    }
    private void check(CleanRequest entity) {

    }
    @Override
    public void removeByIds(List<Integer> ids) {
        cleanRequestMapper.removeByIds(ids);
    }
}
