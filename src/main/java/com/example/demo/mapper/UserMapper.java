package com.example.demo.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface UserMapper {

    @Select("select id as id,username as username,password_hash as passwordHash,role as role from sys_user where username=#{username}")
    Map<String,Object> findUserByUsername(@Param("username") String username);
}
