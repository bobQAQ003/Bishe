package com.example.springboot.service;


import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.User;
import com.example.springboot.mapper.UserMapper;
import com.example.springboot.util.LoginRequest;

import org.apache.logging.log4j.util.Strings;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

@Service
public class UserService extends ServiceImpl<UserMapper, User> {

    /**
     * @description 登录校验
     * @param[1] loginRequest
     * @return JSONObject: error-未知错误 success-成功 wrong-密码错误 none-用户名不存在
     * @time 2023/4/21 18:30
     */
    public JSONObject LoginCheck(LoginRequest loginRequest){
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",loginRequest.getUsername());
        String msg = "error";
        String userId = "";
        if (baseMapper.selectCount(queryWrapper) > 0){
            //用户存在
            queryWrapper.eq("password",loginRequest.getPassword());
            if (baseMapper.selectCount(queryWrapper) > 0){
                //用户存在且密码正确
                //拿到uerId
                userId = baseMapper.selectList(queryWrapper).get(0).getUserId();
                msg = "success";
            }else {
                //用户存在但是密码不对
                msg = "wrong";
            }
        }else {
            //用户不存在
            msg = "none";
        }
        JSONObject res = new JSONObject();
        res.put("msg",msg);
        res.put("userId",userId);
        return res;
    }

    /**
     * @description 注册校验
     * @param[1] user
     * @return JSONObject error-保存错误 success-成功 username_exist-用户名已存在 mail_exists-邮箱已被注册
     * @time 2023/4/21 22:27
     */

    public JSONObject RegisterCheck(User user){
        JSONObject res = new JSONObject();
        String msg = "";
        // 判断用户名是否被注册过：
        QueryWrapper<User> usernameWrapper = new QueryWrapper<>();
        usernameWrapper.eq("username", user.getUsername());
        if (baseMapper.exists(usernameWrapper)) {
            msg = "username_exist";
            res.put("msg", msg);
            return res;
        }

        // 如果用户名不存在，则检查邮箱地址是否存在：
        QueryWrapper<User> emailWrapper = new QueryWrapper<>();
        emailWrapper.eq("mail", user.getMail());
        if (baseMapper.exists(emailWrapper)) {
            msg = "mail_exists";
            res.put("msg", msg);
            return res;
        }

        // 如果用户名和邮箱都不存在，则保存注册信息
        user.setUserId(UUID.randomUUID() + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()));
        user.setAccuracy(0.6);
        int result = baseMapper.insert(user);
        if (result > 0){
            res.put("msg", "success");
        }else {
            res.put("msg", "error");
        }
        return res;
    }


    /**
     * @description admin分页获取所有用户信息
     * @param[1] pageNum 当前页
     * @param[2] pageSize 每页展示大小
     * @param[3] username 用户名（模糊查询使用）
     * @param[4] nickname 昵称（模糊查询使用）
     * @return IPage<User>
     * @time 2023/4/22 17:04
     */
    public IPage<User> getInfos(Integer pageNum,Integer pageSize,String username,String nickname){
        IPage<User> page = new Page<>(pageNum, pageSize);
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(Strings.isNotEmpty(username),"username",username);         //模糊查询,防止为null值但是条件匹配的数据找不到
        queryWrapper.like(Strings.isNotEmpty(nickname),"nickname",nickname);
        queryWrapper.orderByDesc("created_time");

        return baseMapper.selectPage(page,queryWrapper);
    }
}
