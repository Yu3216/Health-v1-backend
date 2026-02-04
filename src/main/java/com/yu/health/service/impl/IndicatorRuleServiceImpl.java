package com.yu.health.service.impl;

import com.yu.health.domain.BizIndicatorRule;
import com.yu.health.mapper.BizIndicatorRuleMapper;
import com.yu.health.service.IndicatorRuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IndicatorRuleServiceImpl implements IndicatorRuleService {

    private final BizIndicatorRuleMapper ruleMapper;

    @Override
    public List<BizIndicatorRule> listByType(String indicatorType) {
        return ruleMapper.listByType(indicatorType);
    }
}
