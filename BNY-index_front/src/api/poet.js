import service from '@/api/index.js'

/**
 * 获取诗人列表
 * 对应接口：GET /api/poets
 * @param {Object} params
 * @param {number} [params.page=1] - 当前页码
 * @param {number} [params.size=9] - 每页数量
 * @param {string} [params.keyword] - 姓名 / 号 / 字 搜索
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
 * 获取诗人朝代配置
 * 对应接口：GET /api/categories/dynasties
 */
export function getPoetDynasties() {
  return service({
    url: '/categories/dynasties',
    method: 'get'
  })
}

// 兼容旧调用
export const getPoetFilters = getPoetDynasties

/**
 * 获取诗人详情
 * 对应接口：GET /api/poets/{id}
 * @param {number|string} id
 */
export function getPoetDetail(id) {
  return service({
    url: `/poets/${id}`,
    method: 'get'
  })
}
