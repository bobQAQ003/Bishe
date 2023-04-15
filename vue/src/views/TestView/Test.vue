<template>
  <div>
    <el-upload
        ref="upload"
        list-type="picture"
        action='#'
        accept=".jpg, .png"
        :limit="1"
        :file-list="fileList"
        :auto-upload="false"
        :on-change="HandleOnChange"
        :on-remove="HandleOnRemove"
        :on-exceed="handleOnExceed"
        :http-request="this.httpRequest"
    >
      <template #trigger>
        <el-button size="small" type="primary">选择图片</el-button>
      </template>
      <el-button
          style="margin-left: 10px"
          size="small"
          type="success"
          @click="submitUpload"
      >上传至服务器
      </el-button>
      <template #tip>
        <div class="el-upload__tip">
          只能上传一张jpg/png文件
        </div>
      </template>
    </el-upload>
  </div>
</template>

<script>
import axios from "axios";
import {ElNotification} from "element-ui";

export default {
  data() {
    return {
      file: "",
      proofImage: '', //待上传文件base64编码
      fileList: [] //待上传文件列表
    };
  },
  methods: {
    //文件列表移除文件时
    HandleOnRemove() {
      this.proofImage = '' //清空待上传文件base64编码
    },
    //文件超出个数限制时
    handleOnExceed() {
      ElNotification({
        title: 'Success',
        message: "只能上传一张jpg/png文件",
        type: 'error',
        duration: 3 * 1000,
      })
    },
    //获得待传文件base64编码
    HandleOnChange(file) {
      this.getBase64(file.raw).then(res => {
        this.proofImage = res
        console.log(res);
      })
    },
    getBase64(file) {
      return new Promise(function (resolve, reject) {
        const reader = new FileReader()
        let imgResult = ''
        reader.readAsDataURL(file)
        reader.onload = function () {
          imgResult = reader.result
        }
        reader.onerror = function (error) {
          reject(error)
        }
        reader.onloadend = function () {
          resolve(imgResult)
        }
      })
    },
    //将根据base64转码后的str进行访问
    MyRequest() {
      let str = this.proofImage.split("base64,")[1];
      console.log(str);
      axios.post("http://localhost:9090/pet/pushToGitee",
          {
            content: str
          }).then(res => {
        if (res) {
          ElNotification({
            title: 'Success',
            message: "图片上传成功",
            type: 'success',
            duration: 3 * 1000,
          })
          this.proofImage = '' //清空待上传文件base64编码
          this.fileList = [] //清空上传列表
        }
      })
    },
    //自定义上传文件请求，覆盖element默认的 xhr 行为(之前用来测试的接口，本次不需要)
    httpRequest() {
      console.log("asdasd" + this.proofImage.split("base64,")[1]);
      let formData = new FormData() //模拟表单对象
      // todo access_token可写入vuex状态池 url需要修改
      formData.append("access_token", '8f2c8bc0725c7a0cd9d4658b789ada74')
      formData.append("content", this.proofImage.split("base64,")[1])
      formData.append("message", "ok")
      axios({
        method: "post",
        url: "https://gitee.com/api/v5/repos/bobQAQ/bishe/contents/labelPics",
        data: formData,
      }).then(res => {
        if (res) {
          ElNotification({
            title: 'Success',
            message: "图片上传成功",
            type: 'success',
            duration: 3 * 1000,
          })
          this.proofImage = '' //清空待上传文件base64编码
          this.fileList = [] //清空上传列表
        }
      })
    },
    //点击上传至服务器按钮
    submitUpload() {
      this.$refs.upload.submit()
    },
  }
}

</script>

