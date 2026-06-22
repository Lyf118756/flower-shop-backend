package com.flower.controller;

import com.flower.common.Result;
import com.flower.common.ResultCode;
import com.flower.dto.LoginRequest;
import com.flower.dto.LoginResponse;
import com.flower.dto.RegisterRequest;
import com.flower.entity.User;
import com.flower.service.UserService;
import com.flower.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping("/login")
    public Result<LoginResponse> login(@Validated @RequestBody LoginRequest request) {
        User user = userService.findByUsername(request.getUsername());
        if (user == null) {
            return Result.error(ResultCode.UNAUTHORIZED, "用户名或密码错误");
        }
        
        if (!request.getPassword().equals(user.getPassword())) {
            return Result.error(ResultCode.UNAUTHORIZED, "用户名或密码错误");
        }
        
        String token = jwtUtil.generateToken(user.getId(), user.getUsername(), user.getRole());
        LoginResponse response = new LoginResponse();
        response.setUserId(user.getId());
        response.setUsername(user.getUsername());
        response.setRole(user.getRole());
        response.setToken(token);
        response.setExpireTime(System.currentTimeMillis() + 86400000L);
        return Result.success(response);
    }
    
    @PostMapping("/register")
    public Result<Void> register(@Validated @RequestBody RegisterRequest request) {
        User existing = userService.findByUsername(request.getUsername());
        if (existing != null) {
            return Result.error(ResultCode.BAD_REQUEST, "用户名已存在");
        }
        
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setRole("USER");
        
        userService.createUser(user);
        return Result.success();
    }
}