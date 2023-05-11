package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

@Data
@TableName(value = "user")
public class User {

    @TableId(value = "user_id")
    private String userId;

    @TableField(value = "username")
    private String username;

    @TableField("nickname")
    private String nickname;

    @TableField(value = "password")
    private String password;

    @TableField("mail")
    private String mail;

    @TableField(value = "accuracy")
    private Double accuracy;

    @TableField(value = "credits")
    private Double credits;

}
