package com.example.springboot.service;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.Tasks;
import com.example.springboot.mapper.TasksMapper;
import org.apache.logging.log4j.util.Strings;
import org.springframework.stereotype.Service;

@Service
public class TasksService extends ServiceImpl<TasksMapper, Tasks>{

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
}
