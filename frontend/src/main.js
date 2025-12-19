// src/main.js
import { createApp } from 'vue'
import './style.css'
import App from './App.vue'
import router from './router' // 导入路由
import ElementPlus from 'element-plus' // 确保导入 ElementPlus
import 'element-plus/dist/index.css' // 导入 ElementPlus 样式

createApp(App)
    .use(router) // 使用路由
    .use(ElementPlus) // 使用 ElementPlus
    .mount('#app')
