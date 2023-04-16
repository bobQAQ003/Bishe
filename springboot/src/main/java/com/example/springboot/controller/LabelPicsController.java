package com.example.springboot.controller;

import com.alibaba.fastjson.JSONObject;
import com.example.springboot.service.LabelPicsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.sql.SQLException;

@RestController
@RequestMapping("/labeling")
public class LabelPicsController {

    @Autowired
    private LabelPicsService labelPicsService;

    @PostMapping
    public JSONObject getImgUrl(@RequestParam MultipartFile multipartFile){
        return labelPicsService.getImgUrl(multipartFile);
    }
}
