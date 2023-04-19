package com.example.springboot.util;

import com.example.springboot.entity.TaskImage;
import com.example.springboot.entity.Tasks;
import lombok.Data;

import java.util.List;

@Data
public class SaveRequest {
    private Tasks tasks;
    private List<TaskImage> taskImages;
}
