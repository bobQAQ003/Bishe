package com.example.springboot.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.springboot.entity.Selection;
import com.example.springboot.entity.Tasks;
import com.example.springboot.service.SelectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/selection")
public class SelectionController {

    @Autowired
    private SelectionService selectionService;

    //选择任务，并保存至selection表中
    @PostMapping("/chose")
    public JSONObject choseTask(@RequestBody Selection selection){

        return selectionService.saveChose(selection);
    }

    //找出该用户已选的任务
    @GetMapping("/show")
    public IPage<Tasks> showChosed(@RequestParam Integer pageNum,
                                   @RequestParam Integer pageSize,
                                   @RequestParam String userId,
                                   @RequestParam (defaultValue = "")String name,
                                   @RequestParam (defaultValue = "")String taskType){

        return selectionService.getall(pageNum,pageSize,userId,name,taskType);
    }

    //获取任务信息，用于任务工作
    @GetMapping("/work")
    public JSONObject getWorkInfo(@RequestParam String taskId){

        return selectionService.getWorkInfo(taskId);
    }
}
