<template>
  <div class="login-wrapper">
    <el-card class="card-wrapper">
      <el-form class="form-wrapper" :model="registerForm" ref="registerForm">
        <h2>用户注册</h2>
        <el-form-item prop="username">
          <div class="form-item-wrapper">
            <p class="el-icon-user" style="height:20px;width:30px"></p>
            <el-input v-model="registerForm.username" placeholder="请输入用户名" size="medium"></el-input>
          </div>
        </el-form-item>
        <el-form-item prop="nickname">
          <div class="form-item-wrapper">
            <p class="el-icon-user-solid" style="height:20px;width:30px"></p>
            <el-input v-model="registerForm.nickname" placeholder="请输入昵称" size="medium"></el-input>
          </div>
        </el-form-item>
        <el-form-item  prop="password">
          <div class="form-item-wrapper">
            <p class="el-icon-lock" style="height:20px;width:30px"></p>
            <el-input type="password" v-model="registerForm.password" placeholder="请输入密码" size="medium" show-password></el-input>
          </div>
        </el-form-item>
        <el-form-item  prop="mail">
          <div class="form-item-wrapper">
            <p class="el-icon-message" style="height:20px;width:30px"></p>
            <el-input v-model="registerForm.mail" placeholder="请输入邮箱" size="medium"></el-input>
          </div>
        </el-form-item>
        <el-form-item  prop="phone">
          <div class="form-item-wrapper">
            <p class="el-icon-phone" style="height:20px;width:30px"></p>
            <el-input v-model="registerForm.phone" placeholder="手机号" size="medium"></el-input>
          </div>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleRegister" size="medium">确定</el-button>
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
      registerForm: {
        username: "",
        nickname: "",
        password: "",
        mail: "",
        phone: ""
      }
    };
  },
  methods: {
    handleRegister(){
        request.post("/user/register",this.registerForm)
        .then(response =>{
            console.log("response",response);
            this.$message.success("成功")
        })
        .catch(error => {
            console.log(error);
            this.$message.error("传输失败",error)
        })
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
  height: 70%;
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