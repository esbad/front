import service from '@/api/index.js'

const BASE_URL = '/user'

export const login = (data) => service.post(`${BASE_URL}/login`, data)

export const register = (data) => service.post(`${BASE_URL}/register`, data)

export const getUserInfo = () => service.get(`${BASE_URL}/info`)
