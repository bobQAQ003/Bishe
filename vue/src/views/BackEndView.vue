<template>
  <div style="height: 100%">
      <el-container>
        <el-main>
          <div style="margin: 10px">
            <el-input
              style="width: 200px; margin-right: 5px"
              placeholder="请输入任务名"
              suffix-icon="el-icon-search"
              v-model="title"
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
            <!-- <el-button type="primary" @click="handleAdd"
              >新增 <i class="el-icon-circle-plus-outline"></i
            ></el-button> -->
            <el-button type="danger" @click="delBatch"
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
            <el-table-column prop="idTask" label="任务ID" width="80"></el-table-column>
            <el-table-column prop="title" label="任务名" width="140"></el-table-column>
            <el-table-column prop="taskType" label="任务类型" width="120"></el-table-column>
            <el-table-column prop="prescription" label="任务描述"></el-table-column>
            <el-table-column label="操作">
              <template slot-scope="scope">
                <el-button type="success" @click="handleEdit(scope.row)">编辑<i class="el-icon-edit"></i></el-button>
                <el-button type="danger" @click="handleDelete(scope.row)">删除<i class="el-icon-remove-outline"></i></el-button>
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

          <!-- <el-dialog title="用户信息" :visible.sync="dialogFormVisible" width="40%">
            <el-form label-width="80px" size="small" label-position="left">
              <el-form-item label="用户名">
                <el-input v-model="form.username" autocomplete="off"></el-input>
              </el-form-item>
              <el-form-item label="昵称">
                <el-input v-model="form.nickname" autocomplete="off"></el-input>
              </el-form-item>
              <el-form-item label="邮箱">
                <el-input v-model="form.email" autocomplete="off"></el-input>
              </el-form-item>
              <el-form-item label="电话">
                <el-input v-model="form.phone" autocomplete="off"></el-input>
              </el-form-item>
              <el-form-item label="地址">
                <el-input v-model="form.address" autocomplete="off"></el-input>
              </el-form-item>
            </el-form>
            <div slot="footer" class="dialog-footer">
              <el-button @click="dialogFormVisible = false">取 消</el-button>
              <el-button type="primary" @click="save">确 定</el-button>
            </div>
          </el-dialog> -->
        </el-main>
      </el-container>
  </div>
</template>

<style scoped>
.el-header {
  background-color: #b3c0d1;
  color: #333;
  line-height: 60px;
}

.el-aside {
  color: #333;
  height: 100%;
}
</style>

<script>
import request from '@/utils/request';

export default {
  name: "backendView",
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
    this.load()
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
          //只展示已选的任务
          let tempData = [],num=0
          for(let item of res.records){
            console.log("item:",item);
            if(item.chosed == 1){
              tempData.push(item)
              num++
            }
          }
          //console.log("tableData:",this.tableData);
          this.tableData = tempData
          this.total = num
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
      request.post("/user",this.form).then(res => {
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
