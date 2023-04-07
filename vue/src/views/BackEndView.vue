<template>
  <div style="height: 100%">
      <el-container>
        <el-main>
          <div style="margin: 10px">
            <el-input
              style="width: 200px; margin-right: 5px"
              placeholder="请输入名称"
              suffix-icon="el-icon-search"
            ></el-input>
            <el-input
              style="width: 200px; margin-right: 5px"
              placeholder="请输入邮箱"
              suffix-icon="el-icon-message"
            ></el-input>
            <el-input
              style="width: 200px; margin-right: 5px"
              placeholder="请输入地址"
              suffix-icon="el-icon-place"
            ></el-input>
            <el-button type="primary">搜索</el-button>
          </div>

          <div style="margin: 10px">
            <el-button type="primary"
              >新增 <i class="el-icon-circle-plus-outline"></i
            ></el-button>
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

          <el-table :data="tableData" border="stripe" stripe="true">
            <el-table-column
              prop="date"
              label="日期"
              width="140"
            ></el-table-column>
            <el-table-column
              prop="name"
              label="姓名"
              width="120"
            ></el-table-column>
            <el-table-column prop="address" label="地址"></el-table-column>
            <el-table-column label="操作">
              <el-button type="success"
                >编辑<i class="el-icon-edit"></i
              ></el-button>
              <el-button type="danger"
                >删除<i class="el-icon-remove-outline"></i
              ></el-button>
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
              :current-page="currentPage4"
              :page-sizes="[5, 10, 15, 20]"
              :page-size="5"
              layout="total, sizes, prev, pager, next, jumper"
              :total="400"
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

.el-aside {
  color: #333;
  height: 100%;
}
</style>

<script>
import { Collapse } from "element-ui";

export default {
  name: "backendView",
  data() {
    const item = {
      date: "2016-05-02",
      name: "王小虎",
      address: "上海市普陀区金沙江路 1518 弄",
    };
    return {
      tableData: Array(20).fill(item),
      collapseBtnCalss: "el-icon-s-fold",
      isCollapse: false,
      sideWidth: 200,
      value: this.value
    };
  },
  methods: {
    collapse() {
      this.isCollapse = !this.isCollapse;
      if (this.isCollapse) {
        this.sideWidth = 64;
        this.collapseBtnCalss = "el-icon-s-unfold";
      } else {
        this.collapseBtnCalss = "el-icon-s-fold";
      }
    },
  },
};
</script>
