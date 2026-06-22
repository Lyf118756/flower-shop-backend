package com.flower.service;

import com.flower.entity.User;
import com.flower.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }
    
    public User findById(Integer id) {
        return userMapper.findById(id);
    }
    
    public int createUser(User user) {
        return userMapper.insert(user);
    }
    
    // 新增管理方法
    public List<User> findAll() {
        return userMapper.findAll();
    }
    
    public void updateUserRole(Integer id, String role) {
        userMapper.updateRole(id, role);
    }
    
    public void deleteUser(Integer id) {
        userMapper.delete(id);
    }
}