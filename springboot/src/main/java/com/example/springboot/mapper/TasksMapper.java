package com.example.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot.entity.Tasks;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TasksMapper extends BaseMapper<Tasks> {
    // 根据taskId查询任务信息
    @Select("SELECT * FROM tasks WHERE task_id = #{taskId}")
    Tasks selectTaskInfoByTaskId(@Param("taskId") String taskId);

    @Select("SELECT name FROM tasks WHERE task_id = #{taskId}")
    String selectTaskName(@Param("taskId") String taskId);

    @Select("SELECT description FROM tasks WHERE task_id = #{taskId}")
    String selectTaskDescription(@Param("taskId") String taskId);
}
