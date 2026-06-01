package com.project.platform.service;



import java.util.List;
import java.util.Map;

public interface StatService {

  List<Map<String,Object>> occupancyChart();

  List<Map<String,Object>> maintenance();

  List<Map<String,Object>> monthlyIncome(String year);

  List<Map<String,Object>> dailyCheckInStat(String yearMonth);

  List<Map<String,Object>> dailyCheckOutStat(String yearMonth);
}
