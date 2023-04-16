package com.example.springboot.controller;

import com.alibaba.fastjson.JSONObject;
import com.example.springboot.entity.LabelInfos;
import com.example.springboot.service.LabelInfosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/labeling")
public class LabelInfosController {

    @Autowired
    private LabelInfosService labelInfosService;

    @PostMapping("/upload")
    public JSONObject getImgUrl(@RequestParam MultipartFile multipartFile){
        return labelInfosService.getImgUrl(multipartFile);
    }

    @PostMapping("/saveInfos")
    public boolean saveLabelInfos(@RequestBody List<LabelInfos> labelInfos){
        return labelInfosService.saveBatch(labelInfos);
    }

}
