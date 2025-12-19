<template>
  <div class="task-history">
    <el-card title="已办任务">
      <el-table :data="historyTaskList" border style="margin-top: 10px">
        <el-table-column prop="taskId" label="任务ID" width="180" />
        <el-table-column prop="processName" label="流程名称" width="180" />
        <el-table-column prop="endTime" label="完成时间" width="200" />
        <el-table-column prop="assignee" label="处理人" width="120" />
        <el-table-column label="操作" width="120">
          <template #default="scope">
            <el-button type="text" size="small">查看</el-button>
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
const historyTaskList = []
</script>

<style scoped>
.task-history {
  width: 100%;
  height: 100%;
}
</style>