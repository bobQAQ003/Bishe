<template>
  <div style="height: 100%">
    <el-container style="height: 100%" direction="vertical">
        <el-main style="margin: 10px">
          <el-row :gutter="50" type="flex" justify="center">
            <el-col :span="5" v-for="item in col_data" :key="item.idTask">
              <div class="grid-content">
                <img src="../assets/logo.png" class="img" />
                <div style="font-size: 18px; color: black; width: 100%">{{item.title}}</div>
                <div style="width: 100%;height: 20px;margin-left: 30px;margin-top: 15px;">
                  <p class="el-icon-pie-chart" style="float: left; margin: 0"></p>
                  <p style="float: left; font-size: 14px; width: 20%; margin: 0">类型：</p>
                  <p style="float: left;font-size: 14px;text-align: left;width: 70%; margin: 0;">{{item.taskType}}</p>
                </div>
                <div style="width: 100%;height: 40px; margin-left: 30px;margin-top: 10px;">
                  <p class="el-icon-document" style="float: left; margin-left: 28px; margin: 0"></p>
                  <p style="float: left; font-size: 14px; width: 20%; margin: 0">描述：</p>
                  <p style="float: left;font-size: 14px;text-align: left;width: 50%;margin: 0;line-height: 22px;">{{item.prescription}}</p>
                </div>
                <div style=" width: 100%;height: 40px;margin-top: 30px;margin-bottom: 15px;">
                  <el-button round size="medium" @click="addtowork">接取任务</el-button>
                  <el-button @click="to_try(item.taskTest)" round size="medium" >立即体验</el-button>
                </div>
              </div>
            </el-col>
            <!-- <el-col :span="5">
              <div class="grid-content">
                <img src="../assets/logo.png" class="img" />
                <div style="font-size: 18px; color: black; width: 100%">
                  文本标注
                </div>
                <div style="width: 100%;height: 20px;margin-left: 30px;margin-top: 15px;">
                  <p class="el-icon-pie-chart" style="float: left; margin: 0"></p>
                  <p style="float: left; font-size: 14px; width: 20%; margin: 0">类型：</p>
                  <p style="float: left;font-size: 14px;text-align: left;width: 70%;margin: 0;">文本任务</p>
                </div>
                <div style="width: 100%;height: 40px;margin-left: 30px;margin-top: 10px;">
                  <p class="el-icon-document" style="float: left; margin-left: 28px; margin: 0"></p>
                  <p style="float: left; font-size: 14px; width: 20%; margin: 0">描述：</p>
                  <p style="float: left;font-size: 14px;text-align: left;width: 50%;margin: 0;line-height: 22px;">根据主句文字内容，进行归类</p>
                </div>

                <div style="width: 100%;height: 40px;margin-top: 30px;margin-bottom: 15px;">
                  <el-button round size="medium">接取任务</el-button>
                  <el-button round size="medium">立即体验</el-button>
                </div>
              </div>
            </el-col>
            <el-col :span="5">
              <div class="grid-content">
                <img src="../assets/logo.png" class="img" />
                <div style="font-size: 18px; color: black; width: 100%">
                  家电标框
                </div>
                <div style="width: 100%;height: 20px;margin-left: 30px;margin-top: 15px;">
                  <p class="el-icon-pie-chart" style="float: left; margin: 0"></p>
                  <p style="float: left; font-size: 14px; width: 20%; margin: 0">类型：</p>
                  <p style=" float: left;font-size: 14px;text-align: left;width: 70%; margin: 0;">图片标框 </p>
                </div>
                <div style="width: 100%;height: 40px; margin-left: 30px;margin-top: 10px; ">
                  <p class="el-icon-document" style="float: left; margin-left: 28px; margin: 0"></p>
                  <p style="float: left; font-size: 14px; width: 20%; margin: 0">描述：</p>
                  <p style="float: left;font-size: 14px;text-align: left;width: 50%;margin: 0;line-height: 22px;">框出图片中的家电</p>
                </div>

                <div style="width: 100%;height: 40px;margin-top: 30px;margin-bottom: 15px;">
                  <el-button round size="medium" @click="addtowork">接取任务</el-button>
                  <el-button round size="medium" @click="to_try('ele')">立即体验</el-button>
                </div>
              </div>
            </el-col>
            <el-col :span="5">
              <div class="grid-content">
                <img src="../assets/logo.png" class="img" />
                <div style="font-size: 18px; color: black; width: 100%">
                  食品主体分类标注
                </div>
                <div style="width: 100%;height: 20px;margin-left: 30px;margin-top: 15px;">
                  <p class="el-icon-pie-chart" style="float: left; margin: 0"></p>
                  <p style="float: left; font-size: 14px; width: 20%; margin: 0">类型：</p>
                  <p style="float: left;font-size: 14px;text-align: left;width: 70%;margin: 0;">图片标框</p>
                </div>
                <div style="width: 100%;height: 40px;margin-left: 30px; margin-top: 10px;">
                  <p class="el-icon-document" style="float: left; margin-left: 28px; margin: 0"></p>
                  <p style="float: left; font-size: 14px; width: 20%; margin: 0">描述：</p>
                  <p style="float: left;font-size: 14px;text-align: left;width: 50%; margin: 0;line-height: 22px;">框出图片中的商品并选出对应的类别</p>
                </div>

                <div style=" width: 100%;height: 40px;margin-top: 30px;margin-bottom: 15px; ">
                  <el-button round size="medium" @click="addtowork">接取任务</el-button>
                  <el-button round size="medium" @click="to_try('food')">立即体验</el-button>
                </div>
              </div>
            </el-col> -->
          </el-row>
          <el-row :gutter="50" type="flex" justify="center">
            <el-col :span="5">
              <div class="grid-content bg-purple">
                <img src="../assets/logo.png" class="img" />
              </div>
            </el-col>
            <el-col :span="5">
              <div class="grid-content bg-purple">
                <img src="../assets/logo.png" class="img" />
              </div>
            </el-col>
            <el-col :span="5">
              <div class="grid-content bg-purple">
                <img src="../assets/logo.png" class="img" />
              </div>
            </el-col>
            <el-col :span="5">
              <div class="grid-content bg-purple">
                <img src="../assets/logo.png" class="img" />
              </div>
            </el-col>
          </el-row>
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
import { Col, Collapse } from "element-ui";
import request from '@/utils/request';

export default {
  name: "HomeView",
  data() {
    return {
      title: "无",
      type: "无",
      prescription: "无",
      col_data: {},
    };
  },
  created(){
    this.load()
  },
  methods: {
    load(){
      request.get("/task/",{
        params:{

        }
      }).then(res => {
        console.log(res)
        this.col_data = res
      })
    },
    to_try(val){
      if(val == 'cloth'){
        this.$router.push('/cloth')
      }else if(val == 'food'){
        this.$router.push('/food')
        this.$message.error("暂未开发")
      }else if(val == 'ele'){
        this.$router.push('/ele')
      }else{
        this.$message.error("暂未开发")
      }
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