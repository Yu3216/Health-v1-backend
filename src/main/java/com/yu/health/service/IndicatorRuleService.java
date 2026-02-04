package com.yu.health.service;

import com.yu.health.domain.BizIndicatorRule;

import java.util.List;

public interface IndicatorRuleService {
    List<BizIndicatorRule> listByType(String indicatorType);
}
