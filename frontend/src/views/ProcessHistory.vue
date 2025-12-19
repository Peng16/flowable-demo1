<template>
  <div class="process-history">
    <el-card title="流程历史">
      <el-table :data="historyProcessList" border style="margin-top: 10px">
        <el-table-column prop="id" label="实例ID" width="200" />
        <el-table-column prop="processName" label="流程名称" width="180" />
        <el-table-column prop="startUser" label="启动人" width="120" />
        <el-table-column prop="startTime" label="启动时间" width="200" />
        <el-table-column prop="endTime" label="结束时间" width="200" />
        <el-table-column label="操作" width="120">
          <template #default="scope">
            <el-button type="text" size="small">查看轨迹</el-button>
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
const historyProcessList = []
</script>

<style scoped>
.process-history {
  width: 100%;
  height: 100%;
}
</style>