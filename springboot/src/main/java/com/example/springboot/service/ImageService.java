package com.example.springboot.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.config.UploadConfig;
import com.example.springboot.entity.Image;
import com.example.springboot.mapper.ImageMapper;
import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.WebResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class ImageService  extends ServiceImpl<ImageMapper, Image> {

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

    /**
     * @description 保存发布任务的图片
     * @param[1] image
     * @return boolean
     * @time 2023/4/18 19:26
     */

    public boolean saveTaskImg(List<Image> images) {
        System.out.println(images.get(0).toString());
        return saveBatch(images);
    }
}
