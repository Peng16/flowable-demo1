<template>
  <div class="todo-task-container">
    <el-card title="我的待办任务" shadow="hover">
      <!-- 查询条件 -->
      <el-form :inline="true" :model="searchForm" class="mb-4">
        <el-form-item label="流程名称">
          <el-input v-model="searchForm.processDefinitionKey" placeholder="请输入流程名称" clearable />
        </el-form-item>
        <el-form-item label="处理人">
          <el-input v-model="searchForm.userId" placeholder="请输入处理人ID" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="getTodoTasks">查询</el-button>
          <el-button @click="resetSearch">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 任务列表 -->
      <el-table :data="taskList" border stripe @row-click="handleRowClick">
        <el-table-column prop="id" label="任务ID" width="180" />
        <el-table-column prop="name" label="任务名称" width="150" />
        <el-table-column prop="processDefinitionName" label="流程名称" width="180" />
        <el-table-column prop="processDefinitionKey" label="流程Key" width="150" />
        <el-table-column prop="processInstanceId" label="实例ID" width="180" />
        <el-table-column prop="assignee" label="处理人" width="100" />
        <el-table-column prop="createTime" label="创建时间" width="200" />
        <el-table-column label="操作" width="200">
          <template #default="scope">
            <el-button type="primary" size="small" @click="handleComplete(scope.row)">完成</el-button>
            <el-button type="info" size="small" @click="handleView(scope.row)">查看</el-button>
            <el-button type="warning" size="small" @click="handleAssign(scope.row)">委派</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <el-pagination
          v-model:current-page="pageNum"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 50, 100]"
          :total="total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          class="mt-4 pagination-right"
      />

      <!-- 完成任务弹窗 -->
      <el-dialog v-model="completeDialogVisible" title="完成任务" width="500px">
        <el-form :model="completeForm" label-width="80px">
          <el-form-item label="处理意见">
            <el-input v-model="completeForm.comment" type="textarea" rows="4" placeholder="请输入处理意见" />
          </el-form-item>
          <el-form-item label="流程变量">
            <json-viewer v-model="completeForm.variables" :expand-depth="2" copyable editable />
          </el-form-item>
        </el-form>
        <template #footer>
          <el-button @click="completeDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitComplete">确认完成</el-button>
        </template>
      </el-dialog>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '@/utils/request' // 导入请求工具
import JsonViewer from 'vue3-json-viewer' // 导入JSON查看组件
import 'vue3-json-viewer/dist/index.css' // 导入JSON组件样式

// 响应式数据
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)
const taskList = ref([])
const searchForm = reactive({
  processDefinitionKey: '',
  userId: 'admin' // 默认当前用户
})
const completeDialogVisible = ref(false)
const completeForm = reactive({
  taskId: '',
  comment: '',
  variables: {}
})

// 初始化加载数据
onMounted(() => {
  getTodoTasks()
})

// 获取待办任务列表
const getTodoTasks = async () => {
  try {
    const res = await request.get('/api/flowable/task/todo/list', {
      params: {
        pageNum: pageNum.value,
        pageSize: pageSize.value,
        userId: searchForm.userId,
        processDefinitionKey: searchForm.processDefinitionKey
      }
    })
    taskList.value = res.data.records || []
    total.value = res.data.total || 0
  } catch (error) {
    console.error('获取待办任务失败：', error)
  }
}

// 重置查询条件
const resetSearch = () => {
  searchForm.processDefinitionKey = ''
  searchForm.userId = 'admin'
  pageNum.value = 1
  getTodoTasks()
}

// 分页大小改变
const handleSizeChange = (val) => {
  pageSize.value = val
  getTodoTasks()
}

// 当前页改变
const handleCurrentChange = (val) => {
  pageNum.value = val
  getTodoTasks()
}

// 行点击事件
const handleRowClick = (row) => {
  console.log('点击任务行：', row)
}

// 查看任务详情
const handleView = async (row) => {
  try {
    const res = await request.get(`/api/flowable/task/${row.id}`)
    ElMessage.success('获取任务详情成功')
    console.log('任务详情：', res.data)
  } catch (error) {
    ElMessage.error('获取任务详情失败')
  }
}

// 打开完成任务弹窗
const handleComplete = (row) => {
  completeForm.taskId = row.id
  completeForm.comment = ''
  completeForm.variables = {}
  completeDialogVisible.value = true
}

// 提交完成任务
const submitComplete = async () => {
  try {
    await request.post('/api/flowable/task/complete', {
      taskId: completeForm.taskId,
      comment: completeForm.comment,
      variables: completeForm.variables
    })
    ElMessage.success('任务完成成功')
    completeDialogVisible.value = false
    getTodoTasks() // 刷新列表
  } catch (error) {
    ElMessage.error('任务完成失败')
  }
}

// 任务委派
const handleAssign = async (row) => {
  try {
    await ElMessageBox.prompt('请输入被委派人ID', '任务委派', {
      confirmButtonText: '确定',
      cancelButtonText: '取消'
    }).then(async ({ value }) => {
      await request.post(`/api/flowable/task/${row.id}/assign`, {
        assignee: value
      })
      ElMessage.success('任务委派成功')
      getTodoTasks() // 刷新列表
    })
  } catch (error) {
    ElMessage.info('已取消委派')
  }
}
</script>

<style scoped>
.todo-task-container {
  padding: 10px;
}

.mb-4 {
  margin-bottom: 16px;
}

.mt-4 {
  margin-top: 16px;
}

.pagination-right {
  text-align: right;
}
</style>