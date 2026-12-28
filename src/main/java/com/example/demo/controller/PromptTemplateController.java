package com.example.demo.controller;

import com.example.demo.common.Result;
import org.springframework.core.io.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/ai")
public class PromptTemplateController {
    private final PromptTemplate promptTemplate;
    private final ChatClient chatClient;
    private final Resource questionResource;

    public PromptTemplateController(
            @Value("classpath:/prompts/question.st") Resource questionResource,
            ChatClient.Builder builder){
        this.questionResource=questionResource;
        this.chatClient=builder.build();
        this.promptTemplate=new PromptTemplate(questionResource);
    }

    @GetMapping("/template/render")
    public Result<String> render(@RequestParam(defaultValue = "Spring AI 是什么") String q){
        String rendered=promptTemplate.render(Map.of("question", q));
        return Result.ok(rendered);
    }

    @GetMapping("/template")
    public Result<String> ask(@RequestParam(defaultValue = "Spring AI 是什么") String q){
        //渲染文本并上传给chatclient
        String rendered=promptTemplate.render(Map.of("question", q));
        String answer=chatClient.prompt()
                .user(rendered)
                .call()
                .content();
        return Result.ok(answer);

    }
    //另一种写法,不需要显示渲染，而是由框架使用默认渲染器渲染
//    String answer=chatClient.prompt()
//            .user(u->u.text(questionResource).param("question",q))
//            .call()
//            .content();

}
