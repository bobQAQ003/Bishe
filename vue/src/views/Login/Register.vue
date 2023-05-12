<template>
  <div class="login-wrapper">
    <el-card class="card-wrapper">
      <el-form class="form-wrapper" :rules="rules" :model="registerForm" ref="registerForm">
        <h2>用户注册</h2>
        <div class="form-item-wrapper">
          <p class="el-icon-user" style="height:20px;width:30px"></p>
          <el-form-item prop="username">
            <el-input v-model="registerForm.username" placeholder="请输入用户名" size="medium"></el-input>
          </el-form-item>
        </div>
        <div class="form-item-wrapper">
          <p class="el-icon-user-solid" style="height:20px;width:30px"></p>
          <el-form-item prop="nickname">
            <el-input v-model="registerForm.nickname" placeholder="请输入昵称" size="medium"></el-input>
          </el-form-item>
        </div>
        <div class="form-item-wrapper">
          <p class="el-icon-lock" style="height:20px;width:30px"></p>
          <el-form-item  prop="password">
            <el-input type="password" v-model="registerForm.password" placeholder="请输入密码" size="medium" show-password></el-input>
          </el-form-item>
        </div>
        <div class="form-item-wrapper">
          <p class="el-icon-key" style="height:20px;width:30px"></p>
          <el-form-item  prop="checkPass">
            <el-input type="password" v-model="registerForm.checkPass" placeholder="确认密码" size="medium" show-password></el-input>
          </el-form-item>
        </div>
        <div class="form-item-wrapper">
          <p class="el-icon-message" style="height:20px;width:30px"></p>
          <el-form-item  prop="mail">
            <el-input v-model="registerForm.mail" placeholder="请输入邮箱" type="mail" size="medium"></el-input>
          </el-form-item>
        </div>
        <el-form-item>
          <el-button type="primary" @click="submitForm" size="medium">确定</el-button>
        </el-form-item>
      </el-form>
    </el-card>
    
  </div>
</template>

<script>
import request from '@/utils/request';
import CryptoJS from 'crypto-js'

export default {
  data() {
    var checkUsername = (rule, value, callback) => {
      const reg = /[\u4e00-\u9fa5]/
      if (!value) {
        return callback(new Error('用户名不能为空'));
      }
      setTimeout(() => {
        if (reg.test(value)){
          callback(new Error('不能含有中文'));
        }else{
          callback();
        }
      }, 500);
    };
    var checkNickname = (rule, value, callback) => {
      if (!value) {
        return callback(new Error('昵称不能为空'));
      }else{
        return callback();
      }
    };
    var checkPassword = (rule, value, callback) => {
      const reg = /^[a-zA-Z0-9_]+$/
      if (value.length < 6) {
        return callback(new Error('密码至少6位'));
      }else if(value.length > 16){
        return callback(new Error('密码不能超过16位'));
      }
      setTimeout(() => {
        if (!reg.test(value)){
          callback(new Error('只能是数字、大小写字母、下划线组成'));
        }else{
          callback();
        }
      }, 500);
    };
    var checkPassword2 = (rule, value, callback) => {
      if (value === '') {
        return callback(new Error('请再次输入密码'));
      }else if(value != this.registerForm.password){
        return callback(new Error('两次输入的密码不同'));
      }else{
        return callback();
      }
      
    };
    var checkMail = (rule, value, callback) => {
      const mailReg = /^([a-zA-Z0-9_-])+@([a-zA-Z0-9_-])+(.[a-zA-Z0-9_-])+/
      if (!value) {
        return callback(new Error('邮箱不能为空'))
      }
      setTimeout(() => {
        if (mailReg.test(value)) {
          callback()
        } else {
          callback(new Error('请输入正确的邮箱格式'))
        }
      }, 100)
    };
    return {
      registerForm: {
        userId: "",
        username: "",
        nickname: "",
        password: "",
        checkPass: "",
        mail: "",
      },
      rules:{
        username: [ {validator: checkUsername, trigger: ['blur', 'change']} ],
        nickname: [ {validator: checkNickname, trigger: 'blur'} ],
        password: [ {validator: checkPassword, trigger: 'blur'} ],
        checkPass: [ {validator: checkPassword2, trigger: 'blur'} ],
        mail: [ {validator: checkMail, trigger: ['blur', 'change']} ],
      }
    };
  },
  methods: {
    submitForm(){
      this.$refs.registerForm.validate(valid => {
        if(valid){
          // 使用 Object.assign 进行浅拷贝
          const formData = Object.assign({}, this.registerForm);
          // 去除确认密码字段
          delete formData.checkPass;
          formData.password = CryptoJS.MD5(formData.password).toString()
          this.handleRegister(formData)
        }else{
          console.log(this.registerForm);
          return false
        }
      });
    },
    handleRegister(formData){
      request.post("/user/register",formData)
      .then(response =>{
        switch(response.msg){
          case "success":
            this.$message.success("注册成功");
            this.$router.push({
              path: "/login",
              query: {
                username: this.registerForm.username
              }
            })
            this.resetForm("registerForm")
            break;
          case "username_exist":
            this.$message.error("用户名已存在");
            break;
          case "mail_exists":
            this.$message.error("邮箱已被注册");
            break;
          case "error":
            this.$message.error("未知错误");
            break
          default:
            break;
        }
      })
      .catch(error => {
          console.log(error);
          this.$message.error("网络错误")
      })    
    },
    resetForm(formName) {
      this.$refs[formName].resetFields();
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
  width: 35%;
  height: 65%;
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
  width: 43vh;
}
</style>