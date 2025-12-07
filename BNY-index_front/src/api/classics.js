import service from '@/api/index.js'

/**
 * 获取典籍列表
 * 对应接口：GET /api/classics
 * @param {Object} params
 * @param {number} [params.page=1] - 当前页码
 * @param {number} [params.size=9] - 每页数量
 * @param {string} [params.keyword] - 关键字搜索
 * @param {string} [params.type] - 馆藏分类
 */
export function getClassicsList(params = {}) {
  const { page = 1, size = 9, ...rest } = params || {}

  return service({
    url: '/classics',
    method: 'get',
    params: {
      page,
      size,
      ...rest
    }
  })
}

/**
 * 获取典籍详情
 * 对应接口：GET /api/classics/{id}
 * @param {number|string} id - 典籍ID
 */
export function getClassicsDetail(id) {
  return service({
    url: `/classics/${id}`,
    method: 'get'
  })
}
