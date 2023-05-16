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

                <el-table
                    :data="tableData"
                    border="stripe"
                    stripe="true"
                    @selection-change="handleSelectionChange"
                >
                    <el-table-column
                        type="selection"
                        width="55"
                    ></el-table-column>
                    <el-table-column
                        prop="name"
                        label="任务名"
                        width="140"
                    ></el-table-column>
                    <el-table-column
                        prop="taskType"
                        label="任务类型"
                        width="120"
                    ></el-table-column>
                    <el-table-column
                        prop="description"
                        label="任务描述"
                    ></el-table-column>
                    <el-table-column prop="status" label="任务状态">
                        <template slot-scope="scope">
                            <el-tag
                                type="success"
                                v-if="scope.row.status == 1"
                                size="normal"
                                >已完成</el-tag
                            >
                            <el-tag
                                type="danger"
                                v-if="scope.row.status == 0"
                                size="normal"
                                >未完成</el-tag
                            >
                        </template>
                    </el-table-column>
                    <el-table-column label="操作">
                        <template slot-scope="scope">
                            <el-button
                                type="success"
                                :disabled="scope.row.status == 1"
                                @click="handleWork(scope.row)"
                                >进入工作<i class="el-icon-edit"></i
                            ></el-button>
                            <el-button
                                type="danger"
                                @click="handleDelete(scope.row)"
                                >删除<i class="el-icon-remove-outline"></i
                            ></el-button>
                        </template>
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

<style scoped>
.el-header {
    background-color: #b3c0d1;
    color: #333;
    line-height: 60px;
}
</style>

<script>
import request from "@/utils/request";
import axios from "axios";

export default {
    name: "chosedView",
    props: {
        userId: {
            type: String,
            required: true,
        },
    },
    data() {
        return {
            userId: null,
            tableData: [], //表格数据
            total: 0, //数据总条数
            pageNum: 0, //当前页码 0表示第一页
            pageSize: 5, //每页展示条数
            name: "", //用在url的拼接，用于模糊查询;以及搜索绑定
            taskType: "",
            dialogFormVisible: false, //提交、编辑表单的展示
            form: {}, //表单内容存储
            multipleSelection: [], //多选框选中的内容
            delTask: {}, //逻辑删除的任务
        };
    },
    created() {
        //请求分页查询数据
        this.userId = sessionStorage.getItem("userId");
        this.load();
    },
    methods: {
        load() {
            //数据请求
            request
                .get("/selection/show", {
                    params: {
                        pageNum: this.pageNum,
                        pageSize: this.pageSize,
                        name: this.name,
                        taskType: this.taskType,
                        userId: this.userId,
                    },
                })
                .then((res) => {
                    //console.log("records",res.records)
                    //只展示已选的任务;
                    this.tableData = res.records;
                    this.total = res.total;
                });
        },
        //搜索重置
        reset() {
            this.name = "";
            this.taskType = "";
            this.load();
        },
        //底部页码跳转
        handleSizeChange(pageSize) {
            console.log(pageSize);
            this.pageSize = pageSize;
            this.load();
        },
        handleCurrentChange(pageNum) {
            console.log(pageNum);
            this.pageNum = pageNum;
            this.load();
        },
        //进入工作操作
        handleWork(row) {
            this.form = row;
            request
                .get("/selection/work", {
                    params: {
                        taskId: row.taskId,
                    },
                })
                .then((res) => {
                    this.$router.push({
                        path: "/ele-label",
                        query: {
                            infos: res,
                        },
                    });
                })
                .catch((err) => {
                    console.log("workInfoError", err);
                    this.$message.error("网络错误");
                });
        },
        
        //删除某一已选任务
        handleDelete(task){
            this.$confirm("是否删除该条记录?", "提示", {
                confirmButtonText: "确定",
                cancelButtonText: "取消",
                type: "warning",
            }).then(() => {
                request.get("/tasks/userDel",{
                    params:{
                        taskId: task.taskId,
                        userId: this.userId
                    }
                }).then(res => {
                    if (res) {
                        this.$message.success("删除成功");
                        this.load();
                    } else {
                        this.$message.error("删除失败");
                        this.load();
                    }
                })
            }).catch(() => {
                this.$message.info("已取消删除");
            })
        },
    },
};
</script>