package com.yu.health.service;

import com.yu.health.domain.BizHealthRecord;

import java.util.Map;

public interface HealthRecordService {
    Map<String, Object> addRecordAndEvaluate(BizHealthRecord rec);

    Map<String, Object> listByEmpNo(String empNo, int page, int size);
}
