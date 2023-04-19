package com.example.springboot.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.TaskImage;
import com.example.springboot.mapper.TaskImageMapper;
import org.springframework.stereotype.Service;

@Service
public class TaskImageService extends ServiceImpl<TaskImageMapper, TaskImage> {
}
