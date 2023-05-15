package com.example.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    //找到用户准确度
    @Select("SELECT accuracy FROM user WHERE user_id = #{userId}")
    Double selectUserAccuracy(@Param("userId") String userId);

    //找到用户名
    @Select("SELECT username FROM user WHERE user_id = #{userId}")
    String selectUsername(@Param("userId") String userId);
}
