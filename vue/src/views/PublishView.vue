<template>
  <div style="height: 100%">
    <el-container>
      <el-main>
        <div style="margin: 10px">
          <el-input style="width: 200px; margin-right: 5px" placeholder="请输入任务名" suffix-icon="el-icon-search" v-model="title"></el-input>
          <el-input style="width: 200px; margin-right: 5px" placeholder="请输入任务类型" suffix-icon="el-icon-message" v-model="taskType" ></el-input>
          <el-button type="primary" @click="load">搜索</el-button>
          <el-button type="warning" @click="reset">重置</el-button>
        </div>

        <div style="margin: 10px">
          <el-button type="primary" @click="handleAdd">新增 <i class="el-icon-circle-plus-outline"></i></el-button>
          <el-button type="danger" @click="delBatch">批量删除 <i class="el-icon-remove-outline"></i></el-button>
        </div>

        <el-dialog title="新添任务信息" :visible.sync="dialogFormVisible" width="40%" >
          <el-form :v-model="form" label-width="80px" size="small" label-position="left">
            <el-form-item label="任务名称">
              <el-input v-model="form.name" placeholder="请输入内容" maxlength="20" show-word-limit></el-input>
            </el-form-item>
            <el-form-item label="任务类型">
                <el-select v-model="selectvalue" placeholder="请选择">
                    <el-option
                    v-for="item in options"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value">
                    </el-option>
                </el-select>
            </el-form-item>
            <el-form-item label="任务描述">
              <el-input v-model="form.discription" placeholder="请输入内容" maxlength="50" show-word-limit></el-input>
            </el-form-item>
            <el-form-item label="图片上传">
              <el-upload
                class="upload-demo"
                ref="upload"
                action=""
                :on-preview="handlePreview"
                :on-remove="handleRemove"
                :file-list="fileList"
                :http-request="myUpload"
                :auto-upload="false"
                list-type="picture">
                <el-button slot="trigger" size="small" type="primary">选取文件</el-button>
                <el-button style="margin-left: 10px;" size="small" type="success" @click="submitUpload">上传到服务器</el-button>
                <div slot="tip" class="el-upload__tip">只能上传jpg/png文件，且文件名不能包含中文</div>
                </el-upload>
            </el-form-item>
          </el-form>
          <div slot="footer" class="dialog-footer">
            <el-button @click="dialogFormVisible = false">取 消</el-button>
            <el-button type="primary" @click="save">确 定</el-button>
          </div>
        </el-dialog>

        <el-table :data="tableData" border="stripe" stripe="true" @selection-change="handleSelectionChange" >
          <el-table-column type="selection" width="55"></el-table-column>
          <el-table-column prop="title" label="任务名" width="140" ></el-table-column>
          <el-table-column prop="taskType" label="任务类型" width="120" ></el-table-column>
          <el-table-column prop="prescription" label="任务描述" ></el-table-column>
          <el-table-column label="操作">
            <template slot-scope="scope">
              <el-button type="success" @click="handleEdit(scope.row)">查看情况<i class="el-icon-edit"></i></el-button>
              <el-button type="danger" @click="handleDelete(scope.row)">删除<i class="el-icon-remove-outline"></i></el-button>
            </template>
          </el-table-column>
          <el-table-column label="评分">
            <el-rate
              v-model="ratevalue"
              show-score
              text-color="#ff9900"
              score-template="{value}"
            >
            </el-rate>
          </el-table-column>
        </el-table>

        <div style="padding: 10px">
          <el-pagination
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
            :current-page="pageNum"
            :page-sizes="[2, 5, 10, 20]"
            :page-size="pageSize"
            layout="total, sizes, prev, pager, next, jumper"
            :total="total"
          >
          </el-pagination>
        </div>
      </el-main>
    </el-container>
  </div>
</template>


<script>
import request from "@/utils/request";

export default {
  name: "backendView",
  data() {
    return {
      tableData: [
        //表格数据
        {
          title: "测试",
          taskType: "测试",
          prescription: "prescription",
        },
      ],
      ratevalue: 1.9,
      dialogFormVisible: false,         //新添表格
      form:{},                    //表单内容存储
      options: [{
        value: '选项1',
        label: '类型选择'
      }, {
        value: '选项2',
        label: '类型判断'
      }, {
        value: '选项3',
        label: '图片标框'
      }],
      selectvalue: ''
    };
  },
  methods: {
    handleAdd(){
        this.dialogFormVisible = true
        this.form = {}
    },
    submitUpload() {
        this.$refs.upload.submit();
    },
    handlePreview(){
    },
    myUpload(){

    },
  },
};
</script>