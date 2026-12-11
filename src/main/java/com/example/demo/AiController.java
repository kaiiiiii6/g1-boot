package com.example.demo;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import javax.print.attribute.standard.Media;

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

    @GetMapping(value = "/ai/stream",produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> stream(@RequestParam(defaultValue = "用一句话介绍你自己") String p){
        return chatClient.prompt()
                .user(p)
                .stream()
                .content();
    }

    @GetMapping("/ai/book")
    public Result<BookInfo> book(@RequestParam(defaultValue = "三体") String name){
        BookInfo info=chatClient.prompt()
                .user("请介绍《"+name+"》这本书，给出书名，作者，首次出版年份")
                .call()
                .entity(BookInfo.class);

        return Result.ok(info);
    }

}
