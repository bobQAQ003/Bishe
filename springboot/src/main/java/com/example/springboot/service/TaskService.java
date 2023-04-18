package com.example.springboot.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.config.UploadConfig;
import com.example.springboot.entity.Image;
import com.example.springboot.entity.Task;
import com.example.springboot.mapper.TaskMapper;
import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientResponse;
import com.sun.jersey.api.client.WebResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

@Service
public class TaskService extends ServiceImpl<TaskMapper, Task> {

    /**
     * @description 保存发布的任务
     * @param[1] task
     * @return boolean
     * @time 2023/4/18 19:25
     */

    public boolean savePublicTask(Task task){
        return save(task);
    }

}
