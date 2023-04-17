package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;


@Data
@TableName(value = "label_pics")
public class LabelPics {

    @TableId(value = "id_img")
    private Integer idImg;

    @TableField(value = "width")
    private Double width;

    @TableField(value = "height")
    private Double height;

    @TableField(value = "src")
    private String src;

    @TableField(value = "label_num")
    private Integer labelNum;

}
