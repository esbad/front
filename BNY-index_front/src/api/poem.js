import service from '@/api/index.js'

/**
 * 获取诗文列表
 * 对应接口：GET /api/poems
 * @param {Object} params
 * @param {number} [params.page=1] - 当前页码
 * @param {number} [params.size=10] - 每页数量
 * @param {string} [params.keyword] - 标题 / 正文 搜索
 * @param {string} [params.dynasty] - 朝代筛选
 * @param {number|string} [params.poetId] - 诗人ID
 * @param {string} [params.sort] - 排序方式，如 latest / popular
 */
export function getPoemList(params = {}) {
  const { page = 1, size = 10, keyword = '', dynasty = '', poetId = '', sort = '' } = params

  return service({
    url: '/poems',
    method: 'get',
    params: { page, size, keyword, dynasty, poetId, sort }
  })
}

/**
 * 获取诗文分类 / 标签
 * 对应接口：GET /api/categories/all
 */
export function getCategories() {
  return service({
    url: '/categories/all',
    method: 'get'
  })
}

/**
 * 获取诗文详情
 * 对应接口：GET /api/poems/{id}
 * @param {number|string} id - 诗文ID
 */
export function getPoemDetail(id) {
  return service({
    url: `/poems/${id}`,
    method: 'get'
  })
}
