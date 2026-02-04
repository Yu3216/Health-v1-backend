package com.yu.health.mapper;

import com.yu.health.domain.BizEmployee;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BizEmployeeMapper {
    BizEmployee findByEmpNo(@Param("empNo") String empNo);
    BizEmployee findById(@Param("id") Long id);
}
