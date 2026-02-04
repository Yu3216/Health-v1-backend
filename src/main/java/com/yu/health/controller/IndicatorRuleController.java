package com.yu.health.controller;

import com.yu.health.service.IndicatorRuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/indicator-rules")
@RequiredArgsConstructor
public class IndicatorRuleController {

    private final IndicatorRuleService indicatorRuleService;

    @GetMapping
    public Object list(@RequestParam String indicatorType) {
        return indicatorRuleService.listByType(indicatorType);
    }
}
