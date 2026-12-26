package com.example.demo.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

import java.time.LocalDateTime;

public class DemoTools {



    @Tool(description = "按名字打招呼，用于练习带参数的工具")
    public String greet(@ToolParam(description = "要打招呼的名字，例如 小明") String name){
        return "你好" + name;
    }

    @Tool(description = "获取当前的日期和时间，格式为 ISO-8601")
    public String currentTime(){
        return LocalDateTime.now().toString();
    }
    
}
