<template>
    <div class="login-wrapper">
        <el-card class="card-wrapper">
            <el-form
                class="form-wrapper"
                :rules="rules"
                :model="loginForm"
                ref="loginForm"
                status-icon
            >
                <h2>用户登录</h2>
                <div class="form-item-wrapper">
                    <p
                        class="el-icon-user"
                        style="height: 20px; width: 30px"
                    ></p>
                    <el-form-item prop="username" class="my-error-class">
                        <el-input
                            v-model="loginForm.username"
                            placeholder="请输入用户名"
                            size="medium"
                        ></el-input>
                    </el-form-item>
                </div>
                <div class="form-item-wrapper">
                    <p
                        class="el-icon-lock"
                        style="height: 20px; width: 30px"
                    ></p>
                    <el-form-item prop="password">
                        <el-input
                            type="password"
                            v-model="loginForm.password"
                            placeholder="请输入密码"
                            size="medium"
                            show-password
                        ></el-input>
                    </el-form-item>
                </div>
                <el-form-item>
                    <el-button type="primary" @click="submitForm" size="medium"
                        >登录</el-button
                    >
                    <el-button
                        type="primary"
                        @click="handleRegister"
                        size="medium"
                        >注册</el-button
                    >
                </el-form-item>
            </el-form>
        </el-card>
    </div>
</template>

<script>
import request from "@/utils/request";
import CryptoJS from "crypto-js";

export default {
    data() {
        var checkUsername = (rule, value, callback) => {
            const reg = /[\u4e00-\u9fa5]/;
            if (!value) {
                return callback(new Error("用户名不能为空"));
            }
            setTimeout(() => {
                if (reg.test(value)) {
                    callback(new Error("不能含有中文"));
                } else {
                    callback();
                }
            }, 1000);
        };
        var checkPassword = (rule, value, callback) => {
            if (value.length < 6) {
                return callback(new Error("密码至少6位"));
            } else {
                return callback();
            }
        };
        return {
            loginForm: {
                username: this.$route.query.username,
                password: "",
            },
            rules: {
                username: [{ validator: checkUsername, trigger: "blur" }],
                password: [{ validator: checkPassword, trigger: "blur" }],
            },
        };
    },
    methods: {
        //先进行简单的校验，校验通过再发送请求
        submitForm() {
            this.$refs.loginForm.validate((valid) => {
                if (valid) {
                    //this.loginForm.password = CryptoJS.MD5(this.loginForm.password).toString();
                    const formData = Object.assign({}, this.loginForm);
                    formData.password = CryptoJS.MD5(formData.password).toString()
                    this.handleLogin(formData);
                } else {
                    return;
                }
            });
        },
        //请求登录
        handleLogin(formData) {
            console.log(formData);
            request
                .post("/user/login", formData)
                .then((response) => {
                    switch (response.msg) {
                        case "success":
                            this.$message.success("登录成功");
                            if (formData.username == "admin") {
                                // 如果登录成功，保存用户名到本地存储
                                //localStorage.setItem("userId", response.userId);
                                //用于路由守卫
                                window.sessionStorage.setItem("userId",response.userId);
                                this.$router.push("/admin");
                                this.resetForm("loginForm");
                            } else {
                                // 如果登录成功，保存用户名到本地存储
                                //localStorage.setItem("userId", response.userId);
                                //用于路由守卫
                                window.sessionStorage.setItem("userId",response.userId);
                                // 触发一个事件，将用户ID传递给父组件
                                this.$emit("login-success", response.userId);
                                this.$router.push("/index/home");
                                this.resetForm("loginForm");
                            }
                            break;
                        case "wrong":
                            this.$message.error("密码错误");
                            break;
                        case "none":
                            this.$message.error("用户名不存在");
                            break;
                        case "error":
                            this.$message.error("未知错误");
                            break;
                        default:
                            break;
                    }
                })
                .catch((error) => {
                    this.$message.error("网络错误");
                });
        },
        //注册
        handleRegister() {
            this.$router.push("/register");
            this.resetForm("loginForm");
        },
        resetForm(formName) {
            this.$refs[formName].resetFields();
        },
    },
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
.card-wrapper {
    width: 30%;
    height: 45%;
    border-radius: 10px;
    background-color: #f7f7f7;
}
.form-wrapper {
    display: flex;
    justify-content: center;
    flex-direction: column;
    align-items: center;
}
.form-item-wrapper {
    display: flex;
    flex-direction: row;
}
.el-input {
    width: 35vh;
}
</style>