<template>
  <div class="layout-container">
    <!-- 侧边导航 -->
    <aside class="sidebar">
      <div class="logo">Flowable流程管理</div>
      <el-menu
          default-active="todo-task"
          class="el-menu-vertical-demo"
          router
      >
        <el-menu-item index="/todo-task">我的待办</el-menu-item>
        <el-menu-item index="/process-definition">流程定义</el-menu-item>
        <el-menu-item index="/process-instance">流程实例</el-menu-item>
        <el-menu-item index="/task-history">已办任务</el-menu-item>
        <el-menu-item index="/process-history">流程历史</el-menu-item>
        <el-menu-item index="/process-designer">流程设计器</el-menu-item>
      </el-menu>
    </aside>
    <!-- 主内容区 -->
    <main class="main-content">
      <router-view />
    </main>
  </div>
</template>

<script setup>
// 布局组件逻辑
</script>

<style scoped>
.layout-container {
  display: flex;
  height: 100vh;
}
.sidebar {
  width: 200px;
  background: #2e3b4e;
  color: white;
}
.logo {
  padding: 20px;
  font-size: 16px;
  text-align: center;
  border-bottom: 1px solid #444;
}
.el-menu-vertical-demo {
  border-right: none;
  height: calc(100vh - 60px);
}
.main-content {
  flex: 1;
  padding: 20px;
  background: #f5f5f5;
  overflow: auto;
}
</style>