package com.example.demo.controller.demo;

import com.example.demo.common.Result;
import com.example.demo.mapper.HelloLogMapper;
import com.example.demo.model.GreetRequest;
import com.example.demo.service.BookService;
import com.example.demo.service.Greeting;
import com.example.demo.service.HelloService;
import com.example.demo.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

//教学演示接口，非业务
@RestController
public class HelloController {

    private final HelloService service;
    private final OrderService orderService;
    private final Greeting greeting;
    private final BookService bookService;
    private final HelloLogMapper helloLogMapper;


    @Autowired
    public HelloController(HelloService service,
                           OrderService orderService,
                           @Qualifier("EnGreeting")Greeting greeting, BookService bookService, HelloLogMapper helloLogMapper) {
        this.service = service;
        this.orderService = orderService;
        this.greeting = greeting;
        this.bookService = bookService;
        this.helloLogMapper = helloLogMapper;
    }

    @GetMapping("/hello")
    public Result<String> hello(@RequestParam(value="name",required = false)  String name){
       if(name==null){
           return Result.ok(service.greet()+" | "+orderService.order());
       }else {
           return Result.ok("hello "+name+" | "+orderService.order());
       }

    }

    @GetMapping("/hello/{name}")
    public Result<String> helloname(@PathVariable("name") String name){
           return Result.ok("hello " + name +" | " + orderService.order()) ;
    }

    @GetMapping("/greet")
    public Result<String> greet(){
        return Result.ok(greeting.hello());
    }

    @GetMapping("/boom")
    public Result<String> boom(){
       throw new RuntimeException("试一下");
    }

    @GetMapping("/hello/db/{id}")
    public Result<String> hellodb(@PathVariable("id") Long  id){
       return Result.ok(bookService.messageById(id));
    }

    @GetMapping("/book/{id}/logs")
    public Result<List<Map<String,Object>>> bookLogs(@PathVariable("id") Long  id){
       return Result.ok(bookService.logsOfBook(id));
    }

    @GetMapping("/book/log")
    public Result<String> insertLog(@RequestParam(value = "boom",required = false) boolean boom){
       bookService.insertThenMaybeThrow(boom);
       return Result.ok("done");
    }

    @PostMapping ("/echo")
    public Result<Map<String,Object>> echo(@RequestBody Map<String,Object> body){
        return Result.ok(body);
    }

    @PostMapping("/hello/json")
    public Result<String> hellojson(@Valid @RequestBody GreetRequest req){
       return Result.ok("hello " + req.getName() + " | "+orderService.order()) ;
    }

}
