package com.yu.health.domain;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class BizHealthRecord {
    private Long id;
    private Long employeeId;
    private String indicatorType;      // 体温/心率/血氧/血糖/呼吸率...
    private BigDecimal indicatorValue; // 10,2
    private String unit;
    private LocalDateTime measureTime;
    private String source;             // 可选: APP/手工/设备
    private String remark;
    private LocalDateTime createTime;
}
