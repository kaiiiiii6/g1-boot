package com.example.demo.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface HelloLogMapper {
    @Select("select message from hello_log where id = #{id}")
     String findmessageById(@Param("id")  Long id);

    @Select("""
            select b.title as title ,h.message as message 
            from book b left join hello_log h on h.book_id=b.id
            where b.id=#{bookId}
""")
    List<Map<String,Object>> findLogByBookId(@Param("bookId") Long bookId);

    @Insert("insert into hello_log(message,book_id) values(#{message},#{bookId})")
    int insertOne(@Param("message") String message,@Param("bookId") Long bookId);
}

