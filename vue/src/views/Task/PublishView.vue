<template>
    <div style="height: 100%">
        <el-container>
            <el-main>
                <div style="margin: 10px">
                    <el-input
                        style="width: 200px; margin-right: 5px"
                        placeholder="请输入任务名" suffix-icon="el-icon-search"
                        v-model="title"
                    ></el-input>
                    <el-input
                        style="width: 200px; margin-right: 5px"
                        placeholder="请输入任务类型" suffix-icon="el-icon-message"
                        v-model="taskType"
                    ></el-input>
                    <el-button type="primary" @click="load">搜索</el-button>
                    <el-button type="warning" @click="reset">重置</el-button>
                </div>

                <div style="margin: 10px">
                    <el-button type="primary" @click="taskAdd">新增 <i class="el-icon-circle-plus-outline"></i></el-button>
                    <!-- <el-button type="danger" @click="delBatch">批量删除 <i class="el-icon-remove-outline"></i></el-button> -->
                </div>

                <el-dialog title="新添任务信息"
                    :visible.sync="dialogFormVisible"
                    destroy-on-close="true" width="40%"
                    :before-close="handleClose"
                >
                    <el-form :model="taskForm" :rules="taskRules"
                        label-width="80px"
                        ref="taskForm"
                        size="small" label-position="left"
                    >
                        <el-form-item label="任务名称" prop="name">
                            <el-input v-model="taskForm.name"  placeholder="请输入内容"  maxlength="20" show-word-limit ></el-input>
                        </el-form-item>
                        <el-form-item label="任务类型" prop="taskType">
                            <el-select v-model="taskForm.taskType" placeholder="请选择" >
                                <el-option v-for="item in typeOptions" :key="item.value" :label="item.label" :value="item.value" >
                                </el-option>
                            </el-select>
                        </el-form-item>
                        <el-form-item label="任务描述" prop="description">
                            <el-input v-model="taskForm.description" placeholder="请输入内容" maxlength="50" show-word-limit ></el-input>
                        </el-form-item>
                        <el-form-item label="任务积分" prop="credits">
                            <el-select v-model="taskForm.credits" placeholder="请选择">
                                <el-option
                                    v-for="item in creditsOptions"
                                    :key="item.value"
                                    :label="item.label"
                                    :value="item.value"
                                ></el-option>
                            </el-select>
                        </el-form-item>
                        <el-form-item label="任务要求" prop="demand">
                            <el-input v-model="taskForm.demand" placeholder="请输入准确度要求，如0.8,数值在0~1之间"></el-input>
                        </el-form-item>
                        <el-form-item label="预期结果" prop="expect">
                            <el-input v-model="taskForm.expect" placeholder="请输入预期结果，如cat、dog"></el-input>
                        </el-form-item>
                        <el-form-item label="图片上传">
                            <el-upload
                                class="upload-demo"
                                ref="upload"
                                action=""
                                :on-change="handleChange"
                                :on-remove="handleRemove"
                                :http-request="httpRequest"
                                :file-list="fileList"
                                :auto-upload="false"
                                list-type="picture"
                            >
                                <el-button
                                    slot="trigger"
                                    size="small"
                                    type="primary"
                                    >选取文件</el-button
                                >
                                <el-button
                                    style="margin-left: 10px"
                                    size="small"
                                    type="success"
                                    @click="submitUpload"
                                    v-loading.fullscreen.lock="fullscreenLoading"
                                >上传到服务器</el-button>
                                <div slot="tip" class="el-upload__tip">只能上传jpg/png文件，且文件名不能包含中文</div>
                            </el-upload>
                        </el-form-item>
                    </el-form>
                    <div slot="footer" class="dialog-footer">
                        <el-button @click="cancel">取 消</el-button>
                        <el-button type="primary" @click="handleValidate" >确 定</el-button>
                    </div>
                </el-dialog>

                <el-table
                    :data="tableData"
                    border="stripe"
                    stripe="true"
                    @selection-change="handleSelectionChange"
                >
                    <el-table-column type="selection" width="55" ></el-table-column>
                    <!-- s<el-table-column prop="taskId" label="任务ID" width="150" ></el-table-column> -->
                    <el-table-column  prop="name" label="任务名" width="140" ></el-table-column>
                    <el-table-column  prop="taskType" label="任务类型"  width="120" ></el-table-column>
                    <el-table-column  prop="description" label="任务描述" ></el-table-column>
                    <el-table-column label="操作">
                        <template slot-scope="scope">
                            <el-button type="success" @click="handleShow(scope.row)">查看情况<i class="el-icon-edit"></i></el-button>
                            <el-button @click="handleExport(scope.row)">导出数据<i class="el-icon-download"></i></el-button>
                            <el-button type="danger"  @click="handleDelete(scope.row)">删除<i class="el-icon-remove-outline"></i></el-button>
                        </template>
                    </el-table-column>
                </el-table>

                <el-dialog title="标注情况" :visible.sync="predictTableVisible">
                    <el-table :data="predictData" border="stripe" stripe="true">
                        <el-table-column property="imageId" label="图片编号" width="150"></el-table-column>
                        <el-table-column property="predict" label="预期结果" width="150"></el-table-column>
                        <el-table-column property="url" label="图片" width="150">
                            <template slot-scope="scope">
                                <el-image
                                    :src="scope.row.url"
                                    fit="scale-down"
                                    :lazy="true"
                                    style="width: 60px; height: 60px"
                                ></el-image>
                            </template>
                        </el-table-column>
                        <el-table-column property="setPredict" label="已设置的结果" width="150"></el-table-column>
                        <el-table-column label="操作">
                            <template slot-scope="opration">
                                <el-button type="text"  @click="setPredict(opration.row)">设置</el-button>
                            </template>
                        </el-table-column>
                    </el-table>
                </el-dialog>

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
import axios from "axios";
import * as XLSX from "xlsx";
import { saveAs } from "file-saver";

