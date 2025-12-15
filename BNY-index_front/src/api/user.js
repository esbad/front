import service from '@/api/index.js'

const BASE_URL = '/user'

export const login = (data) => service.post(`${BASE_URL}/login`, data)

export const register = (data) => service.post(`${BASE_URL}/register`, data)

export const getUserInfo = () => service.get(`${BASE_URL}/info`)

// 获取当前用户信息
export const getCurrentUser = () => service.get('/user/me')

// 更新当前用户信息
export const updateCurrentUser = (data) => service.put('/user/me', data)

// 获取收藏列表
export const getUserFavorites = (params) => service.get('/user/favorites', { params })

// 收藏/取消收藏
export const toggleFavorite = (data) => service.post('/user/favorites/toggle', data)

// 管理员获取用户列表
export const getAdminUsers = (params) => service.get('/admin/users', { params })

// 管理员更新用户角色/状态
export const updateAdminUser = (id, data) => service.put(`/admin/users/${id}`, data)

// 退出登录（可选，前端仍需清空本地状态）
export const logoutUser = () => service.post('/auth/logout')
