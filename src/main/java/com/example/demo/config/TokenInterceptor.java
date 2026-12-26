package com.example.demo.config;

import com.example.demo.common.UnauthorizedException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;


@Component
public class
TokenInterceptor implements HandlerInterceptor {
    private static final String EXCEPTED_TOKEN = "ljk-token";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("Authorization");
        if (!EXCEPTED_TOKEN.equals(token)) {
            throw new UnauthorizedException("令牌缺失或失效");
        }

        return true;
    }
}
