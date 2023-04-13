<template>
  <el-container direction="vertical">
    <el-page-header @back="goBack" content="家电标注"></el-page-header>

    <el-main>
      <el-row :gutter="20" type="flex" justify="center">
        <el-col :span="18">
          <!-- <div class="grid-content">
            <el-image :src="require('@/assets/appliances2.jpg')"></el-image>
          </div> -->

          <ui-marker
            ref="aiPanel-editor"
            :uniqueKey="uuid"
            :ratio="16 / 9"
            :imgUrl="currentInfo.currentBaseImage"
            @vmarker:onImageLoad="onImageLoad"
          >
          </ui-marker>
        </el-col>

        <el-col :span="6">
          <!-- 上、下条标注 -->
          <div style="height: 60px; text-align: center">
            <el-button-group>
              <el-button
                size="small"
                type="primary"
                icon="el-icon-arrow-left"
                @click="changeImg('prev')"
                >上一条</el-button
              >
              <el-button size="small" type="primary" @click="changeImg('next')"
                >下一条<i class="el-icon-arrow-right el-icon--right"></i
              ></el-button>
            </el-button-group>
          </div>

          <div class="title">标签</div>
          <div class="tags" v-for="(v, i) in tags" :key="i">
            <el-button size="small" @click="setTag(v.tagName)">
              {{ v.tagName }}
            </el-button>
            <el-button
              type="danger"
              icon="el-icon-delete"
              circle
              @click="delTag(i)"
            ></el-button>
          </div>
          <el-button type="success" class="handleButton" @click="addTag"
            >添加标签</el-button
          >
          <el-button type="primary" class="handleButton" @click="submitForm"
            >提交标注</el-button
          >
        </el-col>
      </el-row>

      <!-- 添加标签 dialog -->
      <el-dialog
        width="30%"
        title="添加标签"
        :visible.sync="innerVisible"
        :before-close="beforeClose"
      >
        <el-form ref="innerForm" :model="innerForm" :rules="tep_rules">
          <el-form-item label="标签名称：" prop="tagName">
            <el-input v-model="innerForm.tagName" />
          </el-form-item>
          <el-form-item label="标签编码：" prop="tag">
            <el-input v-model="innerForm.tag" />
          </el-form-item>
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button @click="close">取 消</el-button>
          <el-button type="primary" @click="createForm('innerForm')">
            确 定
          </el-button>
        </div>
      </el-dialog>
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

/* 标注 */
.title {
  text-align: center;
  font-weight: bold;
  margin-bottom: 15px;
}
.tags {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 0;
}
.handleButton {
  width: 100%;
  margin-left: 5px;
  margin-bottom: 10px;
}
</style>

<script>
import { AIMarker } from "vue-picture-bd-marker";

export default {
  name: "stagePicPage",
  components: { "ui-marker": AIMarker },
  data() {
    return {
      uuid: "0000001",
      //当前图片的信息，包括原本图片长宽高尺寸
      currentInfo: {
        currentBaseImage:
          "",
        rawW: 0,
        rawH: 0,
        currentW: 0,
        currentH: 0,
        checked: false, //是否被标记
        data: [],
      },
      //***************************
      pics: [
        {
          readyImage: "https://img95.699pic.com/photo/40008/6889.jpg",
        },
        {
          readyImage: "https://img95.699pic.com/element/40177/3767.png_300.png",
        },
        {
          readyImage: "https://img95.699pic.com/element/40177/3868.png_300.png",
        },
        {
          readyImage: "https://img95.699pic.com/element/40160/8462.png_300.png",
        },
        {
          readyImage: "https://img95.699pic.com/photo/50177/4493.jpg_wh300.jpg",
        },
      ],
      active: 0, //当前图片
      picTotal: 10, //照片总数

      //*********************** */
      tags: [
        {
          tagName: "冰箱",
          tag: "0x0001",
        },
        {
          tagName: "电磁炉",
          tag: "0x0002",
        },
      ],
      allInfo: [], //存储过程中图片的矩形信息
      imageInfo: [], // 存储图片原始信息

      //添加标签的表格
      innerVisible: false, //显示表格
      innerForm: {
        tagName: "",
        tag: "",
      },
      //表单验证规则
      tep_rules: {
        tagName: [{ required: true, message: "请输入", trigger: "blur" }],
        tag: [{ required: true, message: "请输入", trigger: "blur" }],
      },
    };
  },
  mounted() {
    this.onImageLoad();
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

    /**记录图片当前的大小和原始大小 data={rawW,rawH,currentW,currentH} */
    onImageLoad(data) {
      console.log(data);
      this.imageInfo = data;
      console.log("首次加载图片："+ this.currentInfo.currentBaseImage)
    },
    //当控件准备完成后回调，参数为 uniqueKey
    onReady() {},

    //给标注框设置tag
    setTag(v) {
      this.$refs["aiPanel-editor"].getMarker().setTag(v);
    },

    //添加、删除标签种类
    addTag() {
      this.innerVisible = true;
      this.innerForm.tagName = "";
      this.innerForm.tag = "";
    },
    delTag(index) {
      this.tags.splice(index, 1);
    },

    //tag表单操作
    close() {
      this.innerVisible = false;
      this.$refs["innerForm"].resetFields();
    },
    beforeClose(done) {
      this.$refs["innerForm"].resetFields();
      done();
    },
    createForm(formName) {
      this.$refs[formName].validate((valid) => {
        if (valid) {
          for (let index in this.tags) {
            let item = this.tags[index];
            if (
              item.tagName === this.innerForm.tagName ||
              item.tag === this.innerForm.tag
            ) {
              this.$message.warning("标签名或标签值已存在，请重新输入");
              return;
            }
          }
          this.tags.push({
            tagName: this.innerForm.tagName,
            tag: this.innerForm.tag,
          });
          this.innerVisible = false;
        }
      });
    },

    //提交标注
    submitForm() {
      let data = this.$refs["aiPanel-editor"].getMarker().getData();

      this.allInfo = data;
      console.log(this.allInfo);

      let size = {
        width: this.imageInfo.rawW,
        height: this.imageInfo.rawH,
      };
      let xmin =
        (parseInt(
          this.allInfo[0].position.x.substring(
            0,
            this.allInfo[0].position.x.length - 1
          )
        ) *
          size.width) /
        100;
      console.log(xmin, "左上");
      let ymin =
        (parseInt(
          this.allInfo[0].position.y.substring(
            0,
            this.allInfo[0].position.y.length - 1
          )
        ) *
          size.height) /
        100;
      console.log(ymin, "右上");
      let xmax =
        (parseInt(
          this.allInfo[0].position.x1.substring(
            0,
            this.allInfo[0].position.x1.length - 1
          )
        ) *
          size.width) /
        100;
      console.log(xmax, "右上");
      let ymax =
        (parseInt(
          this.allInfo[0].position.y1.substring(
            0,
            this.allInfo[0].position.y1.length - 1
          )
        ) *
          size.height) /
        100;
      console.log(ymax, "左上");

      console.log(
        (xmax - xmin).toFixed(2),
        (ymax - ymin).toFixed(2),
        "计算矩形宽高"
      );
    },

    /**切换图片*/
    changeImg(v){
      if(v == 'prev'){
        this.active--;
      }else{
        this.active++;
      }
      if(this.active==-1)this.active=this.pics.length-1
      if(this.active==this.pics.length) this.active=0;
      this.currentInfo.currentBaseImage = this.pics[this.active].readyImage
      console.log(this.pics[this.active].readyImage)
    },
  },
};
</script>