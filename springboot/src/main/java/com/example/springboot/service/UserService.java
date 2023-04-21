package com.example.springboot.service;


import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.User;
import com.example.springboot.mapper.UserMapper;
import com.example.springboot.util.LoginRequest;
import com.example.springboot.util.SaveRequest;
import org.springframework.stereotype.Service;

@Service
public class UserService extends ServiceImpl<UserMapper, User> {

    /**
     * @description 登录检查
     * @param[1] loginRequest
     * @return String: error-未知错误 success-成功 wrong-密码错误 none-用户名不存在
     * @time 2023/4/21 18:30
     */
    public JSONObject LoginCheck(LoginRequest loginRequest){
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",loginRequest.getUsername());
        String result = "error";
        if (baseMapper.selectCount(queryWrapper) > 0){
            //用户存在
            queryWrapper.eq("password",loginRequest.getPassword());
            if (baseMapper.selectCount(queryWrapper) > 0){
                //用户存在且密码正确
                result = "success";
            }else {
                //用户存在但是密码不对
                result = "wrong";
            }
        }else {
            //用户不存在
            result = "none";
        }
        JSONObject res = new JSONObject();
        res.put("result",result);
        return res;
    }
}
