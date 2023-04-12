<template>
  <el-container class="global" direction="vertical">
    <el-page-header @back="goBack" content="家电标注"></el-page-header>
    
    <el-main>
      <el-row :gutter="20" type="flex" justify="center">
        <el-col :span="2">
          <ul class="toolbar">
            <li>
              <el-tooltip content="平移" effect="light" placement="right">
                <el-button class="el-icon-rank"></el-button>
              </el-tooltip>
            </li>
            <li>
              <el-tooltip content="矩形" effect="light" placement="right">
                <el-button class="el-icon-crop"></el-button>
              </el-tooltip>
            </li>
            <li>
              <el-tooltip content="多边形" effect="light" placement="right">
                <el-button class="el-icon-more-outline"></el-button>
              </el-tooltip>
            </li>
            <li>
              <el-tooltip content="放大" effect="light" placement="right">
                <el-button class="el-icon-zoom-in"></el-button>
              </el-tooltip>
            </li>
            <li>
              <el-tooltip content="缩小" effect="light" placement="right">
                <el-button class="el-icon-zoom-out"></el-button>
              </el-tooltip>
            </li>
            <li>
              <el-tooltip content="保存JSON数据" effect="light" placement="right">
                <el-button class="el-icon-folder"></el-button>
              </el-tooltip>
            </li>
             <li>
              <el-tooltip content="下载图片" effect="light" placement="right">
                <el-button class="el-icon-download"></el-button>
              </el-tooltip>
            </li>
            <li>
              <el-tooltip content="撤回" effect="light" placement="right">
                <el-button class="el-icon-back"></el-button>
              </el-tooltip>
            </li>
          </ul>
        </el-col>

        <el-col :span="16">
          <div class="AILabel" id="map">
            <div style="height:900px"></div>
          </div>
        </el-col>

        <el-col :span="6">
          <div style="height: 60px; text-align: center">
            <el-button-group>
              <el-button size="small" type="primary" icon="el-icon-arrow-left">上一条</el-button>
              <el-button size="small" type="primary" >下一条<i class="el-icon-arrow-right el-icon--right"></i></el-button>
            </el-button-group>
          </div>
          <div>
            <el-form :model="formLabelAlign" :rules="rules" label-width="100px" label-position="left">
                <el-form-item label="标注文字">
                  <el-input v-model="formLabelAlign.input" placeholder="Please input" clearable  />
                </el-form-item>
                <el-form-item  label="绘制线">
                  <el-color-picker v-model="formLabelAlign.bordercolor" show-alpha />
                </el-form-item>
                <el-form-item label="文字字体颜色">
                  <el-color-picker v-model="formLabelAlign.fontColor" show-alpha />
                </el-form-item>
                <el-form-item label="文字背景颜色">
                  <el-color-picker v-model="formLabelAlign.fontbgColor" show-alpha />
                </el-form-item>
                <el-form-item label="文字边框颜色">
                  <el-color-picker v-model="formLabelAlign.fontborderColor" show-alpha/>
                </el-form-item>
                <el-form-item style="">
                  <el-button type="primary">提交</el-button>
                  <el-button>重置</el-button>
                </el-form-item>
            </el-form>
          </div>
        </el-col>
      </el-row>

    </el-main>

  </el-container>
</template>

<script>
import AILabel from "ailabel";

export default{
  name: "AILabel",
  data(){
    return{
      gMap: null,
      imgList:[
        {
          id: 1,
          src: require("@/assets/images/bg.jpg"),
          width: 1920,
          height: 1080,
          zoom: 5000,
        },
        {
          id: 1,
          src: require("@/assets/images/bg.jpg"),
          width: 1920,
          height: 1080,
          zoom: 5000,
        },
      ],
      formLabelAlign: {
        input: "author",
        bordercolor: "#00f",
        fontColor: "#0f0",
        fontbgColor: "#F4A460",
        fontborderColor: "#D2691E",
      },
    }
  },
  methods:{

    // 初始化
    initMap() {
      this.gMap = new AILabel.Map('map',{
        center: {x: 0, y: 0},   //初始中心点坐标
        zoom: 800,              //初始缩放级别
        mode: 'PAN',
        zoomWhenDrawing: true,          //绘制时可滑轮缩放
        panWhenDrawing: false,          //绘制时可到边界外自动平移
        refreshDelayWhenZooming: true,  // 缩放时是否允许刷新延时，性能更优
      })
    },

    //时间监听
    eventMap(){

    }
  }
}

</script>

<style scoped>
.global{
  width: 100%;
  height: 100%;
}
.AILabel {
  width: 100%;
  height: 100%;
  background-color: rgb(26, 26, 26);
  overflow-x: hidden;
}
.toolbar {
    width: 50px;
    /* background-color: rgba(43, 43, 43, 1); */
    border-radius: 10px;
    top: 50%;
    left: 20px;
    z-index: 999;
}
.el-page-header {
  padding-left: 20px;
  line-height: 50px;
  width: 100%;
  border-bottom: 2px solid #e6e6e6;
}
.el-row {
  margin-bottom: 20px;
}
.el-col {
  border-radius: 4px;
  border: 2px solid #e6e6e6;
}
.el-button-group{
  margin-top: 15px;
  margin-bottom: 30px;
}

</style>