package com.example.springboot.controller;

import com.example.springboot.entity.Task;
import com.example.springboot.entity.User;
import com.example.springboot.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    @Autowired
    private TaskService taskService;

    //保存任务
    @PostMapping
    public boolean save(@RequestBody Task task) {
        return taskService.saveChosedTask(task);
    }

    //查询所有
    @GetMapping("/")
    public List<Task> getAll(){
        return taskService.list();
    }

    //删除
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Integer id) {
        return taskService.removeById(id);
    }
}
