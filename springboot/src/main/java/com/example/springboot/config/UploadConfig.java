package com.example.springboot.config;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

public class UploadConfig {

    public static final String uploadPath = "http://39.104.209.104:8080/labelPics/";

    public static final String uuid = UUID.randomUUID().toString();

    public static final String fileNamePrefix = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

    public static final String fileNameSuffix = ".jpg";
}
