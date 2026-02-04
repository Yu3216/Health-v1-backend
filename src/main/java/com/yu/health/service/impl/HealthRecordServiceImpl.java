package com.yu.health.service.impl;

import com.yu.health.domain.BizEmployee;
import com.yu.health.domain.BizHealthRecord;
import com.yu.health.domain.BizIndicatorRule;
import com.yu.health.mapper.BizEmployeeMapper;
import com.yu.health.mapper.BizHealthRecordMapper;
import com.yu.health.mapper.BizIndicatorRuleMapper;
import com.yu.health.service.HealthRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class HealthRecordServiceImpl implements HealthRecordService {

    private final BizEmployeeMapper employeeMapper;
    private final BizIndicatorRuleMapper ruleMapper;
    private final BizHealthRecordMapper recordMapper;

    @Override
    public Map<String, Object> addRecordAndEvaluate(BizHealthRecord rec) {
        BizEmployee emp = employeeMapper.findById(rec.getEmployeeId());
        if (emp == null) throw new IllegalArgumentException("员工不存在: " + rec.getEmployeeId());

        BizIndicatorRule rule = ruleMapper.findBestRule(rec.getIndicatorType(), emp.getGender());
        String level = "UNKNOWN";
        String advice = "暂无规则";
        boolean abnormal = false;

        if (rule != null) {
            BigDecimal v = rec.getIndicatorValue();
            if (rule.getLowValue() != null && v.compareTo(rule.getLowValue()) < 0) abnormal = true;
            if (rule.getHighValue() != null && v.compareTo(rule.getHighValue()) > 0) abnormal = true;
            level = abnormal ? "ABNORMAL" : "NORMAL";
            advice = rule.getAdvice() == null ? "" : rule.getAdvice();
            if (abnormal && !advice.isEmpty()) advice = "超出阈值：" + advice;

            if (rec.getUnit() == null && rule.getUnit() != null) rec.setUnit(rule.getUnit());
        }

        recordMapper.insert(rec);

        Map<String, Object> ret = new HashMap<>();
        ret.put("recordId", rec.getId());
        ret.put("status", level);
        ret.put("advice", advice);
        ret.put("rule", rule);
        return ret;
    }

    @Override
    public Map<String, Object> listByEmpNo(String empNo, int page, int size) {
        var emp = employeeMapper.findByEmpNo(empNo);
        if (emp == null) throw new IllegalArgumentException("员工不存在: " + empNo);

        int ps = Math.max(size, 1);
        int offset = (Math.max(page, 1) - 1) * ps;

        var list = recordMapper.listByEmployee(emp.getId(), offset, ps);
        long total = recordMapper.countByEmployee(emp.getId());

        Map<String, Object> ret = new HashMap<>();
        ret.put("total", total);
        ret.put("list", list);
        return ret;
    }
}
