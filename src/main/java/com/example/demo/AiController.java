package com.example.demo;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AiController {

    private final ChatClient chatClient;

    public AiController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/ai/ping")
    public Result<String> ping(@RequestParam(defaultValue = "用一句话介绍你自己") String p){
        String answer = chatClient.prompt()
                .user(p)
                .call()
                .content();
        return Result.ok(answer);
    }

}
