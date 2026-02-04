package com.yu.health.service;

import com.yu.health.domain.BizHealthRecord;

import java.math.BigDecimal;
import java.util.Map;

public interface HealthService {
    Map<String, Object> addRecordAndEvaluate(BizHealthRecord rec);

    // 在接口里新增：
    com.yu.health.domain.BizEmployee findEmployeeById(Long id);

}
