package com.example.springboot.service;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.TaskImage;
import com.example.springboot.entity.Tasks;
import com.example.springboot.mapper.TaskImageMapper;
import com.example.springboot.mapper.TasksMapper;
import org.springframework.stereotype.Service;

@Service
public class TasksService extends ServiceImpl<TasksMapper, Tasks>{

}
