package com.example.springboot.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.springboot.entity.User;
import com.example.springboot.service.UserService;
import com.example.springboot.util.LoginRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    //注册校验保存
    @PostMapping("/register")
    public JSONObject userRegister(@RequestBody User user){
        return userService.RegisterCheck(user);
    }

    //登录校验
    @PostMapping("/login")
    public JSONObject userLogin(@RequestBody LoginRequest loginRequest){
        return userService.LoginCheck(loginRequest);
    }

    //获取登录用户信息
    @GetMapping("/userInfo")
    public User getUser(@RequestParam String userId){

        return userService.getById(userId);
    }

    //admin获取所有用户信息-分页
    @GetMapping("/page")
    public IPage<User> getInfos(@RequestParam Integer pageNum,
                                   @RequestParam Integer pageSize,
                                   @RequestParam (defaultValue = "")String username,
                                   @RequestParam (defaultValue = "")String nickname) {
        return userService.getInfos(pageNum,pageSize,username,nickname);
    }

    //admin-用户注销删除
    @DeleteMapping("/del/{id}")
    public boolean delete(@PathVariable String id) {
        return userService.removeById(id);
    }

}
