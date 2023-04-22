<template>
  <div style="height: 100%">
    
    <el-container direction="vertical">
        <el-menu :default-active="$route.path" router class="el-menu-demo" mode="horizontal" @select="handleSelect">
            <el-menu-item index="/admin/users">用户管理</el-menu-item>
            <el-menu-item index="/admin/tasks">任务管理</el-menu-item>
            <el-submenu index="3">
                <template slot="title">个人信息</template>
                <el-menu-item @click="change">修改密码</el-menu-item>
                <el-menu-item index="/login">退出登录</el-menu-item>
            </el-submenu>
        </el-menu>

        <el-main height="height: 100%">
            <!-- Main content -->
            <router-view></router-view>
        </el-main>
        <el-dialog
            title="修改密码"
            :visible.sync="dialogFormVisible"
            width="30%"
            >
            <span></span>
            <span slot="footer">
                <el-button>Cancel</el-button>
                <el-button type="primary">OK</el-button>
            </span>
        </el-dialog>
        
    </el-container>
  </div>
</template>

<style scoped>

</style>

<script>
import request from '@/utils/request';
import axios from 'axios';

export default {
  name: "admin",
  data() {
    return {
      tableData: [],              //表格数据
      total: 0,                   //数据总条数
      pageNum: 0,                 //当前页码 0表示第一页
      pageSize: 5,                //每页展示条数
      title: '',                  //用在url的拼接，用于模糊查询;以及搜索绑定
      taskType: '',
      dialogFormVisible: false,   //提交、编辑表单的展示
      form:{},                    //表单内容存储
      multipleSelection: [],      //多选框选中的内容
      delTask: {},                //逻辑删除的任务
      value: this.value
    };
  },
  created(){
    //请求分页查询数据
    //this.load()
  },
  methods: {
    load(){
      // fetch("http://localhost:9090/user/page?pageNum="+this.pageNum+"&pageSize="+this.pageSize+"&username="+this.username).then(res => res.json()).then(res =>{
      //   this.tableData = res.records
      //   this.total = res.total
      // })
      //数据请求
      request.get("/task/page",{
          params:{
            pageNum: this.pageNum,
            pageSize: this.pageSize,
            title: this.title,
            taskType: this.taskType,
          }
        }).then(res => {
          //console.log("records",res.records)
          //只展示已选的任务;
          this.tableData = res.records
          this.total = res.total
        })
    },
    //搜索重置
    reset(){
      this.title=''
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
    //表单的创建、提交
    save(){
      console.log("form",this.form);
      axios.post("/user",this.form,).then(res => {
        if(res){
          this.$message.success("保存成功")
          this.load()
          this.dialogFormVisible = false
        }else{
          this.$message.error("保存失败")
        }
      })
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


    // handleAdd(){
    //   this.dialogFormVisible = true
    //   this.form = {}
    // },
    //删除操作(直接删除)
    // handleDelete(id){
    //   this.$confirm('是否删除该条记录?','提示',{
    //     confirmButtonText: '确定',
    //     cancelButtonText: '取消',
    //     type: 'warning'
    //   }).then(() => {
    //     request.delete("/task/del/"+id).then(res => {
    //       if(res){
    //         this.$message.success("删除成功")
    //         this.load()
    //       }else{
    //         this.$message.error("删除失败")
    //         this.load()
    //       }
    //     })
    //   }).catch(() => {
    //       this.$message.info("已取消删除")
    //   })
    // },
  },
};
</script>
