<template>
  <el-container class="global" direction="vertical">
    <el-page-header @back="goBack" content="家电标注"></el-page-header>
    <el-main>
      <!-- <el-row :gutter="20" type="flex" justify="center">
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
            <li>
              <el-tooltip content="设置" effect="light" placement="right">
                <el-button class="el-icon-setting"></el-button>
              </el-tooltip>
            </li>
          </ul>
        </el-col>

        <el-col :span="16">
          <div class="AILabel">
            <div id="map"></div>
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
      </el-row> -->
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
              <el-button size="small" type="primary" icon="el-icon-arrow-left">上一条</el-button>
              <el-button size="small" type="primary" >下一条<i class="el-icon-arrow-right el-icon--right"></i></el-button>
            </el-button-group>
          </div>
          <div>
            <el-form :model="formLabelAlign" :rules="rules" label-width="110px" label-position="left">
                <el-form-item label="标注文字：">
                  <el-input v-model="formLabelAlign.input" placeholder="Please input" clearable  />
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
      gFirstImageLayer: null,   //图片图层对象
      gFirstFeatureLayer: null, //矢量图层对象
      gFirstTextLayer: null,    //text文本对象
      drawingStyle: {},         //样式
      allFeatures: [],          //保存数据
      oldfeature: null,         // 记录点击时的位置，用来判断是移动出界的话回显刚刚的操作
      imglistInedx: 0,
      drawerFlag: false,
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
        input: "author",              //标签名
        bordercolor: "#00f",          //标注框颜色
        fontColor: "#0f0",            //字体颜色
        fontbgColor: "#F4A460",       //字体背景色
        fontborderColor: "#D2691E",   //字体边框色
      },
    }
  },
  methods:{
    //返回
    goBack() {
      this.$confirm("是否返回", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "info",
      }).then(() => {
        window.history.back();
      });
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
      this.EchoData();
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
        const relatedTextId = `label-text-id-${+new Date()}`;
        const relatedDeleteMarkerId = `label-marker-id-${+new Date()}`;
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
              `${+new Date()}`, // id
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
            this.$message.error("暂不支持!");
            return;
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
              width: 30,
              height: 30,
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
          this.$message.error('暂未设置')
          // //多边形
          // const markerId = feature.props.deleteMarkerId;
          // const gFirstMarker = new AILabel.Marker(
          //   markerId, // id
          //   {
          //     src: require("@/assets/images/delicon.png"),
          //     position: this.getCenter(feature.shape.points), // 矩形右上角
          //     offset: {
          //       x: 0,
          //       y: -20,
          //     },
          //     width: 30,
          //     height: 30,
          //   }, // markerInfo
          //   { name: "delIcon" } // props
          // );
          // gFirstMarker.events.on("click", (marker) => {
          //   // 首先删除当前marker
          //   gMap.markerLayer.removeMarkerById(marker.id);
          //   // 删除对应text
          //   this.gFirstTextLayer.removeTextById(textId);
          //   // 删除对应feature
          //   this.gFirstFeatureLayer.removeFeatureById(feature.id);
          // });
          // gMap.markerLayer.addMarker(gFirstMarker);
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
          this.$message.error('暂未设置')
        //   let { width, height } = this.gFirstImageLayer.imageInfo;
        //   if (!this.isPOLYGON(shape.points, width, height)) {
        //     feature.updateShape(this.oldfeature.shape);
        //     this.$message.error("超出边界!");
        //     return;
        //   }
        //   feature.updateShape(shape);
        //   const markerId = feature.props.deleteMarkerId;
        //   const textId = feature.props.textId;
        //   const targetMarker = this.gMap.markerLayer.getMarkerById(markerId);
        //   targetMarker.updatePosition(this.getCenter(shape.points));
        //   // 更新text位置
        //   const targetText = this.gFirstTextLayer.getTextById(textId);
        //   targetText.updatePosition(this.getCenter(shape.points));
        }
      });
    },

        /**
     * @param mode 地图事件参数
     * @method setMode 设置地图当前状态
     */
    setMode(mode) {
      switch (mode) {
        case "PAN":
          this.gMap.setMode(mode);
          break;
        case "RECT":
          this.gMap.setMode(mode);
          this.drawingStyle = {
            strokeStyle: this.formLabelAlign.bordercolor,
            lineWidth: this.formLabelAlign.borderwidth,
          };
          this.gMap.setDrawingStyle(this.drawingStyle);
          break;
        case "POLYGON":
          this.gMap.setMode(mode);
          this.drawingStyle = {
            strokeStyle: this.formLabelAlign.bordercolor,
            lineWidth: this.formLabelAlign.borderwidth,
          };
          this.gMap.setDrawingStyle(this.drawingStyle);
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
     * @method EchoData 回显数据
     */
    EchoData() {
      if (localStorage.getItem("gMapData")) {
        let { newallFeatures, newalllText } = JSON.parse(
          localStorage.getItem("gMapData")
        )[this.imgList[this.imglistInedx].id]
          ? JSON.parse(localStorage.getItem("gMapData"))[
              this.imgList[this.imglistInedx].id
            ]
          : { newallFeatures: [], newalllText: [] };
        newalllText.forEach(({ id, props, textInfo, style }) => {
          const gFirstText = new AILabel.Text(
            id, // id
            {
              ...textInfo,
            }, // shape, 左上角
            {
              ...props,
            }, // props
            {
              ...style,
            }
          );
          this.gFirstTextLayer.addText(gFirstText);
        });
        newallFeatures.forEach(({ id, props, shape, style, type }) => {
          if (type === "RECT") {
            const rectFeature = new AILabel.Feature.Rect(
              id, // id
              shape, // shape
              props,
              style
            );
            this.gFirstFeatureLayer.addFeature(rectFeature);
          } else if (type === "POLYGON") {
            const polygonFeature = new AILabel.Feature.Polygon(
              id, // id
              shape, // shape
              props, // props
              style // style
            );
            this.gFirstFeatureLayer.addFeature(polygonFeature);
          }
        });
      }
    },
  },
  mounted(){
    this.initMap()
  }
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
  height: 70%;
  border: 2px solid #e6e6e6;
}
.el-button-group{
  margin-top: 15px;
  margin-bottom: 30px;
}
.el-form-item{
  margin-left: 20px;
}
</style>