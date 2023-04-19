package com.example.springboot.controller;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.springboot.entity.Task;
import com.example.springboot.entity.TaskImage;
import com.example.springboot.entity.Tasks;
import com.example.springboot.mapper.TaskImageMapper;
import com.example.springboot.service.TaskImageService;
import com.example.springboot.service.TasksService;
import com.example.springboot.util.SaveRequest;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/tasks")
public class TasksController {

    @Autowired
    private TasksService tasksService;

    @Autowired
    private TaskImageService taskImageService;

    //保存发布任务的信息
    @PostMapping("/savePublic")
    public boolean savePublicTask(@RequestBody SaveRequest saveRequest){
        System.out.println("tasks: "+ saveRequest.getTasks().toString());
        System.out.println("taskImage: "+ saveRequest.getTaskImages().toString());

        return tasksService.save(saveRequest.getTasks()) && taskImageService.saveBatch(saveRequest.getTaskImages());
    }

    //查出所有任务
    @GetMapping("/getTasks")
    public List<Tasks> getPublicTask(){
        return tasksService.list();
    }

    //分页查询
    //需要注意的是，这里的分页是将经过模糊查询得到的结果进行分页，并且按照时间顺序进行排序
    @GetMapping("/taskPage")
    public IPage<Tasks> findPage(@RequestParam Integer pageNum,
                                @RequestParam Integer pageSize,
                                @RequestParam (defaultValue = "")String name,
                                @RequestParam (defaultValue = "")String taskType) {
        IPage<Tasks> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Tasks> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(Strings.isNotEmpty(name),"name",name);         //模糊查询,防止为null值但是条件匹配的数据找不到
        queryWrapper.like(Strings.isNotEmpty(taskType),"task_type",taskType);
        queryWrapper.orderByDesc("created_time");
        return tasksService.page(page,queryWrapper);
    }
}
