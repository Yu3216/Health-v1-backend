package com.yu.health.service;

import com.yu.health.domain.BizEmployee;

public interface EmployeeService {
    BizEmployee findByEmpNo(String empNo);
    BizEmployee findById(Long id);
}
