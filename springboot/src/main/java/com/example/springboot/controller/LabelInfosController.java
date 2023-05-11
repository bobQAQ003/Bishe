package com.example.springboot.controller;

import com.alibaba.fastjson.JSONObject;
import com.example.springboot.entity.LabelInfos;
import com.example.springboot.service.LabelInfosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/labelInfo")
public class LabelInfosController {

    @Autowired
    private LabelInfosService labelInfosService;


    /**
     * @description 保存标注信息（一张图片可能有多个标注信息）
     * @param[1] labelInfos
     * @return boolean
     * @time 2023/4/17 14:34
     */
    @PostMapping("/saveInfos")
    public boolean saveLabelInfos(@RequestBody List<LabelInfos> labelInfos){
        return labelInfosService.saveBatch(labelInfos);
    }

    //每个任务结束后点击按钮触发
    @GetMapping("/endWork")
    public JSONObject workFinished(@RequestParam String userId,
                                   @RequestParam String taskId){
        return labelInfosService.workFinished(userId,taskId);
    }

}
