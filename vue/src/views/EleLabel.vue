<template>
  <el-container class="global" direction="vertical">
    <el-page-header @back="goBack" content="标注工作"></el-page-header>
    <el-main>
      <el-row >
        <el-col>
          <ul class="toolbar">
            <li @click="setMode('PAN')">
              <el-tooltip content="平移" effect="light" placement="right">
                <el-button class="el-icon-rank"></el-button>
              </el-tooltip>
            </li>
            <li @click="setMode('RECT')">
              <el-tooltip content="矩形" effect="light" placement="right">
                <el-button class="el-icon-crop"></el-button>
              </el-tooltip>
            </li>
            <li @click="setMode('POLYGON')">
              <el-tooltip content="多边形" effect="light" placement="right">
                <el-button class="el-icon-more-outline"></el-button>
              </el-tooltip>
            </li>
            <li @click="setMode('ZOOM+')">
              <el-tooltip content="放大" effect="light" placement="right">
                <el-button class="el-icon-zoom-in"></el-button>
              </el-tooltip>
            </li>
            <li @click="setMode('ZOOM-')">
              <el-tooltip content="缩小" effect="light" placement="right">
                <el-button class="el-icon-zoom-out"></el-button>
              </el-tooltip>
            </li>
            <li @click="saveLabelInfos" v-loading.fullscreen.lock="fullscreenLoading" element-loading-text="保存中">
              <el-tooltip content="保存标注信息" effect="light" placement="right">
                <el-button class="el-icon-folder"></el-button>
              </el-tooltip>
            </li>
            <li @click="exportImgeBlob">
              <el-tooltip content="下载图片" effect="light" placement="right">
                <el-button class="el-icon-download"></el-button>
              </el-tooltip>
            </li>
            <li @click="Revoke">
              <el-tooltip content="撤回标注操作" effect="light" placement="right">
                <el-button class="el-icon-back"></el-button>
              </el-tooltip>
            </li>
          </ul>
        </el-col>
      </el-row>

      <el-row>
          <div class="AILabel">
            <div id="map"></div>
          </div>
      </el-row>

      <el-row justify="right">
        <el-col>
          <div style="height: 60px; text-align: center">
            <el-button-group>
              <el-button @click="handlePage('prev')" :disabled="btnFlag" size="small" type="primary" icon="el-icon-arrow-left">上一条</el-button>
              <el-button disabled size="medium" type="text"> {{this.imglistInedx+1}} / {{imgList.length}} </el-button>
              <el-button @click="handlePage('next')" size="small" type="primary" >下一条<i class="el-icon-arrow-right el-icon--right"></i></el-button>
            </el-button-group>
          </div>
          <div>
            <el-form :model="formLabelAlign" :rules="rules" label-width="110px" label-position="left">
                <el-form-item label="标注文字：">
                  <!-- <el-input v-model="formLabelAlign.input" placeholder="Please input" clearable  /> -->
                    <el-radio-group v-model="formLabelAlign.input">
                      <el-radio :label="this.expect"></el-radio>
                      <el-radio label="no"></el-radio>
                    </el-radio-group>
                </el-form-item>
                <el-form-item  label="绘制线：">
                  <el-color-picker v-model="formLabelAlign.bordercolor" show-alpha />
                </el-form-item>
                <el-form-item label="文字字体颜色：">
                  <el-color-picker v-model="formLabelAlign.fontColor" show-alpha />
                </el-form-item>
                <el-form-item label="文字背景颜色：">
                  <el-color-picker v-model="formLabelAlign.fontbgColor" show-alpha />
                </el-form-item>
                <el-form-item label="文字边框颜色：">
                  <el-color-picker v-model="formLabelAlign.fontborderColor" show-alpha/>
                </el-form-item>
            </el-form>
          </div>
          <div style="text-align:center">
            <el-button type="success" size="default" v-if="btnVisible" @click="endBtn">结束</el-button>
          </div>
          
          <el-dialog
            title="提示"
            :visible.sync="dialogVisible"
            width="30%"
            :before-close="handleClose">
            <span>标注准确率为100%</span>
            <span slot="footer" class="dialog-footer">
              <el-button type="primary" @click="dialogVisible = false">返回主界面</el-button>
            </span>
          </el-dialog>

        </el-col>
      </el-row>

    </el-main>
  </el-container>
