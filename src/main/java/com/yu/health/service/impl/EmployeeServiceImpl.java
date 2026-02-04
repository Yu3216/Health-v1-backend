package com.yu.health.service.impl;

import com.yu.health.domain.BizEmployee;
import com.yu.health.mapper.BizEmployeeMapper;
import com.yu.health.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final BizEmployeeMapper employeeMapper;

    @Override
    public BizEmployee findByEmpNo(String empNo) {
        return employeeMapper.findByEmpNo(empNo);
    }

    @Override
    public BizEmployee findById(Long id) {
        return employeeMapper.findById(id);
    }
}
