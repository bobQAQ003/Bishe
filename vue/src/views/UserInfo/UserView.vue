<template>
  <div class="user" >
    <el-descriptions size="medium" title="用户信息" v-model="requestData">
      <el-descriptions-item label="用户名">{{requestData.username}}</el-descriptions-item>
      <el-descriptions-item label="邮箱">{{requestData.mail}}</el-descriptions-item>
      <el-descriptions-item label="个人积分">{{requestData.credits}}</el-descriptions-item>
      <el-descriptions-item label="标注准确率">{{requestData.accuracy}}</el-descriptions-item>
      <el-descriptions-item label="密码">
        <el-input style="width:200px" placeholder="修改后的密码" size="mini" ></el-input>
        <el-button type="primary" size="mini" >修改密码</el-button>
      </el-descriptions-item>
      <el-descriptions-item label="操作">
        <el-button type="warning" size="mini" @click="logOut">退出登录</el-button>
      </el-descriptions-item>
    </el-descriptions>
  </div>
</template>


<script>
import request from '@/utils/request';
import axios from 'axios';

export default {
  name: "chosedView",
  data() {
    return {
        userId: null,
        requestData: {},              //表格数据
    };
  },
  created(){
    //请求分页查询数据
    this.userId = sessionStorage.getItem("userId")
    this.load()
  },
  methods: {
    load(){
      //数据请求
      request.get("/user/userInfo",{
          params:{
            userId: this.userId
          }
        }).then(res => {
          this.requestData = res
        })
    },

    //退出登录
    logOut(){
      this.$router.replace('/')
    }

  }
}
</script>