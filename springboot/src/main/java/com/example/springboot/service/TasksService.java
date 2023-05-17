package com.example.springboot.service;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.*;
import com.example.springboot.mapper.*;
import com.example.springboot.util.ResultIntegration;
import com.example.springboot.util.TaskAssign;
import org.apache.logging.log4j.util.Strings;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

@Service
public class TasksService extends ServiceImpl<TasksMapper, Tasks>{

    @Resource
    private TaskImageMapper taskImageMapper;

    @Resource
    private ImageMapper imageMapper;

    @Resource
    private UserMapper userMapper;

    @Resource
    private LabelInfosMapper labelInfosMapper;

    @Resource
    private SelectionMapper selectionMapper;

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
     * @description 任务广场的任务展示
     * @return JSONArray
     * @time 2023/5/9 17:36
     */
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
            List<Image> imgs = imageMapper.selectList(imageWrapper);
            //保存所有图片信息
            JSONArray images = new JSONArray();
            images.addAll(imgs);
            jsonObject.put("images",images);
        }

        return jsonArray;
    }

    /**
     * @description 任务广场的任务分配-根据用户的准确度
     * @param[1] userId
     * @return JSONArray
     * @time 2023/5/9 22:36
     */
    public JSONArray Assign(String userId) {
        //获得所有的任务
        List<Tasks> tasks = baseMapper.selectList(null);
        //转为json数组
        JSONArray jsonArray = JSONArray.parseArray(JSON.toJSONString(tasks));
        //获取当前用户准确度
        Double accuracy = userMapper.selectUserAccuracy(userId);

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
            List<Image> imgs = imageMapper.selectList(imageWrapper);
            //保存所有图片信息
            JSONArray images = new JSONArray();
            images.addAll(imgs);
            jsonObject.put("images",images);
        }

        return TaskAssign.AssignByAccuracy(jsonArray,accuracy);
    }


    /**
     * @description 包含结果整合的已发布任务情况查看,包括图片的基本信息，预期结果、已设置的预期结果
     * @param[1] taskId
     * @return JSONArray
     * @time 2023/5/10 16:54
     */
    public JSONArray workCheck(String taskId) {
        JSONArray jsonArray = new JSONArray();
        JSONArray result = new JSONArray();
        //通过taskId找到所有的图片id
        List<String> imageIds = taskImageMapper.selectImageIdsByTaskId(taskId);
        //queryWrapper批量查询出所有图片信息
        QueryWrapper<Image> imageWrapper = new QueryWrapper<>();
        imageWrapper.in("image_id",imageIds);
        //查询到的image信息
        List<Image> imgs = imageMapper.selectList(imageWrapper);
        jsonArray.addAll(imgs);
        for (int i = 0; i < jsonArray.size(); i++) {
            JSONObject imageObj = jsonArray.getJSONObject(i);
            String id = imageObj.getString("imageId");
            List<String> textInfo = labelInfosMapper.selectAllTextById(id);
            String predict = ResultIntegration.predict(textInfo);
            imageObj.put("predict",predict);
            String setPredict = taskImageMapper.selectPredict(id);
            imageObj.put("setPredict",setPredict);
            result.add(imageObj);
        }
        return result;
    }

    /**
     * @description 设置预期结果，防止每次第一位标注者的结果都是100%
     * @param[1] imgId
     * @param[2] setting
     * @return boolean
     * @time 2023/5/17 18:10
     */
    public boolean setPredict(String imgId,String setting){

        return taskImageMapper.updatePredict(imgId,setting);
    }

    /**
     * @description 导出为excel所需要的数据
     * @param[1] taskId
     * @return JSONObject
     * @time 2023/5/14 18:57
     */
    public JSONObject exportExcel(String taskId) {
        JSONObject result = new JSONObject();
        //找到该任务的所有标注信息
        QueryWrapper<LabelInfos> infosQueryWrapper = new QueryWrapper<>();
        infosQueryWrapper.eq("id_task",taskId);
        List<LabelInfos> infosList = labelInfosMapper.selectList(infosQueryWrapper);
        List<Map<String,String>> arr = new ArrayList<>();
        //遍历标注信息，取出想要的内容
        for (int i = 0; i < infosList.size(); i++) {
            //找到信息
            String userId = infosList.get(i).getIdUser();
            String username = userMapper.selectUsername(userId);
            String imgId = infosList.get(i).getIdImg();
            String imgName = imageMapper.selectImageName(imgId);
            String text = infosList.get(i).getText();
            String time = labelInfosMapper.selectTime(taskId,imgId,userId);
            //组成键值对形式
            Map<String,String> tmp = new LinkedHashMap<>();
            tmp.put("图片id",imgId);
            tmp.put("图片名",imgName);
            tmp.put("标注者用户名",username);
            tmp.put("标注结果",text);
            tmp.put("操作时间",time);
            arr.add(tmp);
        }
        String taskName = baseMapper.selectTaskName(taskId);
        String description = baseMapper.selectTaskDescription(taskId);
        //添加返回
        result.fluentPut("dataArr",arr).fluentPut("exportName",taskName).fluentPut("exportHeader",description);

        return result;
    }

    //user-删除某一已选择任务
    public boolean removeChosed(String taskId, String userId) {
        QueryWrapper<Selection> selectionWrapper = new QueryWrapper<>();
        selectionWrapper.eq("user_id",userId).eq("task_id",taskId);
        int i = selectionMapper.delete(selectionWrapper);

        QueryWrapper<LabelInfos> infosWrapper = new QueryWrapper<>();
        infosWrapper.eq("id_task",taskId).eq("id_user",userId);
        int j = labelInfosMapper.delete(infosWrapper);

        if (i > 0){
            return true;
        }
        return  false;
    }

    //user-删除某一发布任务
    public boolean removePublic(String taskId) {
        QueryWrapper<Selection> selectionWrapper = new QueryWrapper<>();
        selectionWrapper.eq("task_id",taskId);

        QueryWrapper<LabelInfos> infosWrapper = new QueryWrapper<>();
        infosWrapper.eq("id_task",taskId);

        QueryWrapper<TaskImage> taskImageWrapper = new QueryWrapper<>();
        taskImageWrapper.eq("task_id",taskId);

        QueryWrapper<Image> imageWrapper = new QueryWrapper<>();
        String imgId = taskImageMapper.selectImageIdByTaskId(taskId);
        imageWrapper.eq("image_id",imgId);

        int i = selectionMapper.delete(selectionWrapper);
        int m = labelInfosMapper.delete(infosWrapper);
        int n = taskImageMapper.delete(taskImageWrapper);
        int k = imageMapper.delete(imageWrapper);
        int j = baseMapper.deleteById(taskId);
        if (j > 0){
            return true;
        }
        return false;
    }
}
