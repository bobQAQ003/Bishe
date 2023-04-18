package com.example.springboot.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.springboot.entity.Task;
import com.example.springboot.entity.User;
import com.example.springboot.service.TaskService;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    @Autowired
    private TaskService taskService;

    //保存发布的任务
    @PostMapping
    public boolean save(@RequestBody Task task) {
        return taskService.savePublicTask(task);
    }

    //查询所有
    @GetMapping("/")
    public List<Task> getAll(){
        return taskService.list();
        
    }

    //上传图片到服务器
    @PostMapping("/imgUpload")
    public JSONArray getImgUrl(@RequestParam MultipartFile[] imgFile){
        return taskService.getImgUrl(imgFile);
    }

    @PostMapping("/chosed")
    public boolean saveImg(@RequestBody Task task){
        System.out.println(task.toString());
        return taskService.updateById(task);
    }

    //更新已选中
    @PostMapping("/chosed")
    public boolean chosed(@RequestBody Task task){
        System.out.println(task.toString());
        return taskService.updateById(task);
    }

    //分页查询
    //需要注意的是，这里的分页是将经过模糊查询得到的结果进行分页，并且按照时间顺序进行排序
    @GetMapping("/page")
    public IPage<Task> findPage(@RequestParam Integer pageNum,
                                @RequestParam Integer pageSize,
                                @RequestParam (defaultValue = "")String title,
                                @RequestParam (defaultValue = "")String taskType) {
        IPage<Task> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Task> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("chosed",1);
        queryWrapper.like(Strings.isNotEmpty(title),"title",title);         //模糊查询,防止为null值但是条件匹配的数据找不到
        queryWrapper.like(Strings.isNotEmpty(taskType),"task_type",taskType);
        queryWrapper.orderByDesc("create_time");
        return taskService.page(page,queryWrapper);
    }

    //删除
    @DeleteMapping("/del/{id_task}")
    public boolean delete(@PathVariable Integer id_task) {
        System.out.println(id_task);
        return taskService.removeById(id_task);
    }
}
