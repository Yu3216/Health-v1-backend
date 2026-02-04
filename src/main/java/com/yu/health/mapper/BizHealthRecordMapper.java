package com.yu.health.mapper;

import com.yu.health.domain.BizHealthRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BizHealthRecordMapper {

    int insert(BizHealthRecord rec);


    List<BizHealthRecord> listByEmployee(@Param("empId") Long empId,
                                         @Param("offset") int offset,
                                         @Param("size") int size);

    long countByEmployee(@Param("empId") Long empId);
}
