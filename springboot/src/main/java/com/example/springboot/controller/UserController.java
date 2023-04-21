package com.example.springboot.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.springboot.entity.User;
import com.example.springboot.service.UserService;
import com.example.springboot.util.LoginRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    //注册保存
    @PostMapping("/register")
    public boolean userRegister(@RequestBody User user){
        user.setUserId(UUID.randomUUID()+new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()));
        return userService.save(user);
    }

    //登录查询
    @PostMapping("/login")
    public JSONObject userLogin(@RequestBody LoginRequest loginRequest){
        return userService.LoginCheck(loginRequest);
    }

}
