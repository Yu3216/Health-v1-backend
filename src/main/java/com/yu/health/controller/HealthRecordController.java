package com.yu.health.controller;

import com.yu.health.domain.BizHealthRecord;
import com.yu.health.service.HealthRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/records")
@RequiredArgsConstructor
public class HealthRecordController {

    private final HealthRecordService healthRecordService;

    @PostMapping
    public Map<String, Object> add(@RequestBody BizHealthRecord rec) {
        return healthRecordService.addRecordAndEvaluate(rec);
    }

    @GetMapping("/employees/{empNo}")
    public Map<String, Object> list(@PathVariable String empNo,
                                    @RequestParam(defaultValue = "1") int page,
                                    @RequestParam(defaultValue = "10") int size) {
        return healthRecordService.listByEmpNo(empNo, page, size);
    }
}
