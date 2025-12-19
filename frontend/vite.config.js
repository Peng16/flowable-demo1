// vite.config.js
import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import path from 'path' // 需导入path模块

// https://vitejs.dev/config/
export default defineConfig({
  plugins: [vue()],
  resolve: {
    // 配置路径别名
    alias: {
      '@': path.resolve(__dirname, 'src') // @ 指向src根目录
    }
  },
  server: {
    port: 8081, // 前端启动端口，和后端跨域配置一致
    open: true, // 启动后自动打开浏览器
    cors: true // 允许跨域（可选）
  }
})