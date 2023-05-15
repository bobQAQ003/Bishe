package com.example.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot.entity.Image;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ImageMapper extends BaseMapper<Image> {

    //根据imageId找到图片url
    @Select("SELECT url FROM image WHERE image_id = #{imageId}")
    String selectUrlByImageId(@Param("imageId") String imageId);

    //根据imageId找到图片名
    @Select("SELECT image_name FROM image WHERE image_id = #{imageId}")
    String selectImageName(@Param("imageId") String imageId);
}
