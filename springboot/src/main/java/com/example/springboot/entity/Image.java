package com.example.springboot.entity;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName(value = "image")
public class Image {

    @TableId(value = "image_id")
    private String imageId;

    @TableField(value = "image_name")
    private String imageName;

    @TableField(value = "url")
    private String url;

}
