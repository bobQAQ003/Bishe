package com.example.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot.entity.Selection;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface SelectionMapper extends BaseMapper<Selection> {
    // 根据userId查找taskId
    @Select("SELECT task_id FROM selection WHERE user_id = #{userId}")
    List<String> selectTaskIdsByUserId(@Param("userId") String userId);
    @Update("UPDATE selection SET status=1 WHERE user_id = #{userId} and task_id = #{taskId}")
    int updateStatusByPK(@Param("userId") String userId, @Param("taskId") String taskId);
}
