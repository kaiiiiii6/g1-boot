package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> onInvalid(MethodArgumentNotValidException e){
        String field=e.getBindingResult()
                .getFieldErrors().isEmpty()?"unknown":e.getBindingResult().getFieldErrors().get(0).getField();
        String msg=e.getBindingResult()
                .getFieldErrors().isEmpty()? "参数不合格":e.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        return Result.fail(400,"字段"+field+","+msg);
    }

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<Void> onRuntime(RuntimeException e){
        log.error("未预期异常",e);
        return Result.fail(500,"服务器处理失败");
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> onUnreadable(HttpMessageNotReadableException e){
        return Result.fail(400,"请求体缺失或格式不对");
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> onTyepMismatch(MethodArgumentTypeMismatchException e){
        return Result.fail(400,"参数"+e.getName()+"类型不对");
    }

    @ExceptionHandler(UnauthorizedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public Result<Void> onUnauthorized(UnauthorizedException e){
        return Result.fail(401,e.getMessage());
    }

    @ExceptionHandler(com.openai.errors.RateLimitException.class)
    @ResponseStatus(HttpStatus.TOO_MANY_REQUESTS)
    public Result<Void> onRateLimit(com.openai.errors.RateLimitException e){
        log.warn("模型限流",e);
        return Result.fail(429,"模型限流，请稍后重试");
    }

}
