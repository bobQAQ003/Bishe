package com.example.springboot.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.springboot.entity.SysUser;
import com.example.springboot.service.SysUserService;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sysUser")
public class SysUserController {


    @Autowired
    private SysUserService userService;

    //更新或修改
    @PostMapping
    public boolean save(@RequestBody SysUser sysUser) {
        return userService.saveUser(sysUser);

    }

    //查询所有
    @GetMapping("/")
    public List<SysUser> index() {
        return userService.list();
    }

    //删除
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Integer id) {
        return userService.removeById(id);
    }

    //批量删除
    @PostMapping("/del/batch")
    public boolean deleteBatch(@RequestBody List<Integer> ids) {
        return userService.removeByIds(ids);
    }

    //分页查询
    @GetMapping("/page")
    public IPage<SysUser> findPage(@RequestParam Integer pageNum,
                                   @RequestParam Integer pageSize,
                                   @RequestParam (defaultValue = "")String username,
                                   @RequestParam (defaultValue = "")String email,
                                   @RequestParam (defaultValue = "")String address) {
        IPage<SysUser> page = new Page<>(pageNum, pageSize);
        QueryWrapper<SysUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(Strings.isNotEmpty(username),"username",username);         //模糊查询,防止为null值但是条件匹配的数据找不到
        queryWrapper.like(Strings.isNotEmpty(email),"email",email);
        queryWrapper.like(Strings.isNotEmpty(address),"address",address);
        queryWrapper.orderByDesc("create_time");
        return userService.page(page,queryWrapper);
    }
    //分页查询
//    @GetMapping("/page")
//    public Map<String, Object> findPage(@RequestParam Integer pageNum, @RequestParam Integer pageSize) {
//        return userService.findPage(pageNum,pageSize);
//    }
}
