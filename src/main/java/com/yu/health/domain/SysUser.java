package com.yu.health.domain;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SysUser {
    private Long id;
    private String username;
    private String password;
    private String realName;
    private String role;        // ADMIN/EMP
    private Integer status;     // 1=启用
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
