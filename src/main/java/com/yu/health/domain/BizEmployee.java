package com.yu.health.domain;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class BizEmployee {
    private Long id;
    private Long userId;
    private String empNo;
    private String gender;        // 'M'/'F'
    private String phone;
    private String dept;
    private LocalDate hireDate;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
