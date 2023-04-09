package com.example.springboot.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.User;
import com.example.springboot.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.annotation.Resource;
import javax.jws.soap.SOAPBinding;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class UserService extends ServiceImpl<UserMapper,User> {

    //使用mybatis-plus的方法
    public boolean saveUser(User user) {
        return saveOrUpdate(user);
    }

    //原来的写法
//    @Resource
//    private UserMapper userMapper;

//    //返回更新的条数
//    public boolean (User user){
//        if (user.getId() == null){      //  没有id表示新增
//            return userMapper.insert(user);
//        }else {                         //  否则是更新
//            return userMapper.update(user);
//        }
//    }
//
//    public Map<String, Object>findPage(Integer pageNum,Integer pageSize){
//        pageNum = (pageNum -1 )* pageSize;
//        List<User> data = userMapper.selectPage(pageNum,pageSize);
//        Integer total = userMapper.selectTotal();
//        Map<String,Object> res = new HashMap<>();
//        res.put("data",data);
//        res.put("total",total);
//        return res;
//    }

}
