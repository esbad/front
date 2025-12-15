import service from '@/api/index.js'

/**
 * 获取诗人列表
 * 对应接口：GET /api/poets
 * @param {Object} params
 * @param {number} [params.page=1] - 当前页码
 * @param {number} [params.size=9] - 每页数量
 * @param {string} [params.keyword] - 姓名 / 字 / 号 搜索
 * @param {string} [params.dynasty] - 朝代筛选
 * @param {string} [params.letter] - 首字母筛选
 */
export function getPoetList(params = {}) {
  const { page = 1, size = 9, keyword = '', dynasty = '', letter = '' } = params

  return service({
    url: '/poets',
    method: 'get',
    params: {
      page,
      size,
      keyword,
      dynasty,
      letter
    }
  })
}

/**
 * 获取诗人朝代筛选列表
 * 对应接口：GET /api/categories/dynasties
 */
export function getPoetDynasties() {
  return service({
    url: '/categories/dynasties',
    method: 'get'
  })
}

// 兼容旧用法
export const getPoetFilters = getPoetDynasties

/**
 * 获取诗人详情
 * 对应接口：GET /api/poets/{id}
 * @param {number|string} id - 诗人ID
 */
export function getPoetDetail(id) {
  return service({
    url: `/poets/${id}`,
    method: 'get'
  })
}

/**
 * 获取诗人作品列表
 * 对应接口：GET /api/poets/{id}/poems
 * @param {number|string} id - 诗人ID
 * @param {Object} params - 分页与筛选参数
 */
export function getPoetPoems(id, params = {}) {
  if (!id) return Promise.resolve({ data: { data: { rows: [] } } })
  const { page = 1, size = 10, ...rest } = params
  return service({
    url: `/poets/${id}/poems`,
    method: 'get',
    params: { page, size, ...rest }
  })
}