</template>

<script>
import AILabel from "ailabel";
import request from '@/utils/request';
import axios from 'axios';

export default{
  name: "AILabel",
  data(){
    return{
      gMap: null,
      gFirstImageLayer: null,   //图片图层对象
      gFirstFeatureLayer: null, //矢量图层对象
      gFirstTextLayer: null,    //text文本对象
      drawingStyle: {},         //样式
      allFeatures: [],          //保存数据
      labelInfos: [],           //传给后台标注信息,包括标注框尺寸、标注文字等
      lanelPics: {},            //保存的标注图片,包括id、宽高、标注信息条数、图片url
      imgUrl: "",               //后端返回的url
      oldfeature: null,         // 记录点击时的位置，用来判断是移动出界的话回显刚刚的操作
      imglistInedx: 0,
      btnFlag: false,
      fullscreenLoading: false,
      expect: "",
      imgList:[
        // {
        //   id: 0,
        //   src: require("../assets/images/bg.jpg"),
        //   width: 1920,
        //   height: 1080,
        //   zoom: 2500,
        // },
        // {
        //   id: 1,
        //   src: require("../assets/images/bg2.jpg"),
        //   width: 1920,
        //   height: 1080,
        //   zoom: 2500,
        // },
        // {
        //   id: 2,
        //   src: require("../assets/images/bg3.jpg"),
        //   width: 1920,
        //   height: 1080,
        //   zoom: 2500,
        // },
      ],
      formLabelAlign: {
        input: "dog",              //标签名
        bordercolor: "#00f",          //标注框颜色
        fontColor: "#0f0",            //字体颜色
        fontbgColor: "#F4A460",       //字体背景色
        fontborderColor: "#D2691E",   //字体边框色
      },
      btnVisible: false,
      dialogVisible: false,
    }
  },
  async created(){
    let images = this.$route.query.infos.images;
    this.expect = this.$route.query.infos.expect;
    for (let i = 0; i < images.length; i++) {
      try{
        const url = await this.urlToBase64(images[i].url)
        let data = {
          id: images[i].imageId,
          width: 1920,
          height: 1080,
          zoom: 2500,
          src: url
        }
        this.imgList.push(data)
      }catch(error){
        console.log("error",error);
      }
    }
    console.log("imageList",this.imgList);
    this.initMap()
  },
  methods:{
    //图片url转base64
    async urlToBase64(url){
      try{
        const response = await fetch(url);
        const data = await response.blob();
        const reader = new FileReader();
        reader.readAsDataURL(data);
        return new Promise((resolve, reject) => {
          reader.onloadend = () => {
            resolve(reader.result);
          };
          reader.onerror = (error) => {
            reject(error);
          };
        });
      }catch(error){
        console.log("error",error);
      }
    },
    //返回
    goBack() {
      this.$confirm("未完成前返回将无法获得积分", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "info",
      }).then(() => {
        window.history.back();
      });
    },
    handlePage(val){
      if(val == 'prev'){
        if(this.imgList.length != 0){
          this.imglistInedx -= 1;
          if(this.imglistInedx == -1){this.btnFlag=true; this.imglistInedx=0}
          this.switchImage(this.imgList[this.imglistInedx]);
        }
      }else if('next'){
        if(this.imglistInedx != this.imgList.length - 1){
          this.imglistInedx += 1;
          this.btnFlag=false
          this.switchImage(this.imgList[this.imglistInedx]);
        }else{
          this.$message.info("已经是最后一张了")
          this.btnVisible = true
        }       
      }
    },
    // 初始化
    initMap() {
      //实例化
      this.gMap = new AILabel.Map('map',{
        center: {x: 0, y: 0},   //初始中心点坐标
        zoom: 800,              //初始缩放级别
        mode: 'PAN',
        zoomWhenDrawing: true,          //绘制时可滑轮缩放
        panWhenDrawing: false,          //绘制时可到边界外自动平移
        refreshDelayWhenZooming: true,  // 缩放时是否允许刷新延时，性能更优
      });
      //设置事件
      this.eventMaps();
      this.switchImage(this.imgList[0]);
      this.gFirstFeatureLayer = new AILabel.Layer.Feature(
        "first-layer-feature", // id
        { name: "第一个矢量图层" }, // props
        { zIndex: 10 } // style
      );
      this.gFirstTextLayer = new AILabel.Layer.Text(
        "first-layer-text", // id
        { name: "第一个文本图层" }, // props
        { zIndex: 12, opacity: 1 } // style
      );
      this.gMap.addLayer(this.gFirstTextLayer);
      this.gMap.addLayer(this.gFirstFeatureLayer);
      // 回显
      //this.EchoData();
    },

    //事件监听
    eventMaps(){
      let gMap = this.gMap
      //绘画结束事件
      gMap.events.on('drawDone',(type,data) => {  
        //data是标注框的x，y和宽高数据，以左上角为原点
        //判断是否超出边界
        let { width, height } = this.gFirstImageLayer.imageInfo;
        //ID规则
        const relatedTextId = `label_text_id-${+new Date()}`;
        const relatedDeleteMarkerId = `label_marker_id-${+new Date()}`;
        if(type === 'RECT'){
          if(
              data.x < 0 || 
              data.y < 0 || 
              data.width + data.x >= width || 
              data.height + data.y >= height
            ){
              this.$message.error("超出边界!");
              return;
            }
            //添加feature
            const rectFeature = new AILabel.Feature.Rect(
              `rect_feature_id_${+new Date()}`, // id
              data, // shape
              {name: "RECT",textId: relatedTextId,deleteMarkerId: relatedDeleteMarkerId,},
              this.drawingStyle
            );
            this.gFirstFeatureLayer.addFeature(rectFeature);
            // 添加feature标签名
            const { x: ltx, y: lty } = data;
            const gFirstText = new AILabel.Text(
               relatedTextId, // 标签id
              {
                text: this.formLabelAlign.input,
                position: { x: ltx, y: lty },
                offset: { x: 0, y: 0 },
              }, // shape, 左上角
              {
                name: "text",
                textId: relatedTextId,
                deleteMarkerId: relatedDeleteMarkerId,
              }, // props,属性信息
              {
                fillStyle: this.formLabelAlign.fontbgColor,
                strokeStyle: this.formLabelAlign.fontborderColor,
                background: true,
                globalAlpha: 1,
                fontColor: this.formLabelAlign.fontColor,
              }//style
            );
            this.gFirstTextLayer.addText(gFirstText);
        }else if(type === 'POLYGON'){
          this.$message.error("暂未设置该方式")
        }
      });
      //点击选中事件
      gMap.events.on('featureSelected',(feature)=>{
        this.oldfeature = feature     //feature是绘制结束后生成
        // 高亮选中feature
        gMap.setActiveFeature(feature);
        const markerId = feature.props.deleteMarkerId;
        const textId = feature.props.textId;

        const mappedMarker = gMap.markerLayer.getMarkerById(markerId);
        if(feature.type === 'RECT'){
          if (mappedMarker) {
            //获取指定markerId的marker，如果没有，则返回null
            return;
          }
          // 添加delete-icon
          const gFirstMarker = new AILabel.Marker(
            markerId, // id
            {
              src: require("@/assets/images/delicon.png"),
              position: feature.getPoints()[1], // 矩形右上角,获取矩形四个顶点坐标集合
              offset: {
                x: -35,
                y: -5,
              },
              width: 5,
              height: 5,
            }, // markerInfo
            { name: "delIcon" } // props
          );
          gFirstMarker.events.on("click", (marker) => {
            // 首先删除当前marker
            gMap.markerLayer.removeMarkerById(marker.id);
            // 删除对应text
            this.gFirstTextLayer.removeTextById(textId);
            // 删除对应feature
            this.gFirstFeatureLayer.removeFeatureById(feature.id);
          });
          gMap.markerLayer.addMarker(gFirstMarker);
        }else{
          this.$message.error('暂未设置该方式')
          return;
        }
      });
      //当模式切换或单击其他地方触发
      gMap.events.on("featureUnselected", (feature) => {
        gMap.setActiveFeature(null);
        gMap.markerLayer.removeMarkerById(feature.props.deleteMarkerId);
      });
      //feature编辑完成触发
      gMap.events.on("featureUpdated",(feature,shape)=>{
        if (feature.type === "RECT") {
          // 判断是否超出边界
          let { width, height } = this.gFirstImageLayer.imageInfo;
          let data = shape;
          if (
            data.x < 0 ||
            data.y < 0 ||
            data.width + data.x >= width ||
            data.height + data.y >= height
          ) {
            feature.updateShape(this.oldfeature.shape);
            this.$message.error("超出边界!");
            return;
          }
          feature.updateShape(shape);
          const markerId = feature.props.deleteMarkerId;
          const textId = feature.props.textId;
          // 更新marker位置
          const targetMarker = this.gMap.markerLayer.getMarkerById(markerId);
          targetMarker.updatePosition(feature.getPoints()[1]);
          // 更新text位置
          const targetText = this.gFirstTextLayer.getTextById(textId);
          console.log("--targetText--", targetText);
          targetText.updatePosition(feature.getPoints()[0]);
        }else if (feature.type === "POLYGON") {
          this.$message.error("暂未设置该方式")
          return;
        }
      });
    },

        /**
     * @param mode 地图事件参数
     * @method setMode 设置地图当前状态
     */
    setMode(mode) {
      this.gMap.setMode(mode);
      switch (mode) {
        case "PAN":
          break;
        case "RECT":
          this.drawingStyle = {
            strokeStyle: this.formLabelAlign.bordercolor,
            lineWidth: this.formLabelAlign.borderwidth,
          };
          this.gMap.setDrawingStyle(this.drawingStyle);
          break;
        case "POLYGON":
          this.$message.info("暂未设计")
          // this.drawingStyle = {
          //   strokeStyle: this.formLabelAlign.bordercolor,
          //   lineWidth: this.formLabelAlign.borderwidth,
          // };
          // this.gMap.setDrawingStyle(this.drawingStyle);
          break;
        case "ZOOM+":
          this.gMap.zoomIn();
          break;
        case "ZOOM-":
          this.gMap.zoomOut();
          break;
        default:
          break;
      }
    },

    /**
     * @method switchImage 添加图片
     * @param imgObj 图片详细信息
     */
    switchImage(imgObj) {
      const initImage = imgObj.src;
      this.gFirstImageLayer && this.gMap.removeLayerById("first-layer-image");
      this.gFirstTextLayer && this.gFirstTextLayer.removeAllTexts();
      this.gFirstFeatureLayer && this.gFirstFeatureLayer.removeAllFeatures();
      this.gMap.markerLayer.removeAllMarkers();
      // 实例化图片层
      this.gFirstImageLayer = new AILabel.Layer.Image(
        "first-layer-image", // id
        {
          src: initImage,
          width: imgObj.width,
          height: imgObj.height,
          position: {
            x: 0,
            y: 0,
          },
        },//imageInfo
        { name: "layer-image" },//props
        { zIndex: 5 }
      );
      this.gMap.addLayer(this.gFirstImageLayer);
      this.gMap.centerAndZoom({
        center: { x: imgObj.width / 2, y: imgObj.height / 2 },
        zoom: imgObj.zoom,
      });
    },
    
    /**
     * @method 提取需要存入数据库的数据
     * @param allFeatures 所有标注图层
     * @param allText 所有标注文字
     */
    extractData(allFeatures,allText){
      allFeatures.forEach( (feature,index) =>{
        let obj = allText[index]
        let data = {
          idInfo: feature.id,
          idImg: this.imgList[index].id,
          text: obj.textInfo.text,
          x: feature.shape.x,
          y: feature.shape.y,
          height: feature.shape.height,
          width: feature.shape.width
        };
        this.labelInfos.push(data)
      })
      console.log("labelInfos:",this.labelInfos);
    },

    /**
     * @method  获取图层中需要的信息
     */
    getFeatures() {
      const allFeatures = this.gFirstFeatureLayer.getAllFeatures();
      const allText = this.gFirstTextLayer.getAllTexts();
      console.log("allFeatures:",allFeatures);
      console.log("allText:",allText);
      this.extractData(allFeatures,allText)
      // let newallFeatures = [];
      // let newallText = [];
      // let imgUrl = this.imgUrl
      // allFeatures.forEach(({ id, props, shape, type}) => {
      //   newallFeatures.push(
      //     Object.assign({}, { id, props, shape, type})
      //   );
      // });
      // allText.forEach(({ id, textInfo, type}) => {
      //   newallText.push(
      //     Object.assign({}, { id, textInfo, type})
      //   );
      // });
      // this.result[this.imgList[this.imglistInedx].id] = {
      //     newallText,
      //     newallFeatures,
      //     imgUrl
      // };

      // console.log(this.result);
    },

    /**
     * @method exportImgeBlob 将图片导出成Blob
     */
    async exportImgeBlob() {
      const blob = await this.gMap.exportLayersToImage(
        { x: 0, y: 0, width: 1920, height: 1080 },
        { type: "blob", format: "image/png" }
      );
      //this.uploadImg = blob
      const a = document.createElement("a");
      const url = window.URL.createObjectURL(blob);
      const filename = "test";
      // a.href = url;
      // a.download = filename;
      // a.click();
      // window.URL.revokeObjectURL(url);
      this.$message.success("暂未启用");
    },

    /**
     * @method  保存标注信息
     */
    saveLabelInfos(){
      
      const allFeatures = this.gFirstFeatureLayer.getAllFeatures();
      const allText = this.gFirstTextLayer.getAllTexts();
      this.extractData(allFeatures,allText)
      if(this.labelInfos.length == 0){
        this.$message.error("暂无标注信息")
        this.fullscreenLoading = false
        return
      }
      request.post("/labelInfo/saveInfos",this.labelInfos).then(response =>{
        if(response){
          this.$message.success("保存信息成功")
        }
      }).catch(error => {
        this.$message.error("保存信息失败")
        console.log(error);
      })
      //不置空会有重复的信息
      this.labelInfos = []
      this.saveImg()
    },

    //
    async saveImg(){
      const blob = await this.gMap.exportLayersToImage(
        { x: 0, y: 0, width: 1920, height: 1080 },
        { type: "blob", format: "image/png" }
      );
      var formData = new FormData();
      formData.append("multipartFile",blob)
      request.post("/labelPics/upload",formData)
      .then(response1 => {

        let labelPics={
          idImg: this.imgList[this.imglistInedx].id,
          width: this.imgList[this.imglistInedx].width,
          height: this.imgList[this.imglistInedx].height,
          labelNum: this.gFirstFeatureLayer.getAllFeatures().length,
          src: response1.imgUrl
        }
        console.log("labelPics:",labelPics);
        return request.post("/labelPics/save",labelPics)

      })
      .then(response2 =>{
        if(response2){
          this.$message.success("保存图片成功")
          console.log("response2:",response2);
          this.fullscreenLoading = false
        }
      })
      .catch(error =>{
        this.$message.error("保存图片失败")
        console.log("error:",error);
        this.fullscreenLoading = false
      })
    },

    /**
     * @method Revoke 撤销
     */
    Revoke() {
      this.allFeatures = this.gFirstFeatureLayer.getAllFeatures();
      if (this.allFeatures.length) {
          this.gFirstTextLayer.removeTextById(
          this.allFeatures[this.allFeatures.length - 1].props.textId
        );
        this.allFeatures.pop();
        this.gMap.refresh(); // 刷新map
      }
    },

    endBtn(){
      this.dialogVisible = true
    }
  },
}

</script>

<style scoped>
.global{
  width: 100%;
  height: 100%;
}
.AILabel {
  width: 1000px;
  height: 100%;
  /* background-color: rgb(26, 26, 26); */
  overflow-x: hidden;
  margin-right: 15px;
}
.toolbar {
    /* position: absolute; */
    width: 50px;
    /* background-color: rgba(43, 43, 43, 1); */
    border-radius: 10px;
    z-index: 999;
}
.el-main{
  display: flex;
  flex-direction: row;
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
  margin-right: 10px;
  height: 90%;
  border: 2px solid #e6e6e6;
}
.el-button-group{
  margin-top: 15px;
  margin-bottom: 30px;
}

.el-form-item{
  margin-left: 20px;
  width: 300px;
}
</style>