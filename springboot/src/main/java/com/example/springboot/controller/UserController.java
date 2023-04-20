package com.example.springboot.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.springboot.entity.User;
import com.example.springboot.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    //注册保存
    @PostMapping("/register")
    public boolean userRegister(@RequestBody User user){
        return userService.save(user);
    }

    //登录查询
    @GetMapping("/login")
    public boolean userLogin(@RequestParam String username,@RequestParam String password){
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",username).eq("password",password);
        if(userService.getOne(queryWrapper) == null)
            return false;
        else
            return true;
    }

}
