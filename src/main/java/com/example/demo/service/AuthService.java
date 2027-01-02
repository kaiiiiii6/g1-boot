package com.example.demo.service;

import com.example.demo.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AuthService {
    private  final UserMapper userMapper;

    public AuthService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public Map<String,Object> findByUserName(String userName){
        return userMapper.findUserByUsername(userName);
    }
}
