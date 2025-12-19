// src/utils/request.js
import axios from 'axios'
import { ElMessage } from 'element-plus'

// 创建axios实例
const request = axios.create({
    // 后端服务地址（端口17085 + 上下文路径flowable-demo）
    baseURL: 'http://localhost:17085/flowable-demo',
    timeout: 10000, // 请求超时时间
    headers: {
        'Content-Type': 'application/json;charset=utf-8'
    }
})

// 请求拦截器：添加token等通用配置（可选）
request.interceptors.request.use(
    (config) => {
        // 示例：添加token到请求头
        // const token = localStorage.getItem('token')
        // if (token) {
        //   config.headers.Authorization = `Bearer ${token}`
        // }
        return config
    },
    (error) => {
        return Promise.reject(error)
    }
)

// 响应拦截器：统一处理响应结果
request.interceptors.response.use(
    (response) => {
        const res = response.data
        // 假设后端返回code=200表示成功
        if (res.code !== 200) {
            ElMessage.error(res.msg || '请求失败')
            return Promise.reject(res)
        }
        return res
    },
    (error) => {
        ElMessage.error(error.message || '服务器错误')
        return Promise.reject(error)
    }
)

export default request