package com.yu.health.controller;

import com.yu.health.domain.BizEmployee;
import com.yu.health.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping("/by-no/{empNo}")
    public BizEmployee byNo(@PathVariable String empNo) {
        return employeeService.findByEmpNo(empNo);
    }

    @GetMapping("/by-id/{id}")
    public BizEmployee byId(@PathVariable Long id) {
        return employeeService.findById(id);
    }
}
