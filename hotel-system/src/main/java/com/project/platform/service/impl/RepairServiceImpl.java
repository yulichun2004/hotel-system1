package com.project.platform.service.impl;

import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.entity.Hotel;
import com.project.platform.entity.Repair;
import com.project.platform.entity.Room;
import com.project.platform.entity.User;
import com.project.platform.mapper.HotelMapper;
import com.project.platform.mapper.RepairMapper;
import com.project.platform.mapper.RoomMapper;
import com.project.platform.mapper.UserMapper;
import com.project.platform.service.RepairService;
import com.project.platform.utils.CurrentUserThreadLocal;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

/**
 * 维修申请
 */
@Service
public class RepairServiceImpl  implements RepairService {
    @Resource
    private RepairMapper repairMapper;
    @Resource
    private HotelMapper hotelMapper;
    @Resource
    private RoomMapper roomMapper;
    @Resource
    private UserMapper userMapper;
    
    @Override
    public PageVO<Repair> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        CurrentUserDTO dto = CurrentUserThreadLocal.getCurrentUser();
        if (dto != null) {
            if (dto.getType().equals("USER")){
                query.put("requesterId",dto.getId());
            }
        }
        PageVO<Repair> page = new PageVO();
        List<Repair> list = repairMapper.queryPage((pageNum - 1) * pageSize, pageSize, query);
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
        page.setTotal(repairMapper.queryCount(query));
        return page;
    }

    @Override
    public Repair selectById(Integer id) {
        Repair repair = repairMapper.selectById(id);
        return repair;
    }

    @Override
    public List<Repair> list() {
        return repairMapper.list();
    }
    @Override
    public void insert(Repair entity) {
        CurrentUserDTO currentUser = CurrentUserThreadLocal.getCurrentUser();
        entity.setRequesterId(currentUser.getId());
        check(entity);
        repairMapper.insert(entity);
    }
    @Override
    public void updateById(Repair entity) {
        check(entity);
        repairMapper.updateById(entity);
    }
    private void check(Repair entity) {

    }
    @Override
    public void removeByIds(List<Integer> ids) {
        repairMapper.removeByIds(ids);
    }
}
