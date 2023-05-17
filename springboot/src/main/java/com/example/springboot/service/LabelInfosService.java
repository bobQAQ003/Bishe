package com.example.springboot.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.LabelInfos;
import com.example.springboot.entity.Selection;
import com.example.springboot.entity.User;
import com.example.springboot.mapper.*;
import com.example.springboot.util.ResultIntegration;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.DecimalFormat;
import java.util.List;


@Service
public class LabelInfosService extends ServiceImpl<LabelInfosMapper, LabelInfos> {

    @Resource
    private UserMapper userMapper;
    @Resource
    private TasksMapper tasksMapper;
    @Resource
    private SelectionMapper selectionMapper;
    @Resource
    private TaskImageMapper taskImageMapper;

    /**
     * @description 每个任务结束后点击按钮触发,包括准确率计算，积分结算
     * @param[1] userId
     * @return JSONObject
     * @time 2023/5/11 15:45
     */
    public JSONObject workFinished(String userId, String taskId) {
        JSONObject result = new JSONObject();
        QueryWrapper<LabelInfos> infosQueryWrapper = new QueryWrapper<>();
        infosQueryWrapper.select("id_img","text").eq("id_user",userId).eq("id_task",taskId);
        //根据用户id和任务id找到其标注信息
        List<LabelInfos> infosList = baseMapper.selectList(infosQueryWrapper);
        double right = 0;//正确数
        double accuracy;//用户新的准确度
        for (int i = 0; i < infosList.size(); i++) {
            String id = infosList.get(i).getIdImg();
            //用户对每张图片的标注和预期结果的比较
            List<String> textInfo = baseMapper.selectAllTextById(id);

            //如果该图片的标注信息只有一条
            if (textInfo.size() == 1){
                String label = textInfo.get(0);
                String predict = taskImageMapper.selectPredict(id);
                if (label.equals(predict)) {
                    right += 1;
                }
            }else {
                String predict = ResultIntegration.predict(textInfo);
                System.out.println("预测结果:"+ predict + " 所有结果:" + textInfo.toString());
                if (infosList.get(i).getText().equals(predict)){
                    right += 1;
                }
            }

        }
        //更新该用户的准确度,更新用户积分
        User user = userMapper.selectById(userId);
        accuracy = (user.getAccuracy() + (right/infosList.size())) / 2;
        user.setAccuracy(accuracy);
        //计算积分
        int credit = tasksMapper.selectById(taskId).getCredits();
        user.setCredits(user.getCredits() + credit*accuracy);
        //更新准确度和积分
        userMapper.updateById(user);

        //更新任务状态
        int msg = selectionMapper.updateStatusByPK(userId,taskId);

        DecimalFormat df = new DecimalFormat("0.00%");
        result.put("accuracy", df.format(right/infosList.size()));
        return result;
    }
}
