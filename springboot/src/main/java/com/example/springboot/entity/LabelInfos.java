package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.sql.Timestamp;

@Data
@TableName(value = "label_infos")
public class LabelInfos {

    @TableId(value = "id_info")
    private String idInfo;

    @TableField(value = "id_task")
    private String idTask;

    @TableField(value = "id_img")
    private String idImg;

    @TableField(value = "id_user")
    private String idUser;

    @TableField(value = "text")
    private String text;

    @TableField(value = "x")
    private Double x;

    @TableField(value = "y")
    private Double y;

    @TableField(value = "width")
    private Double width;

    @TableField(value = "height")
    private Double height;

//    @TableField(value = "created_at")
//    private Timestamp createdAt;

}
