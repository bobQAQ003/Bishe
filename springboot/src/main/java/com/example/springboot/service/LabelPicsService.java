package com.example.springboot.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.LabelPics;
import com.example.springboot.entity.Task;
import com.example.springboot.mapper.LabelPicsMapper;
import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientResponse;
import com.sun.jersey.api.client.WebResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

@Service
public class LabelPicsService extends ServiceImpl<LabelPicsMapper, LabelPics> {
    public boolean saveLabelingPics(MultipartFile multipartFile) throws SQLException, IOException {
        // 将byte数组转换为Blob对象
        String uploadPath = "http://39.104.209.104:8080/labelPics/";
        String originalFilename = multipartFile.getOriginalFilename();
        //新文件名前缀
        String fileNamePrefix = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        //新文件名后缀
        String fileNameSuffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFileName=fileNamePrefix+fileNameSuffix;
        System.out.println(uploadPath+newFileName);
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
        return true;
    }
}
