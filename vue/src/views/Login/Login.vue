<template>
  <div class="login-wrapper">
    <el-card class="card-wrapper">
      <el-form class="form-wrapper" :model="loginForm" ref="loginForm">
        <h2>用户登录</h2>
        <el-form-item prop="username">
          <div class="form-item-wrapper">
            <p class="el-icon-user" style="height:20px;width:30px"></p>
            <el-input v-model="loginForm.username" placeholder="请输入用户名" size="medium"></el-input>
          </div>
        </el-form-item>
        <el-form-item  prop="password">
          <div class="form-item-wrapper">
            <p class="el-icon-lock" style="height:20px;width:30px"></p>
            <el-input type="password" v-model="loginForm.password" placeholder="请输入密码" size="medium" show-password></el-input>
          </div>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleLogin" size="medium">登录</el-button>
          <el-button type="primary" @click="handleRegister" size="medium">注册</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import request from '@/utils/request';

export default {
  data() {
    return {
      loginForm: {
        username: "",
        password: ""
      }
    };
  },
  methods: {
    handleLogin() {
      request.get("/user/login",{
        params:{
          username: this.loginForm.username,
          password: this.loginForm.password
        }
      })
      .then(response => {
        if(response) this.$message.success("成功")
        else this.$message.error("失败")
      })
      .catch(error =>{
        this.$message.error("传输失败",error)
      })
    },
    handleRegister(){

    }
  }
};
</script>


<style scoped>
.login-wrapper {
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: #fbfcff;
}
.h2 {
  font-size: 22px;
  margin-bottom: 20px;
}
.card-wrapper{
  width: 30%;
  height: 45%;
  border-radius: 10px;
  background-color: #F7F7F7;
}
.form-wrapper{
  display: flex;
  justify-content: center;
  flex-direction: column;
  align-items: center;
}
.form-item-wrapper{
  display: flex;
  flex-direction: row;
}
.el-input{
  width: 30vh;
}
</style>