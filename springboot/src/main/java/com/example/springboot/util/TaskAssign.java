package com.example.springboot.util;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.example.springboot.mapper.UserMapper;

public class TaskAssign {

    /**
     * @return JSONArray
     * @description 按照用户准确度进行分配
     * @param[1] tasks 任务列表
     * @param[2] accuracy 用户准确度
     * @time 2023/5/9 23:09
     */
    public static JSONArray AssignByAccuracy(JSONArray tasks, Double accuracy) {
        //分配后的结果
        JSONArray result = new JSONArray();

        for (int i = 0; i < tasks.size(); i++){
            //取出每一个json对象
            JSONObject jsonObject = tasks.getJSONObject(i);
            //比较准确度
            if (jsonObject.getDouble("demand") < accuracy || jsonObject.getDouble("demand").equals(accuracy)){
                result.add(jsonObject);
            }
        }

            return result;
    }
}
