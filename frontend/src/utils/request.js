// frontend/src/utils/request.js
import axios from 'axios'

// 创建axios实例
const request = axios.create({
    // 后端服务地址（端口17085 + 上下文路径/flowable-demo）
    baseURL: 'http://localhost:17085/flowable-demo',
    timeout: 5000 // 超时时间
})

// 请求拦截器（可选）
request.interceptors.request.use(
    config => {
        // 可添加token等请求头信息
        return config
    },
    error => {
        return Promise.reject(error)
    }
)

// 响应拦截器（可选）
request.interceptors.response.use(
    response => {
        return response.data
    },
    error => {
        return Promise.reject(error)
    }
)

export default request