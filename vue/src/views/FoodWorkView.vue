<template>
    <el-container>
        <el-page-header @back="goBack" content="食品标注"></el-page-header>

        <el-main>

            

        </el-main>

    </el-container>    
</template>

<style scoped>
.el-page-header{
    padding-left: 20px; 
    line-height:50px;
    width: 100%;
    border-bottom: 2px solid #e6e6e6;
}
</style>

<script>

export default {
    data(){
        return{

        };
    },
    methods:{
      goBack() {
        this.$confirm('是否返回','提示',{
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'info'
        }).then(()=>{
          window.history.back();
        })
      },
    }

}
</script>