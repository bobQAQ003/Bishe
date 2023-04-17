package com.example.springboot.controller;

import com.alibaba.fastjson.JSONObject;
import com.example.springboot.entity.LabelPics;
import com.example.springboot.service.LabelPicsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/labelPics")
public class LabelPicsController {

    @Autowired
    private LabelPicsService labelPicsService;


    @PostMapping("/upload")
    public JSONObject getImgUrl(@RequestParam MultipartFile multipartFile){
        return labelPicsService.getImgUrl(multipartFile);
    }
    @PostMapping("/save")
    public boolean saveLabelPics(@RequestBody LabelPics labelPics){
        return labelPicsService.save(labelPics);
    }
}
