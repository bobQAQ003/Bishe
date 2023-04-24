package com.example.springboot.controller;

import com.alibaba.fastjson.JSONArray;
import com.example.springboot.entity.Image;
import com.example.springboot.service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/taskImg")
public class ImageController {

    @Autowired
    private ImageService imageService;


    //发布时的图片上传到服务器
    @PostMapping("/imgUpload")
    public JSONArray getImgUrl(@RequestParam MultipartFile[] imgFile){
        return imageService.getImgUrl(imgFile);
    }

    //保存任务图片
    @PostMapping("/imgSave")
    public boolean saveImg(@RequestBody List<Image> images){
        return imageService.saveTaskImg(images);
    }

}
