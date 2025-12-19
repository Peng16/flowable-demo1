<template>
  <div class="process-instance">
    <el-card title="流程实例管理">
      <el-button type="primary" size="small">启动流程</el-button>
      <el-button type="warning" size="small">挂起/激活</el-button>
      <el-button type="danger" size="small">终止流程</el-button>
      <el-table :data="instanceList" border style="margin-top: 10px">
        <el-table-column prop="id" label="实例ID" width="200" />
        <el-table-column prop="processName" label="流程名称" width="180" />
        <el-table-column prop="startUser" label="启动人" width="120" />
        <el-table-column prop="startTime" label="启动时间" width="200" />
        <el-table-column prop="status" label="状态" width="100" />
        <el-table-column label="操作" width="200">
          <template #default="scope">
            <el-button type="text" size="small">查看轨迹</el-button>
            <el-button type="text" size="small">变量</el-button>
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
const instanceList = []
</script>

<style scoped>
.process-instance {
  width: 100%;
  height: 100%;
}
</style>