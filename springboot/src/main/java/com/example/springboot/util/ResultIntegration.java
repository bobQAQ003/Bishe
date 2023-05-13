package com.example.springboot.util;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ResultIntegration {

    //预测标注结果
    public static String predict(List<String> textInfo){
        if (textInfo.isEmpty()){
            return "No Answer";
        }
        String result = "";
        int max = 0;
        //用字典存储字符串出现次数
        Map<String,Integer> countMap = new LinkedHashMap<>();
        for (String text: textInfo) {
            if (countMap.containsKey(text)){
                countMap.put(text,countMap.get(text)+1);
            }else {
                countMap.put(text,1);
            }
        }
        //Map.Entry<String, Integer> 是 Java 中用于表示键值对的对象,
        for (Map.Entry<String,Integer> entry : countMap.entrySet()) {
            if (entry.getValue() > max){
                max = entry.getValue();;
                result = entry.getKey();
            }
        }

        return result;
    }
}
