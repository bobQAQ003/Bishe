package com.example.springboot.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.config.UploadConfig;
import com.example.springboot.entity.LabelPics;
import com.example.springboot.entity.Task;
import com.example.springboot.mapper.LabelPicsMapper;
import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientResponse;
import com.sun.jersey.api.client.WebResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


@Service
public class LabelPicsService extends ServiceImpl<LabelPicsMapper, LabelPics> {
    public boolean saveLabelingPics(MultipartFile multipartFile) {
        // 将byte数组转换为Blob对象
        String uploadPath = UploadConfig.uploadPath;
        String uuid = UploadConfig.uuid;
        //新文件名前缀
        String fileNamePrefix = UploadConfig.fileNamePrefix;
        //新文件名后缀
        String fileNameSuffix = UploadConfig.fileNameSuffix;
        String newFileName=uuid+fileNamePrefix+fileNameSuffix;
        System.out.println("图片原始名字：" + multipartFile.getOriginalFilename());
        System.out.println("图片路径：" + uploadPath+newFileName);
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
