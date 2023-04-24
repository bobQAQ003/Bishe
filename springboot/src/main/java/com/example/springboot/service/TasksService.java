package com.example.springboot.service;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.Image;
import com.example.springboot.entity.Tasks;
import com.example.springboot.mapper.ImageMapper;
import com.example.springboot.mapper.TaskImageMapper;
import com.example.springboot.mapper.TasksMapper;
import org.apache.logging.log4j.util.Strings;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class TasksService extends ServiceImpl<TasksMapper, Tasks>{

    @Resource
    private TaskImageMapper taskImageMapper;

    @Resource
    private ImageMapper imageMapper;

    /**
     * @description admin获取所有用户发布任务信息
     * @param[1] pageNum 当前页
     * @param[2] pageSize 页面大小，即每页展示条数
     * @param[3] name 任务名（模糊查询）
     * @param[4] taskType 任务类型（模糊查询）
     * @return IPage<Tasks>
     * @time 2023/4/22 17:54
     */
    public IPage<Tasks> getPagesInfo(Integer pageNum,Integer pageSize,String name,String taskType){

        IPage<Tasks> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Tasks> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(Strings.isNotEmpty(name),"name",name);         //模糊查询,防止为null值但是条件匹配的数据找不到
        queryWrapper.like(Strings.isNotEmpty(taskType),"task_type",taskType);
        queryWrapper.orderByDesc("created_time");

        return baseMapper.selectPage(page,queryWrapper);
    }

    /**
     * @description 获取该用户发布的任务信息
     * @param[1] pageNum 当前页
     * @param[2] pageSize 页面大小，即每页展示条数
     * @param[3] name 任务名（模糊查询）
     * @param[4] taskType 任务类型（模糊查询）
     * @param[5] username 用户名
     * @return IPage<Tasks>
     * @time 2023/4/22 20:05
     */
    public IPage<Tasks> getPublicTasks(Integer pageNum, Integer pageSize, String name, String taskType, String userId) {

        IPage<Tasks> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Tasks> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id",userId);
        queryWrapper.like(Strings.isNotEmpty(name),"name",name);         //模糊查询,防止为null值但是条件匹配的数据找不到
        queryWrapper.like(Strings.isNotEmpty(taskType),"task_type",taskType);
        queryWrapper.orderByDesc("created_time");

        return baseMapper.selectPage(page,queryWrapper);
    }

    /**
     * @description 获取“任务广场”展示的任务信息，同时获取一张图片作为封面
     * @return JSONArray
     * @time 2023/4/24 20:26
     */
    public JSONArray getAll(){
        //获得所有的任务
        List<Tasks> tasks = baseMapper.selectList(null);
        //转为json数组
        JSONArray jsonArray = JSONArray.parseArray(JSON.toJSONString(tasks));

        for (int i = 0; i < jsonArray.size(); i++) {
            //取出每一个json对象
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            //拿到taskId，通过taskId完成多表联查，找到图片url
            String taskId = jsonObject.getString("taskId");
            String imageId = taskImageMapper.selectImageIdByTaskId(taskId);
            String url = imageMapper.selectUrlByImageId(imageId);
            //为这个json对象添加新的字段url
            jsonObject.put("url",url);
        }
        return jsonArray;
    }

    public JSONArray getTasksToshow(){
        //获得所有的任务
        List<Tasks> tasks = baseMapper.selectList(null);

        //转为json数组
        JSONArray jsonArray = JSONArray.parseArray(JSON.toJSONString(tasks));

        for (int i = 0; i < jsonArray.size(); i++) {
            //取出每一个json对象
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            //拿到taskId，通过taskId完成多表联查，找到图片url
            String taskId = jsonObject.getString("taskId");
            //通过taskId找到所有的图片id
            List<String> imageIds = taskImageMapper.selectImageIdsByTaskId(taskId);
            //queryWrapper批量查询出所有信息
            QueryWrapper<Image> imageWrapper = new QueryWrapper<>();
            imageWrapper.in("image_id",imageIds);
            //查询到的image信息
            List<Image> images = imageMapper.selectList(imageWrapper);
            //保存所有url
            JSONArray urls = new JSONArray();
            for (Image img : images) {
                urls.add(img.getUrl());
            }
            jsonObject.put("urls",urls);
        }

        return jsonArray;
    }
}
