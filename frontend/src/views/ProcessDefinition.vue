<template>
  <div class="process-definition">
    <el-card title="流程定义管理">
      <el-button type="primary" size="small">部署流程</el-button>
      <el-button type="warning" size="small">挂起/激活</el-button>
      <el-table :data="definitionList" border style="margin-top: 10px">
        <el-table-column prop="id" label="流程定义ID" width="200" />
        <el-table-column prop="name" label="流程名称" width="180" />
        <el-table-column prop="key" label="流程Key" width="180" />
        <el-table-column prop="version" label="版本" width="80" />
        <el-table-column prop="deployTime" label="部署时间" width="200" />
        <el-table-column label="操作" width="200">
          <template #default="scope">
            <el-button type="text" size="small">查看XML</el-button>
            <el-button type="text" size="small">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
          :current-page="1"
          :page-size="10"
          layout="total, sizes, prev, pager, next, jumper"
          :total="0"
          style="margin-top: 10px; text-align: right"
      >
      </el-pagination>
    </el-card>
  </div>
</template>

<script setup>
const definitionList = []
</script>

<style scoped>
.process-definition {
  width: 100%;
  height: 100%;
}
</style>