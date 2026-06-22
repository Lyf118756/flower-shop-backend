package com.flower.dto;

import lombok.Data;

@Data
public class LoginResponse {
    private Integer userId;
    private String username;
    private String role;
    private String token;
    private Long expireTime;
}