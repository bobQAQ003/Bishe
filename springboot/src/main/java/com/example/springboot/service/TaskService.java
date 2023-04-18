package com.example.springboot.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.config.UploadConfig;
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

    public boolean savePublicTask(Task task){
        return save(task);
    }

    /**
     * @description 发布的任务的图片上传服务器，获取url并返回给前端
     * @param[1] multipartFile
     * @return JSONObject
     * @time 2023/4/18 14:55
     */

    public JSONArray getImgUrl(MultipartFile[] imgFile) {

        String uploadPath = UploadConfig.taskPicsuploadPath;
        JSONArray response = new JSONArray();

        try{
            Client client = Client.create();
            for (MultipartFile file :imgFile){
                String uuid = UUID.randomUUID().toString();
                //新文件名前缀
                String fileNamePrefix = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
                //新文件名后缀
                String fileNameSuffix = ".jpg";
                String newFileName=uuid+fileNamePrefix+fileNameSuffix;
                String imgUrl = uploadPath+newFileName;

                JSONObject res = new JSONObject();
                res.put("imgUrl",imgUrl);
                response.add(res);

                WebResource webResource = client.resource(uploadPath + newFileName);
                webResource.put(file.getBytes());
            }

        }catch (Exception e){
           e.printStackTrace();
        }

        return response;
    }
}
