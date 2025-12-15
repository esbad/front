import axios from 'axios'
import { useUserStore } from '@/stores/user.js'

const service = axios.create({
  baseURL: '/api',
  timeout: 5000
})

// Request interceptor: attach token before each request
service.interceptors.request.use(
  (config) => {
    const userStore = useUserStore()
    const token = userStore?.token

    if (token) {
      config.headers['Authorization'] = `Bearer ${token}`
    }
    return config
  },
  (error) => Promise.reject(error)
)

export default service
