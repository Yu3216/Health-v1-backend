package com.yu.health.domain;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class BizIndicatorRule {
    private Long id;
    private String indicatorType;
    private BigDecimal lowValue;
    private BigDecimal highValue;
    private String sexScope;     // 'ALL'/'M'/'F'
    private Integer ageMin;      // 可空
    private Integer ageMax;      // 可空
    private String unit;
    private String advice;
    private Integer enabled;     // 1=启用
    private Integer ageMinKey;   // 生成列
    private Integer ageMaxKey;   // 生成列
}
