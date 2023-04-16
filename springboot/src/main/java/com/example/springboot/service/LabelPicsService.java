package com.example.springboot.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.config.UploadConfig;
import com.example.springboot.entity.LabelPics;
import com.example.springboot.entity.Task;
import com.example.springboot.mapper.LabelPicsMapper;
import com.fasterxml.jackson.databind.util.JSONPObject;
import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientResponse;
import com.sun.jersey.api.client.WebResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;


@Service
public class LabelPicsService extends ServiceImpl<LabelPicsMapper, LabelPics> {
    public JSONObject getImgUrl(MultipartFile multipartFile) {
        // 将byte数组转换为Blob对象
        String uploadPath = UploadConfig.uploadPath;
        String uuid = UUID.randomUUID().toString();
        //新文件名前缀
        String fileNamePrefix = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        //新文件名后缀
        String fileNameSuffix = ".jpg";
        String newFileName=uuid+fileNamePrefix+fileNameSuffix;
        String imgUrl = uploadPath+newFileName;
        JSONObject res = new JSONObject();
        res.put("imgUrl",imgUrl);
        System.out.println("图片原始名字：" + multipartFile.getOriginalFilename());
        try{
            //使用Jersey客户端上传文件
            Client client = Client.create();
            WebResource webResource = client.resource(uploadPath + newFileName);
            webResource.put(multipartFile.getBytes());
            System.out.println("上传成功");
            System.out.println("图片路径==》"+uploadPath+newFileName);
        }catch(Exception e){
            System.out.println("上传失败");
        }
        return res;
    }
}
