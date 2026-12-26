package com.example.demo.service;


import com.example.demo.mapper.HelloLogMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
public class BookService {
    private final HelloLogMapper helloLogMapper;

    public BookService(HelloLogMapper helloLogMapper) {
        this.helloLogMapper = helloLogMapper;
    }

    public String messageById(Long id){
        return helloLogMapper.findmessageById(id);
    }

    public List<Map<String,Object>> logsOfBook(Long bookId){
        return helloLogMapper.findLogByBookId(bookId);
    }

    @Transactional
    public void insertThenMaybeThrow(boolean boom){
        helloLogMapper.insertOne("事务演示",1L);
        if(boom){
            throw new RuntimeException("演示回滚");
        }
    }
}
