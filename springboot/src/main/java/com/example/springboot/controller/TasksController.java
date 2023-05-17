package com.example.springboot.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.springboot.entity.Tasks;
import com.example.springboot.service.SelectionService;
import com.example.springboot.service.TaskImageService;
import com.example.springboot.service.TasksService;
import com.example.springboot.util.SaveRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TasksController {

    @Autowired
    private TasksService tasksService;

    @Autowired
    private TaskImageService taskImageService;

    @Autowired
    private SelectionService selectionService;

    @PostMapping("")
    public List<Tasks> allTasks(){
        return tasksService.list();
    }


    //获取所有的任务-任务广场
    @PostMapping("/getAll")
    public JSONArray getAll(){
        return tasksService.getTasksToshow();
    }

    //任务分配-任务广场
    @GetMapping("/taskAssign")
    public JSONArray taskAssign(@RequestParam String userId){

        return tasksService.Assign(userId);
    }

    //保存当前用户发布任务的信息,包括任务图片
    @PostMapping("/savePublic")
    public boolean savePublicTask(@RequestBody SaveRequest saveRequest){
        System.out.println("tasks: "+ saveRequest.getTasks().toString());
        System.out.println("taskImage: "+ saveRequest.getTaskImages().toString());

        return tasksService.save(saveRequest.getTasks()) && taskImageService.saveBatch(saveRequest.getTaskImages());
    }


    //user-分页查询该用户发布的任务
    @GetMapping("/taskForUser")
    public IPage<Tasks> getPublicTasks(@RequestParam Integer pageNum,
                                       @RequestParam Integer pageSize,
                                       @RequestParam (defaultValue = "")String name,
                                       @RequestParam (defaultValue = "")String taskType,
                                       @RequestParam (defaultValue = "")String userId){

        return tasksService.getPublicTasks(pageNum,pageSize,name,taskType,userId);
    }

    //展示用户发布的某一条任务的工作状况
    @GetMapping("/workCheck")
    public JSONArray workCheck(@RequestParam String taskId){

        return tasksService.workCheck(taskId);
    }

    //设置用户发布的某一条任务的预期结果
    @GetMapping("/setPredict")
    public boolean setPredict(@RequestParam String imgId,
                             @RequestParam String setting){

        return tasksService.setPredict(imgId,setting);
    }

    //导出当前用户发布的某一条任务的工作结果
    @GetMapping("/export")
    public JSONObject exportExcel(@RequestParam String taskId){

        return tasksService.exportExcel(taskId);
    }

    //admin-分页查询所有用户发布的任务信息
    //需要注意的是，这里的分页是将经过模糊查询得到的结果进行分页，并且按照时间顺序进行排序
    @GetMapping("/taskForAdmin")
    public IPage<Tasks> getPagesInfo(@RequestParam Integer pageNum,
                                @RequestParam Integer pageSize,
                                @RequestParam (defaultValue = "")String name,
                                @RequestParam (defaultValue = "")String taskType) {

        return tasksService.getPagesInfo(pageNum,pageSize,name,taskType);
    }

    //admin-删除某一任务
    @DeleteMapping("/adminDel/{id}")
    public boolean adminDelete(@PathVariable String id){

        return tasksService.removeById(id);
    }

    //user-删除某一发布任务
    @DeleteMapping("/userDel/{taskId}")
    public boolean userPublicDelete(@PathVariable String taskId){

        return tasksService.removePublic(taskId);
    }

    //user-删除某一已选择任务
    @GetMapping("/userDel")
    public boolean userChosedDelete(@RequestParam String taskId,
                                    @RequestParam String userId){

        return tasksService.removeChosed(taskId,userId);
    }
}
