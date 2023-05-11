package com.example.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot.entity.LabelInfos;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


@Mapper
public interface LabelInfosMapper extends BaseMapper<LabelInfos>{

    @Select("SELECT text FROM label_infos WHERE id_img = #{imageId}")
    List<String> selectAllTextById(@Param("imageId") String imageId);


}
