<template>
  <el-container direction="vertical">
    <el-page-header @back="goBack" content="家电标注"></el-page-header>

    <el-main>
      <el-row :gutter="20" type="flex" justify="center">
        <el-col :span="15">
          <div class="grid-content">
            <el-image :src="require('@/assets/appliances1.jpg')"></el-image>
          </div>
        </el-col>

        <el-col :span="8">
          <!-- 上、下条标注 -->
          <div style="height: 60px">
            <el-button-group>
              <el-button
                size="small"
                type="primary"
                icon="el-icon-arrow-left"
                @click="previous"
                >上一条</el-button
              >
              <el-button size="small" type="primary" @click="next"
                >下一条<i class="el-icon-arrow-right el-icon--right"></i
              ></el-button>
            </el-button-group>
          </div>

          <div>{{src}}</div>
        </el-col>
      </el-row>
    </el-main>
  </el-container>
</template>

<style scoped>
.el-container {
  height: 100%;
}

.el-page-header {
  padding-left: 20px;
  line-height: 50px;
  width: 100%;
  border-bottom: 2px solid #e6e6e6;
}

.grid-content {
  border-radius: 4px;
  min-height: 150px;
  /* background: #d3dce6; */
  background: #ffffff;
}
.el-row {
  margin-bottom: 20px;
  &:last-child {
    margin-bottom: 0;
  }
}
.el-col {
  border-radius: 4px;
  border: 2px solid #e6e6e6;
}
.el-image {
  width: 70%;
  height: 40%;
  display: block;
  margin: auto;
}
</style>

<script>
export default {
  data() {
    return {
    };
  },
  methods: {
    //页头返回
    goBack() {
      this.$confirm("是否返回", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "info",
      }).then(() => {
        window.history.back();
      });
    },
    next() {
        
    },
    img_change() {
      return require("@/assets/appliances" + id + ".jpg");
    },
  },
};
</script>