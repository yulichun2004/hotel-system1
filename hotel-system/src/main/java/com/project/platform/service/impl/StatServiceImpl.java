package com.project.platform.service.impl;

import com.project.platform.entity.Repair;
import com.project.platform.entity.RoomType;
import com.project.platform.mapper.*;
import com.project.platform.service.StatService;
import com.project.platform.vo.SalesStatVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class StatServiceImpl implements StatService {
    @Resource
    private RoomTypeMapper roomTypeMapper;
    @Resource
    private RoomMapper roomMapper;
    @Resource
    private RepairMapper repairMapper;
    @Resource
    private OrderInfoMapper orderInfoMapper;
    @Resource
    private StayHistoryMapper stayHistoryMapper;

   // 每种房型的入住率统计
    public List<Map<String,Object>> occupancyChart(){
        List<Map<String,Object>> list = new ArrayList<>();
        List<RoomType> typeList = roomTypeMapper.list();
        for (int i=0;i< typeList.size();i++) {
            Map<String,Object> map = new HashMap<>();
            RoomType type = typeList.get(i);
            int count = roomMapper.selectByTypeId(type.getId());
            if (count > 0) {
                int countCupancy = roomMapper.selectByTypeIdCcupancy(type.getId());
                if (countCupancy > 0) {
                    double occupancyRate = (double) countCupancy / count * 100;
                    double formattedRate = Math.round(occupancyRate * 100.0) / 100.0;
                    map.put("name",type.getName());
                    map.put("value",formattedRate);
                    list.add(map);
                }else {
                    map.put("name",type.getName());
                    map.put("value",0);
                    list.add(map);
                }
            }
        }
        return list;
    }

    //不同房型的维修申请占比
    public List<Map<String,Object>> maintenance() {
        List<Map<String,Object>> list = new ArrayList<>();
        List<RoomType> typeList = roomTypeMapper.list();
        for (int i=0;i< typeList.size();i++) {
            Map<String,Object> map = new HashMap<>();
            RoomType type = typeList.get(i);
            int count = roomMapper.selectByTypeId(type.getId());
            if (count > 0) {
                List<Integer> ids = roomMapper.selectByTypeIdCcupancyIds(type.getId());
                int number =  repairMapper.selectByTypeIds(ids);
                if (number > 0) {
                    double occupancyRate = (double) number / count * 100;
                    double formattedRate = Math.round(occupancyRate * 100.0) / 100.0;
                    map.put("name",type.getName());
                    map.put("value",formattedRate);
                    list.add(map);
                }else {
                    map.put("name",type.getName());
                    map.put("value",0);
                    list.add(map);
                }
            }
        }
        return list;
    }

    //每月收入统计
    public List<Map<String,Object>> monthlyIncome(String year) {
        List<Map<String,Object>> list = orderInfoMapper.selectByYearMoth(year);
        return list;
    }
    //每天的入住统计
    public List<Map<String,Object>> dailyCheckInStat(String yearMonth) {
        List<Map<String,Object>> list = stayHistoryMapper.selectByYearMothCheckIn(yearMonth);
        return list;
    }

    //每天的退房统计
    public List<Map<String,Object>> dailyCheckOutStat(String yearMonth) {
        List<Map<String,Object>> list = stayHistoryMapper.selectByYearMothCheckOut(yearMonth);
        return list;
    }

}
