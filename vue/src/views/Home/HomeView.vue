<template>
  <el-container style="height: 100%" direction="vertical">
      <el-main>
        <el-row :gutter="40" type="flex" justify="center" v-for="(row,index) in row_data" :key="index">
          <el-col :span="6" v-for="item in row" :key="item.idTask">
            <el-card class="card-container" shadow="always" :body-style="{ padding: '20px' }">
              <el-image :src="item.images[0].url" fit="contain" :lazy="true"></el-image>
              <div style="font-size: 18px; color: black; width: 100%;margin-top:5px; border-top:1px solid black">{{item.name}}</div>
                <div style="width: 100%;height: 20px;margin-left: 30px;margin-top: 15px;">
                    <p class="el-icon-pie-chart" style="float: left; margin: 0"></p>
                    <p style="float: left; font-size: 14px; width: 20%; margin: 0">类型：</p>
                    <p style="float: left;font-size: 14px;text-align: left;width: 70%; margin: 0;">{{item.taskType}}</p>
                </div>
                <div style="width: 100%;height: 40px; margin-left: 30px;margin-top: 10px;">
                    <p class="el-icon-document" style="float: left; margin-left: 28px; margin: 0"></p>
                    <p style="float: left; font-size: 14px; width: 20%; margin: 0">描述：</p>
                    <p style="float: left;font-size: 14px;text-align: left;width: 50%;margin: 0;line-height: 22px;">{{item.description}}</p>
                </div>
                <div style=" width: 100%;height: 40px;margin-top: 30px;margin-bottom: 15px;">
                    <el-button @click="addtowork(item)" round size="medium" :disabled="isDisable(item.chosed)">接取任务</el-button>
                    <el-button @click="to_try(item)" round size="medium" >立即体验</el-button>
                </div>
            </el-card>
          </el-col>
        </el-row>
      </el-main>
  </el-container>
</template>

<script>
import request from '@/utils/request';

export default {
  name: "HomeView",
  props: {
    userIdParent: {
      type: String,
      required: true
    }
  },  
  data() {
    return {
      userId: null,
      title: "无",            //展示内容
      type: "无",
      prescription: "无",
      col_data: {},
      row_data: [],           //存放分割的数据，4个一组
      chosed_task: {},        //保存选择的任务
      buttonName: "已接取"    //按钮名
    };
  },
  created(){
    this.userId = sessionStorage.getItem("userId")
    this.load()
  },
  methods: {
    load(){
      request.get("/tasks/taskAssign",{
        params:{
          userId: this.userId
        }
      })
      .then(res => {
        for(var i=0; i<res.length;i+=4){
          this.row_data.push(res.slice(i,i+4));
        }
        //console.log(this.row_data);
      }).catch(error =>{
        console.log("loadingError:",error);
      })
    },
    to_try(item){
      if(item.taskRouter == '选项1'){
        this.$router.push('/cloth')
      }else if(item.taskRouter == '选项2'){
        this.$router.push('/food')
        this.$message.error("暂未开发")
      }else if(item.taskRouter == '选项3'){
        this.$router.push({
          path: '/ele-label',
          query:{
            images:item.images
          }
        })
      }else if(item.taskRouter == 'label'){
        this.$router.push('/label')
      }else{
        this.$message.error("暂未开发")
      }
    },
    addtowork(item){
      //console.log("item:",item)
      this.$confirm('是否选择该任务？','提示',{
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'info'
      }).then(() =>{
        this.chosed_task = {
          userId: this.userId,
          taskId: item.taskId,
          status: 0
        }
        request.post("/selection/chose",this.chosed_task).then(res => {
          if(res.msg == "success"){
            this.$message.success("接取成功")
          }else if(res.msg == "exists"){
            this.$message.error("任务已接取")
          }else if(res.msg == "error"){
            this.$message.error("保存中发生错误")
          }
        }).catch(error => {
          this.$message.error("网络错误")
        })
      }).catch(()=>{
        this.$message({
          type: 'info',
          message: '已取消添加'
        });
      });
    },
    isDisable(chosed){
      if(chosed == 1) return true
      if(chosed == 0) return false
    }
  },
};
</script>


<style scoped>
.el-main {
  background-color: #ffffff;
  color: #333;
}

.el-row {
  margin-bottom: 50px;
  height: 75%;
}
.el-col {
  height: 100%;
  border-radius: 4px;
}
.card-container {
  display: flex;
  flex-direction: column;
  text-align: center;
  width: 100%;
  height: 100%;
}
.el-image {
  height: 200px;
  width: 100%;
  background-color: rgb(252, 250, 248);
}

.p-item{
  width: 100%;
  height: 7vh;
  display: flex;
  flex-direction: row;
}
</style>