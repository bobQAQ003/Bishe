package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName(value = "task_image")
public class TaskImage {

    @TableId(value = "task_id")
    private String taskId;

    @TableField(value = "image_id")
    private String imageId;
}
