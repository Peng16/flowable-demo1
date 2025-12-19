import { createRouter, createWebHistory } from 'vue-router'
import Layout from '../layout/Layout.vue'

// 导入页面组件
import ProcessDefinition from '../views/process/ProcessDefinition.vue'
import ProcessInstance from '../views/process/ProcessInstance.vue'
import TodoTask from '../views/task/TodoTask.vue'
import TaskHistory from '../views/task/TaskHistory.vue'
import ProcessDesigner from '../views/designer/ProcessDesigner.vue'
import ProcessHistory from '../views/history/ProcessHistory.vue'

const routes = [
  {
    path: '/',
    component: Layout,
    redirect: '/todo-task',
    children: [
      { path: 'process-definition', name: 'ProcessDefinition', component: ProcessDefinition, meta: { title: '流程定义' } },
      { path: 'process-instance', name: 'ProcessInstance', component: ProcessInstance, meta: { title: '流程实例' } },
      { path: 'todo-task', name: 'TodoTask', component: TodoTask, meta: { title: '我的待办' } },
      { path: 'task-history', name: 'TaskHistory', component: TaskHistory, meta: { title: '已办任务' } },
      { path: 'process-history', name: 'ProcessHistory', component: ProcessHistory, meta: { title: '流程历史' } },
      { path: 'process-designer', name: 'ProcessDesigner', component: ProcessDesigner, meta: { title: '流程设计器' } }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  document.title = to.meta.title || 'Flowable工作流'
  next()
})

export default router