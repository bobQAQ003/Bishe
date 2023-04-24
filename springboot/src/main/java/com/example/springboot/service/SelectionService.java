package com.example.springboot.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.Selection;
import com.example.springboot.entity.Tasks;
import com.example.springboot.mapper.SelectionMapper;
import com.example.springboot.mapper.TasksMapper;
import org.apache.logging.log4j.util.Strings;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;


@Service
public class SelectionService extends ServiceImpl<SelectionMapper, Selection> {

    @Resource
    private TasksMapper tasksMapper;
    @Resource
    private SelectionMapper selectionMapper;

    /**
     * @description 查询用户已选择的任务
     * @param[1] userId
     * @return List<Tasks>
     * @time 2023/4/23 21:55
     */
    public IPage<Tasks> getall(Integer pageNum,Integer pageSize, String userId,String name,String taskType) {
        List<String> taskIds = selectionMapper.selectTaskIdsByUserId(userId);
        IPage<Tasks> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Tasks> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("task_id",taskIds);
        queryWrapper.like(Strings.isNotEmpty(name),"name",name);         //模糊查询,防止为null值但是条件匹配的数据找不到
        queryWrapper.like(Strings.isNotEmpty(taskType),"task_type",taskType);
        queryWrapper.orderByDesc("created_time");

        return tasksMapper.selectPage(page,queryWrapper);
    }

    /**
     * @description 用户接取任务的判断和保存
     * @param[1] selection
     * @return JSONObject  error-执行中出现问题; exists-任务已接取; success-接取成功
     * @time 2023/4/24 15:43
     */
    public JSONObject saveChose(Selection selection) {
        QueryWrapper<Selection> selectionWrapper = new QueryWrapper<>();
        selectionWrapper.eq("user_id",selection.getUserId());
        selectionWrapper.eq("task_id",selection.getTaskId());
        String msg = "error";
        if (selectionMapper.selectCount(selectionWrapper) > 0){
            msg = "exists";
        }else if (selectionMapper.selectCount(selectionWrapper) == 0){
            msg = "success";
            selectionMapper.insert(selection);
        }

        JSONObject res = new JSONObject();
        res.put("msg",msg);
        return res;
    }

}
