<template>
  <div style="height: 100%">
    <el-container style="height: 100%" direction="vertical">
      <div style="align-items: center;" >
        <el-page-header @back="goBack" content="详情页面" style="line-height:50px">
        </el-page-header>
      </div>

      <el-main>
        <el-row :gutter="20" type="flex" justify="center">
          <el-col>
            <div class="grid-content">
                <div style="font-size: 20px">
                  手机买回来快一个月了，但是今天才发现机身不平的问题，想问一下亲们也遇到过这种情况吗，应该怎么处理呢，会影响以后的使用吗？
                </div>
            </div>
          </el-col>
          <el-col>
            <div class="grid-content">
              <div>
                <div style="height:20px; background: white">负面情感识别</div>
                <div class="comment">
                  <el-button type="text" size="15px">1、负面情感：商品缺点或可能存在的问题，对店铺/服务等的差评</el-button>
                  <el-button type="text" size="15px">2、非负面情感</el-button>
                </div>
              </div>
            </div>
            <div class="grid-content">
              <div>
                <div style="height:20px;">问题维度识别</div>
                <div class="comment">
                  <el-button type="text" size="15px">1、商品价格、</el-button>
                  <el-button type="text" size="15px">2、商品质量、功能等</el-button>
                  <el-button type="text" size="15px">3、是否有货</el-button>
                  <el-button type="text" size="15px">4、物流情况</el-button>
                  <el-button type="text" size="15px">5、服务：退换货、客服</el-button>
                </div>
              </div>
            </div>
          </el-col>
        </el-row>
      </el-main>

    </el-container>
  </div>
</template>

<style>
.el-row {
  margin-bottom: 20px;
  &:last-child {
    margin-bottom: 0;
  }
}
.el-col {
  border-radius: 4px;
}
.grid-content {
  border-radius: 4px;
  min-height: 150px;
  background: #d3dce6;
}
.row-bg {
  padding: 10px 0;
  background-color: #f9fafc;
}
.comment{
  display: flex;
  flex-direction: column;
  align-items: flex-start;
}
</style>

<script>
  export default {
    data () {
      return {
        radio: 1
      };
    },
    methods: {
      goBack() {
        this.$confirm('是否返回','提示',{
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'info'
        }).then(()=>{
          window.history.back();
        })
      }
    }
  }
</script>