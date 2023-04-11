package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName(value = "tasks")
public class Task {
    @TableId(type = IdType.AUTO,value = "id_task")
    private Integer idTask;
    @TableField(value = "id_user")
    private Integer idUser;
    @TableField(value = "title")
    private String title;
    @TableField(value = "task_type")
    private String taskType;
    @TableField(value = "prescription")
    private String prescription;
    @TableField(value = "task_test")
    private String taskTest;
    @TableField(value = "chosed")
    private String chosed;
}
