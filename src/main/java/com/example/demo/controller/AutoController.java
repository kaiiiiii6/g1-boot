package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.common.UnauthorizedException;
import com.example.demo.model.LoginRequest;
import com.example.demo.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AutoController {
    private final AuthService authService;

    public AutoController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/login")
    public Result<String> login(@Valid @RequestBody LoginRequest request){
        Map<String,Object> user = authService.findByUserName(request.username());
        if(user == null){
            throw new UnauthorizedException("用户名或密码错误");
        }
        return Result.ok(String.valueOf(user.get("username")));
    }
}
