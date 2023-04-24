package com.example.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot.entity.TaskImage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TaskImageMapper extends BaseMapper<TaskImage> {

    //根据taskId找到一条imageId
    @Select("SELECT image_id FROM task_image WHERE task_id = #{taskId} limit 1")
    String selectImageIdByTaskId(@Param("taskId") String taskId);

    //根据taskId找到所有imageId
    @Select("SELECT image_id FROM task_image WHERE task_id = #{taskId}")
    List<String> selectImageIdsByTaskId(@Param("taskId") String taskId);
}