export default {
    name: "publishView",
    data() {
        var checkDemand = (rule, value, callback) => {
            const reg = /[\u4e00-\u9fa5]/;
            if (!value || reg.test(value) || isNaN(parseFloat(value))) {
                return callback(new Error("请按照正确的准确度格式"));
            }else {
                if(parseFloat(value) < 0 || parseFloat(value) > 1){
                    return callback(new Error("数值在0~1之间"));
                }else{
                    return callback();
                }
            }
        };
        return {
            userId: null,
            tableData: [
                //表格数据
            ],
            total: 0, //数据总条数
            pageNum: 0, //当前页码 0表示第一页
            pageSize: 5, //每页展示条数
            dialogFormVisible: false, //新添表格是否展示,
            fullscreenLoading: false, //屏幕锁定
            taskForm: {}, //新建任务的表单
            taskRules: {
                name: [
                    {
                        required: true,
                        message: "请输入任务名称",
                        trigger: "blur",
                    },
                ],
                taskType: [
                    {
                        required: true,
                        message: "请选择类型",
                        trigger: "change",
                    },
                ],
                description: [
                    {required: true, message: "请输入任务描述",trigger: "change",},
                ],
                credits: [
                    { required: true, trigger: "blur",trigger: "change" }
                ],
                demand: [{required: true, validator: checkDemand, trigger: "change"}
                    // {required: true, message: "请输入正确的准确度",trigger: "blur",},
                    // {type: 'number', message: '准确度为数字值', trigger: "change"},
                ],
                expect: [{required: true, message: "请输入正确的预期值",trigger: "blur",}],
            },
            typeOptions: [
                //类型选项
                {
                    value: "类型选择", //选中绑定的
                    label: "类型选择", //显示的值
                },
                {
                    value: "类型判断",
                    label: "类型判断",
                },
                {
                    value: "图片标框",
                    label: "图片标框",
                },
            ],
            creditsOptions: [
                //积分选项
                {
                    value: 10, //选中绑定的
                    label: "10分", //显示的值
                },
                {
                    value: 15,
                    label: "15分",
                },
                {
                    value: 20,
                    label: "20分",
                },
            ],
            fileList: [], //上传的任务图片列表
            imgFormData: null, //存储的图片
            imgInfos: [],
            imgUploadSuccess: false, //上传图片是否成功
            predictData: [], //预期结果展示
            predictTableVisible: false,
            setTableVisible: false,//设置结果
            settingData: [
                {
                    imgName: "ceshi",
                    url: "https://img1.baidu.com/it/u=1960110688,1786190632&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=281"
                },
                {
                    imgName: "ceshi",
                    url: "https://img1.baidu.com/it/u=1960110688,1786190632&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=281"
                },
            ],
            dataArr: [], //下载数据

        };
    },
    created() {
        this.userId = sessionStorage.getItem("userId");
        this.load();
    },
    methods: {
        load() {
            request
                .get("/tasks/taskForUser", {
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
                    this.tableData = res.records;
                    this.total = res.total;
                });
        },
        taskAdd() {
            this.dialogFormVisible = true;
            this.taskForm = {};
        },
        handlePreview() {},
        //每次添加照片时都会触发
        handleChange(file, fileList) {
            this.fileList = fileList;
            console.log("filelist:", this.fileList);
        },
        //上传成功后
        handleSuccess() {
            //自定义上传后后on-success方法不起作用，需要自己调用
            this.imgFormData = null;
            this.fileList = [];
            this.fullscreenLoading = false;
            this.imgUploadSuccess = true;
        },
        handleFail() {
            //上传失败后调用
            this.imgFormData = null;
            this.fileList = [];
            this.fullscreenLoading = false;
        },
        //删除添加的图片
        handleRemove() {
            this.fileList.pop();
        },
        //覆盖默认的action请求，先提取文件内容
        httpRequest(file) {
            //这里的file是每次添加的文件
            console.log("file:", file);
        },
        //上传前先提取文件内容
        beforeUpload() {
            this.imgFormData = new FormData();
            this.fileList.forEach((item) => {
                this.imgFormData.append("imgFile", item.raw);
                let temp = {
                    imageId: item.uid,
                    imageName: item.name,
                    url: "ss",
                };
                this.imgInfos.push(temp);
            });
        },
        //上传图片
        submitUpload() {
            this.fullscreenLoading = true;
            this.beforeUpload();
            //第一次post获取imgurl
            request
                .post("/taskImg/imgUpload", this.imgFormData, {
                    headers: { "Content-Type": "multipart/form-data" },
                })
                .then((response1) => {
                    response1.forEach((urls, index) => {
                        this.imgInfos[index].url = urls.imgUrl;
                    });
                    //第二次post存储图片
                    console.log("imgInfos:", this.imgInfos);
                    return request.post("/taskImg/imgSave", this.imgInfos, {
                        headers: { "Content-Type": "application/json" },
                    });
                })
                .then((response2) => {
                    this.$message.success("上传成功");
                    this.handleSuccess();
                })
                .catch((err) => {
                    console.log(err);
                    this.$message.error("上传失败");
                    this.handleFail();
                });
        },

        //保存前的校验
        handleValidate(){
            this.$refs.taskForm.validate((valid) => {
                if(valid){
                    this.save()
                }else{
                    return
                }
            })
        },

        //在保存发布任务前,提取出图片id
        beforeSave(taskId) {
            //this.beforeUpload()
            let taskImg = [];
            this.imgInfos.forEach((item) => {
                console.log(item);
                let tmp = {
                    taskId: taskId,
                    imageId: item.imageId,
                };
                taskImg.push(tmp);
            });
            return taskImg;
        },

        //保存发布的任务
        save() {
            //console.log("save前的fileList",this.fileList);
            if (!this.imgUploadSuccess) {
                this.$message.error("暂未上传图片或上传图片失败");
                return;
            }
            this.taskForm.taskId = crypto.randomUUID();
            this.taskForm.userId = this.userId;
            let taskImages = this.beforeSave(this.taskForm.taskId);
            switch (this.taskForm.taskType) {
                case "类型选择":
                    this.taskForm.taskRouter = "选项1";
                    break;
                case "类型判断":
                    this.taskForm.taskRouter = "选项2";
                    break;
                case "图片标框":
                    this.taskForm.taskRouter = "选项3";
                    break;
            }
            //console.log("form",this.taskForm);
            //console.log("taskImages",taskImages);
            //保存发布的任务数据
            let datas = {
                tasks: this.taskForm,
                taskImages: taskImages,
            };
            console.log("datas:", datas);
            request
                .post("/tasks/savePublic", JSON.stringify(datas), {
                    headers: {
                        "Content-Type": "application/json",
                    },
                })
                .then((response) => {
                    console.log("response", response);
                    this.$message.success("保存成功");
                    this.dialogFormVisible = false;
                    this.imgUploadSuccess = false; //上传图片是否成功
                    this.fileList = [];
                    this.taskForm = {};
                    this.load();
                })
                .catch((error) => {
                    console.log("error", error);
                    this.$message.error("保存失败");
                    this.dialogFormVisible = false;
                    this.imgUploadSuccess = false; //上传图片是否成功
                    this.fileList = [];
                    this.taskForm = {};
                    this.load();
                });
        },

        //取消添加
        cancel() {
            this.dialogFormVisible = false;
            this.taskForm = {};
            this.fileList = [];
        },

        //新增任务-对话框关闭前
        handleClose(done) {
            this.$refs.taskForm.resetFields();
            this.fileList = [];
            done();
        },

        //设置预期结果,避免第一个用户总是标注准确率为100%
        setPredict(image){
            this.$prompt('请输入预期值', '提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
            }).then(({ value }) => {
                request.get("/tasks/setPredict",{
                    params:{
                        imgId: image.imageId,
                        setting: value
                    }
                }).then(res => {
                    this.$message.success("修改成功")
                    this.predictTableVisible = false
                }).catch(error =>{
                    this.$message.error("Net Error")
                })

            }).catch(() => {
                this.$message({
                    type: 'info',
                    message: '取消输入'
                });       
            });
        },

        //展示标注情况
        handleShow(task) {
            this.predictTableVisible = true;
            request
                .get("/tasks/workCheck", {
                    params: {
                        taskId: task.taskId,
                    },
                })
                .then((res) => {
                    this.predictData = res;
                })
                .catch((error) => {
                    this.$message.error("net error");
                });
        },

        //导出数据
        handleExport(task) {
            request
                .get("/tasks/export", {
                    params: {
                        taskId: task.taskId,
                    },
                })
                .then((response) => {
                    if (response.dataArr.length == 0) {
                        this.$message.info("暂无标注信息");
                    } else {
                        let exportHeader = response.exportHeader;
                        let exportName = response.exportName;
                        const jsonData = response.dataArr;
                        // 创建工作簿
                        const workbook = XLSX.utils.book_new();
                        // 创建工作表
                        const worksheet = XLSX.utils.json_to_sheet(jsonData);
                        console.log(worksheet);
                        // 将工作表添加到工作簿
                        XLSX.utils.book_append_sheet(
                            workbook,
                            worksheet,
                            "Sheet1"
                        );
                        // 将工作簿转换为二进制数据流
                        const excelData = XLSX.write(workbook, {
                            bookType: "xlsx",
                            type: "array",
                        });
                        // 创建Blob对象
                        const blob = new Blob([excelData], {
                            type: "application/octet-stream",
                        });
                        // 保存文件
                        saveAs(blob, exportName + ".xlsx");
                        const fields = {
                            图片id: "imgId",
                            图片名: "imgName",
                            标注者用户名: "username",
                            标注结果: "text",
                            操作时间: "time",
                        };
                    }
                });
        },

        //删除某一发布任务
        handleDelete(task){
            this.$confirm("是否删除该条记录?", "提示", {
                confirmButtonText: "确定",
                cancelButtonText: "取消",
                type: "warning",
            }).then(() => {
                request.delete("/tasks/userDel/" + task.taskId)
                    .then(res => {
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

        //分页数据变化
        handleSizeChange(pageSize) {
            this.pageSize = pageSize;
            this.load();
        },
        handleCurrentChange(pageNum) {
            this.pageNum = pageNum;
            this.load();
        },
    },
};
</script>