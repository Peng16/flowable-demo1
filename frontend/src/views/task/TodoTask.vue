<template>
  <div class="todo-task-container">
    <el-card shadow="hover">
      <div class="search-form">
        <el-form :inline="true" :model="searchForm" class="demo-form-inline">
          <el-form-item label="流程关键字">
            <el-input v-model="searchForm.processDefinitionKey" placeholder="请输入流程关键字"></el-input>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="getTodoTasks">查询</el-button>
            <el-button @click="resetSearch">重置</el-button>
          </el-form-item>
        </el-form>
      </div>

      <el-table :data="taskList" border stripe style="width: 100%;margin-top: 20px" v-loading="loading">
        <el-table-column prop="taskName" label="任务名称" width="150"></el-table-column>
        <el-table-column prop="processDefinitionName" label="流程名称" width="180"></el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="200">
          <template #default="scope">
            {{ scope.row.createTime | formatDate }}
          </template>
        </el-table-column>
        <el-table-column prop="assignee" label="处理人" width="100"></el-table-column>
        <el-table-column label="操作" width="300">
          <template #default="scope">
            <el-button type="primary" size="small" @click="claimTask(scope.row)">认领</el-button>
            <el-button type="success" size="small" @click="completeTask(scope.row)">完成</el-button>
            <el-button type="warning" size="small" @click="delegateTask(scope.row)">委派</el-button>
            <el-button type="danger" size="small" @click="rejectTask(scope.row)">退回</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="pageNum"
        :page-sizes="[10, 20, 50, 100]"
        :page-size="pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total">
      </el-pagination>
    </el-card>

    <!-- 完成任务弹窗 -->
    <el-dialog v-model="completeDialogVisible" title="完成任务" width="500px">
      <el-form :model="completeForm" label-width="80px">
        <el-form-item label="流程变量">
          <json-viewer :value="completeForm.variables" editable border></json-viewer>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="completeForm.remark" type="textarea" rows="3"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="completeDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="doCompleteTask">确认完成</el-button>
      </template>
    </el-dialog>

    <!-- 退回任务弹窗 -->
    <el-dialog v-model="rejectDialogVisible" title="退回任务" width="400px">
      <el-form :model="rejectForm" label-width="80px">
        <el-form-item label="退回原因">
          <el-input v-model="rejectForm.reason" type="textarea" rows="3"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="rejectDialogVisible = false">取消</el-button>
        <el-button type="danger" @click="doRejectTask">确认退回</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '@/utils/request'
import JsonViewer from 'vue3-json-viewer'

// 格式化日期过滤器
const formatDate = (dateStr) => {
  if (!dateStr) return ''
  const date = new Date(dateStr)
  return `${date.getFullYear()}-${(date.getMonth() + 1).toString().padStart(2, '0')}-${date.getDate().toString().padStart(2, '0')} ${date.getHours().toString().padStart(2, '0')}:${date.getMinutes().toString().padStart(2, '0')}:${date.getSeconds().toString().padStart(2, '0')}`
}

// 搜索表单
const searchForm = reactive({
  processDefinitionKey: ''
})

// 分页参数
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)
const loading = ref(false)
const taskList = ref([])

// 完成任务弹窗
const completeDialogVisible = ref(false)
const completeForm = reactive({
  taskId: '',
  variables: {},
  remark: ''
})

// 退回任务弹窗
const rejectDialogVisible = ref(false)
const rejectForm = reactive({
  taskId: '',
  reason: ''
})

// 获取当前用户ID（示例）
const userId = ref('admin')

// 获取待办任务列表
const getTodoTasks = async () => {
  loading.value = true
  try {
    const res = await request.get('/api/flowable/task/todo/list', {
      params: {
        pageNum: pageNum.value,
        pageSize: pageSize.value,
        userId: userId.value,
        processDefinitionKey: searchForm.processDefinitionKey
      }
    })
    taskList.value = res
    total.value = res.length // 实际需后端返回总数
    loading.value = false
  } catch (error) {
    loading.value = false
    ElMessage.error('获取待办任务失败')
  }
}

// 重置搜索
const resetSearch = () => {
  searchForm.processDefinitionKey = ''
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

// 认领任务
const claimTask = async (row) => {
  try {
    await ElMessageBox.confirm('确认认领该任务吗？', '提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await request.put(`/api/flowable/task/claim/${row.taskId}`, {}, {
      params: { userId: userId.value }
    })
    ElMessage.success('认领成功')
    getTodoTasks()
  } catch (error) {
    ElMessage.info('已取消认领')
  }
}

// 打开完成任务弹窗
const completeTask = (row) => {
  completeForm.taskId = row.taskId
  completeForm.variables = row.variables || {}
  completeForm.remark = ''
  completeDialogVisible.value = true
}

// 确认完成任务
const doCompleteTask = async () => {
  try {
    await request.post(`/api/flowable/task/complete/${completeForm.taskId}`, completeForm.variables, {
      params: { userId: userId.value }
    })
    ElMessage.success('任务完成成功')
    completeDialogVisible.value = false
    getTodoTasks()
  } catch (error) {
    ElMessage.error('任务完成失败')
  }
}

// 打开退回任务弹窗
const rejectTask = (row) => {
  rejectForm.taskId = row.taskId
  rejectForm.reason = ''
  rejectDialogVisible.value = true
}

// 确认退回任务
const doRejectTask = async () => {
  try {
    await request.post(`/api/flowable/task/reject/${rejectForm.taskId}`, {}, {
      params: {
        userId: userId.value,
        reason: rejectForm.reason
      }
    })
    ElMessage.success('任务退回成功')
    rejectDialogVisible.value = false
    getTodoTasks()
  } catch (error) {
    ElMessage.error('任务退回失败')
  }
}

// 委派任务
const delegateTask = async (row) => {
  // 简化实现，实际需选择委派对象
  try {
    const { value: assignee } = await ElMessageBox.prompt('请输入委派用户ID', '委派任务', {
      confirmButtonText: '确认',
      cancelButtonText: '取消'
    })
    if (assignee) {
      // 调用委派接口（需后端实现）
      ElMessage.success('委派成功')
      getTodoTasks()
    }
  } catch (error) {
    ElMessage.info('已取消委派')
  }
}

// 页面加载时获取数据
onMounted(() => {
  getTodoTasks()
})
</script>

<style scoped>
.todo-task-container {
  padding: 20px;
}

.search-form {
  margin-bottom: 10px;
}
</style>