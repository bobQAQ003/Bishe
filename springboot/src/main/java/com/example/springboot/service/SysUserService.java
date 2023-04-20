package com.example.springboot.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.SysUser;
import com.example.springboot.mapper.SysUserMapper;
import org.springframework.stereotype.Service;

@Service
public class SysUserService extends ServiceImpl<SysUserMapper, SysUser> {

    //使用mybatis-plus的方法
    public boolean saveUser(SysUser sysUser) {
        return saveOrUpdate(sysUser);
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
