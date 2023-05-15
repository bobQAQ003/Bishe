<template>
  <download-excel
          types="xls"
          :data="dataArr"
          :fields="fields"
          :name="exportName"
          :header="exportHeader"
  >
          <!-- <el-button type="success">导出</el-button> -->
  </download-excel>

</template>


<script>
export default {
data() {
    return {
      dataArr: [
          {
              name: '小明',
              age: 15,
              city: '北京市',
              school: '北京第一中学',
              tel: '888810001'
          },
          {
              name: '小红',
              age: 14,
              city: '上海市',
              school: '上海第一中学',
              tel: '888810002'
          },
          {
              name: '小强',
              age: 13,
              city: '深圳',
              school: '深圳第一中学',
              tel: '888810003'
          },
          {
              name: '小丽',
              age: 16,
              city: '广州',
              school: '广州第一中学',
              tel: '888810004'
          }
      ],
      fields: {
        姓名: 'name',
        年龄: 'age',
        城市: 'city',
        学校: 'school',
        电话: 'tel'
      },
      exportName: '这是文件的名称',
      exportHeader: '这是表格的标题',
      exportDefaultValue: '这是一个默认的数据'
    };
},

}
</script>