import { createRouter, createWebHistory } from 'vue-router'
// 确认路径正确：../layout/Layout.vue
import Layout from '../layout/Layout.vue'

// 导入页面组件
import TodoTask from '../views/TodoTask.vue'
import ProcessDefinition from '../views/ProcessDefinition.vue'
import ProcessInstance from '../views/ProcessInstance.vue'
import TaskHistory from '../views/TaskHistory.vue'
import ProcessHistory from '../views/ProcessHistory.vue'
import ProcessDesigner from '../views/ProcessDesigner.vue'

const routes = [
  {
    path: '/',
    component: Layout,  // 根路由使用Layout布局
    redirect: '/todo-task',
    children: [  // 子路由渲染到Layout的router-view
      {
        path: 'todo-task',
        name: 'TodoTask',
        component: TodoTask,
        meta: { title: '我的待办' }
      },
      {
        path: 'process-definition',
        name: 'ProcessDefinition',
        component: ProcessDefinition,
        meta: { title: '流程定义' }
      },
      {
        path: 'process-instance',
        name: 'ProcessInstance',
        component: ProcessInstance,
        meta: { title: '流程实例' }
      },
      {
        path: 'task-history',
        name: 'TaskHistory',
        component: TaskHistory,
        meta: { title: '已办任务' }
      },
      {
        path: 'process-history',
        name: 'ProcessHistory',
        component: ProcessHistory,
        meta: { title: '流程历史' }
      },
      {
        path: 'process-designer',
        name: 'ProcessDesigner',
        component: ProcessDesigner,
        meta: { title: '流程设计器' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router