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
          <router-view></router-view>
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
.bg-purple-dark {
  background: #99a9bf;
}

.bg-purple-light {
  background: #e5e9f2;
}
.grid-content {
  border-radius: 4px;
  min-height: 100px;
  background: #d3dce6;
  float: left;
  text-align: center;
  width: 100%;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}
.row-bg {
  padding: 10px 0;
  background-color: #f9fafc;
}
.img {
  height: 200px;
  width: 100%;
}
</style>

<script>
import { Collapse } from "element-ui";

export default {
  name: "HomeView",
  data() {
    return {
    };
  },
  methods: {
    to_cloth(){
      this.$router.push('/cloth')
    },
    to_food(){
      this.$router.push('/food')
    },
    to_ele(){
      this.$router.push('/ele')
    },
    addtowork(){
      this.$confirm('是否选择该任务？','提示',{
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'info'
      }).then(() =>{
          this.$message({
            type: 'success',
            message: '添加成功！'
          });
      }).catch(()=>{
        this.$message({
          type: 'info',
          message: '已取消添加'
        });
      });
    }
  },
};
</script>