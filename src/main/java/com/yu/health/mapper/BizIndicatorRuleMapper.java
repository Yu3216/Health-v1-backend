package com.yu.health.mapper;

import com.yu.health.domain.BizIndicatorRule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BizIndicatorRuleMapper {
    // 按优先级匹配：性别精准 > ALL；年龄段优先（当前年龄未知则忽略年龄过滤）
    BizIndicatorRule findBestRule(@Param("type") String type,
                                  @Param("gender") String gender);

    List<BizIndicatorRule> listByType(@Param("type") String type);
}
