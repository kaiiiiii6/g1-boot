package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service("ZhGreeting")
public class ZhGreeting implements Greeting {
    @Override
    public String hello() {
        return "你好";
    }
}
