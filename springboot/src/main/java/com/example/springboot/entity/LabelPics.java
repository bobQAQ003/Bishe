package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.apache.ibatis.type.BlobTypeHandler;

import java.sql.Blob;

@Data
@TableName(value = "labeling_pics")
public class LabelPics {

    @TableId(value = "id_pic")
    private Integer idPic;
    @TableField(value = "id_publisher")
    private Integer idPublisher;
    @TableField(value = "id_worker")
    private Integer idWorker;
    // 将MultipartFile字段映射到Blob类型，实现文件上传
    @TableField(value = "src")
    private byte[] src;
    @TableField(value = "width")
    private Double width;
    @TableField(value = "height")
    private Double height;
    @TableField(value = "zoom")
    private Integer zoom;
}
