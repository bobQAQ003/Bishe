package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName(value = "selection")
public class Selection {
    @TableId(value = "user_id")
    private String userId;

    @TableField(value = "task_id")
    private String taskId;

    @TableField(value = "status")
    private Integer status;
}
