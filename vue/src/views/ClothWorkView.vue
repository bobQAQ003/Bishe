<template>
  <div style="height: 100%">
    <el-container style="height: 100%" direction="vertical">
      <div style="border-bottom: 1px solid #e6e6e6">
        <el-page-header
          @back="goBack"
          content="衣物标注"
          style="margin-left: 20px; line-height: 50px"
        >
        </el-page-header>
      </div>

      <el-main>
        <el-row :gutter="20" type="flex" justify="center">
          <el-col>
            <div class="grid-content">
              <el-image :src="require('@/assets/cloth1.jpg')"> </el-image>
            </div>
          </el-col>
          <el-col>
            <div class="grid-content">
              <!-- 上、下条标注 -->
              <div style="height: 60px">
                <el-button-group>
                  <el-button
                    size="small"
                    type="primary"
                    icon="el-icon-arrow-left"
                    >上一条</el-button
                  >
                  <el-button size="small" type="primary"
                    >下一条<i class="el-icon-arrow-right el-icon--right"></i
                  ></el-button>
                </el-button-group>
              </div>

              <!-- 类型选择表单 -->
              <el-form>
                <el-form-item label="选择类型">
                  <el-radio-group v-model="form.resouse">
                    <el-radio label="1">婚纱</el-radio>
                    <el-radio label="2">连衣裙</el-radio>
                    <el-radio label="3">T恤</el-radio>
                    <el-radio label="4">棉服</el-radio>
                    <el-radio label="5">礼服</el-radio>
                    <el-radio label="6">衬衫</el-radio>
                    <el-radio label="7">夹克</el-radio>
                    <el-radio label="8">其他</el-radio>
                  </el-radio-group>
                </el-form-item>
                <el-form-item>
                  <el-button size="small" type="primary" @click="onSubmit"
                    >确认</el-button
                  >
                </el-form-item>
              </el-form>
            </div>
          </el-col>
        </el-row>
      </el-main>
    </el-container>
  </div>
</template>

<style scoped>
.el-row {
  margin-bottom: 20px;
  &:last-child {
    margin-bottom: 0;
  }
}
.el-col {
  border-radius: 4px;
}
.grid-content {
  border-radius: 4px;
  min-height: 150px;
  /* background: #d3dce6; */
  background: #ffffff;
}
.row-bg {
  padding: 10px 0;
  background-color: #f9fafc;
}
.el-image {
  width: 60%;
  height: 60%;
  display: block;
  margin: auto;
}
.el-form {
  border-left: 2px solid #d9edf7;
  border-right: 2px solid #d9edf7;
  border-top: 2px solid #d9edf7;
  width: 80%;
  border-top-left-radius: 3px;
  border-top-right-radius: 3px;
}
.el-form-item {
  border-bottom: 2px solid #d9edf7;
}
.el-radio-group {
  line-height: 25px;
  margin-top: 10px;
  padding-left: 20px;
  margin-bottom: 0%;
}
</style>

<script>
export default {
  data() {
    return {
      radio: 1,
      form: {
        resource: "",
      },
    };
  },
  methods: {
    goBack() {
      this.$confirm("是否返回", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "info",
      }).then(() => {
        window.history.back();
      });
    },
    onsubmit() {
      console.log("submit");
    },
  },
};
</script>