package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName(value = "tasks")
public class Tasks {

    @TableId(value = "task_id")
    private String taskId;

    @TableField(value = "user_id")
    private String userId;

    @TableField(value = "name")
    private String name;

    @TableField(value = "task_type")
    private String taskType;

    @TableField(value = "description")
    private String description;

    @TableField(value = "task_router")
    private String taskRouter;

    @TableField(value = "credits")
    private Integer credits;

    @TableField(value = "demand")
    private Double demand;

    @TableField(value = "expect")
    private String expect;

}
