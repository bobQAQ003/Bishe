package com.example.springboot.service;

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
import java.util.ArrayList;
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
        List<Tasks> tasks = new ArrayList<>();
        for (String taskId : taskIds) {
            tasks.add(tasksMapper.selectTaskInfoByTaskId(taskId));
        }
        System.out.println(tasks.toString());
        IPage<Tasks> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Tasks> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(Strings.isNotEmpty(name),"name",name);         //模糊查询,防止为null值但是条件匹配的数据找不到
        queryWrapper.like(Strings.isNotEmpty(taskType),"task_type",taskType);
        queryWrapper.orderByDesc("created_time");

        return tasksMapper.selectPage(page,queryWrapper);
    }
}
