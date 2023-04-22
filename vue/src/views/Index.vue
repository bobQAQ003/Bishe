<template>
  <div style="height: 100%">
    <el-container style="height: 100%" direction="vertical">
        <el-menu
          :default-active="$route.path"
          router
          class="el-menu-demo"
          mode="horizontal"
          @select="handleSelect"
        >
          <el-menu-item index="/index/home">任务广场</el-menu-item>
          <el-menu-item index="/index/backend">接取任务管理</el-menu-item>
          <el-menu-item index="/index/publish">发布任务管理</el-menu-item>
          <el-menu-item index="/index/user">个人中心</el-menu-item>
        </el-menu>

        <el-main style="margin: 10px">
          <router-view :userId="userId"></router-view>
        </el-main>
    </el-container>
  </div>
</template>

<style scoped>
.el-header,
.el-footer {
  background-color: #b3c0d1;
  color: #333;
  text-align: center;
  line-height: 60px;
}

.el-main {
  background-color: #ffffff;
  color: #333;
  line-height: 20px;
}

.el-row {
  margin-bottom: 50px;
}
.el-col {
  border-radius: 4px;
}
</style>

<script>

export default {
  name: "HomeView",
  data() {
    return {
      userId: null // 初始值为 null
    };
  },
  mounted() {
    // 当组件挂载完成后，检查本地存储中是否保存了用户名
    const userId = localStorage.getItem("userId")
    if (userId) {
      // 如果有用户名，则将其保存到数据属性中
      this.userId = userId
    }
  },
  methods: {
    handleLoginSuccess(userId) {
      // 从登录组件传递过来的用户名
      this.userId = userId
    }
  },
};
</script>