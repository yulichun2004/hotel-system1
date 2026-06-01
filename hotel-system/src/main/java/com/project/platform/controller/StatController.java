package com.project.platform.controller;


import com.project.platform.service.StatService;
import com.project.platform.vo.ResponseVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/stat")
public class StatController {

    @Resource
    private  StatService statService;

    //房型入住率统计
    @GetMapping("/occupancyChart")
    public ResponseVO<List<Map<String,Object>>> occupancyChart() {
        return ResponseVO.ok(statService.occupancyChart());
    }
    //房型维修占比
    @GetMapping("/maintenance")
    public ResponseVO<List<Map<String,Object>>> maintenance() {
        return ResponseVO.ok(statService.maintenance());
    }
    //月度收入趋势
    @PostMapping("/monthlyIncome")
    public ResponseVO<List<Map<String,Object>>> monthlyIncome(@RequestBody Map<String, String> request) {
        String year = request.get("year");
        return ResponseVO.ok(statService.monthlyIncome(year));
    }
    //每日订单统计
    @PostMapping("/dailyCheckInStat")
    public ResponseVO<List<Map<String,Object>>> dailyCheckInStat(@RequestBody Map<String, String> request) {
        String yearMonth = request.get("date");
        return ResponseVO.ok(statService.dailyCheckInStat(yearMonth));
    }
    //每日订单统计
    @PostMapping("/dailyCheckOutStat")
    public ResponseVO<List<Map<String,Object>>> dailyCheckOutStat(@RequestBody Map<String, String> request) {
        String yearMonth = request.get("date");
        return ResponseVO.ok(statService.dailyCheckOutStat(yearMonth));
    }

}
