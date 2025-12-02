import service from '@/api/index.js'

/**
 * 获取诗文列表 (文档 2.1) [cite: 57]
 * @param {Object} params - { page, size, keyword, dynasty, categoryId, sort }
 */
export function getPoemList(params) {
  return service({
    url: '/poems', // [cite: 59]
    method: 'get',
    params
  })
}

/**
 * 获取分类标签 (文档 5.1) [cite: 185]
 * 用于侧边栏筛选
 */
export function getCategories() {
  return service({
    url: '/categories/all', // 
    method: 'get'
  })
}

/**
 * 获取诗文详情
 * @param {number|string} id
 */
export function getPoemDetail(id) {
  return service({
    url: `/poems/${id}`,
    method: 'get'
  })
}
