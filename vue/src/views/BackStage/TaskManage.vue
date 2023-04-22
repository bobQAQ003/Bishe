<template>
    <div style="height:100%">
        <el-container :direction="vertical">
            <el-main>
            <div style="margin: 10px">
                <el-input
                style="width: 200px; margin-right: 5px"
                placeholder="请输入任务名"
                suffix-icon="el-icon-search"
                v-model="name"
                ></el-input>
                <el-input

                style="width: 200px; margin-right: 5px"
                placeholder="请输入任务类型"
                suffix-icon="el-icon-message"
                v-model="taskType"
                ></el-input>
                <el-button type="primary" @click="load">搜索</el-button>
                <el-button type="warning" @click="reset">重置</el-button>
            </div>

            <div style="margin: 10px">
                <el-button type="danger"
                >批量删除 <i class="el-icon-remove-outline"></i
                ></el-button>
                <el-button type="primary"
                >导入 <i class="el-icon-upload2"></i
                ></el-button>
                <el-button type="primary"
                >导出 <i class="el-icon-download"></i
                ></el-button>
            </div>


            <el-table :data="tableData" border="stripe" stripe="true" @selection-change="handleSelectionChange">
                <el-table-column type="selection" width="55"></el-table-column>
                <el-table-column prop="name" label="任务名" width="140"></el-table-column>
                <el-table-column prop="taskType" label="任务类型" width="120"></el-table-column>
                <el-table-column prop="description" label="任务描述"></el-table-column>
                <el-table-column label="操作">
                <template slot-scope="scope">
                    <el-button type="success" @click="handleEdit(scope.row)">编辑<i class="el-icon-edit"></i></el-button>
                    <el-button type="danger" @click="handleDelete(scope.row.taskId)">删除<i class="el-icon-remove-outline"></i></el-button>
                </template>
                </el-table-column>
                <el-table-column label="评分">
                <el-rate
                    v-model="value"
                    show-score
                    text-color="#ff9900"
                    score-template="{value}">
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
import request from '@/utils/request';
import axios from 'axios';

export default {
  name: "userManage",
  data() {
    return {
      tableData: [],              //表格数据
      total: 0,                   //数据总条数
      pageNum: 0,                 //当前页码 0表示第一页
      pageSize: 5,                //每页展示条数
      name: '',                  //用在url的拼接，用于模糊查询;以及搜索绑定
      taskType: '',
      dialogFormVisible: false,   //提交、编辑表单的展示
      form:{},                    //表单内容存储
      multipleSelection: [],      //多选框选中的内容
      value: this.value
    };
  },
  created(){
    //请求分页查询数据
    this.load()
  },
  methods: {
    load(){
      //数据请求
      request.get("/tasks/taskForAdmin",{
          params:{
            pageNum: this.pageNum,
            pageSize: this.pageSize,
            name: this.name,
            taskType: this.taskType,
          }
        }).then(res => {
          //console.log("records",res.records)
          this.tableData = res.records
          this.total = res.total
        })
    },
    //搜索重置
    reset(){
      this.name=''
      this.taskType=''
      this.load()
    },
    //底部页码跳转
    handleSizeChange(pageSize){
      console.log(pageSize)
      this.pageSize = pageSize
      this.load()
    },
    handleCurrentChange(pageNum){
      console.log(pageNum)
      this.pageNum = pageNum
      this.load()
    },

    //编辑操作
    handleEdit(row){
      this.form = row
      this.dialogFormVisible =true
    },
    //删除（逻辑删除）
    handleDelete(row){
      this.$confirm('是否删除该条记录?','提示',{
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        row.chosed=0
        this.delTask = row
        request.post("/task/chosed",this.delTask).then(res => {
          if(res){
            this.$message.success("删除成功")
            this.load()
          }else{
            this.$message.error("删除失败")
            this.load()
          }
        })
      }).catch(() => {
          this.$message.info("已取消删除")
      })
    },
    //批量删除
    handleSelectionChange(val){
      console.log(val)
      this.multipleSelection = val
    },
    delBatch(){
      let ids = this.multipleSelection.map(v => v.id)
      this.$confirm('是否删除所选记录?','提示',{
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        request.post("/user/del/batch",ids).then(res => {
          if(res){
            this.$message.success("删除成功")
            this.load()
          }else{
            this.$message.error("删除失败")
            this.load()
          }
        })
      }).catch(() => {
          this.$message.info("已取消删除")
      })
    },

    //删除操作(直接删除)
    handleDelete(id){
      this.$confirm('是否删除该条记录?','提示',{
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        request.delete("/tasks/del/"+id).then(res => {
          if(res){
            this.$message.success("删除成功")
            this.load()
          }else{
            this.$message.error("删除失败")
            this.load()
          }
        }).catch(error => {
          this.$message.error("未知错误")
        })
      }).catch(() => {
          this.$message.info("已取消删除")
      })
    },
  },
};
</script>