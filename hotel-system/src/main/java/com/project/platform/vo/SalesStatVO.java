package com.project.platform.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SalesStatVO {
    private String name;      // 景点名称/分类名称
    private Integer value;   // 销售数量
    private BigDecimal amount; // 销售金额
}