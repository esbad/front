package com.zafu.pojo.dto;

import lombok.Data;

@Data
public class RegisterDTO {
    private String username;
    private String password; // 前端传来的原始密码
    private String email;
}