package com.example.springboot.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.Task;
import com.example.springboot.mapper.TaskMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class TaskService extends ServiceImpl<TaskMapper, Task> {

    public boolean saveChosedTask(Task task){
        return save(task);
    }
}
