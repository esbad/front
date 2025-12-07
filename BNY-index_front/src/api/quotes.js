import service from '@/api/index.js'

/**
 * 获取名句列表
 * 对应接口：GET /api/quotes
 * @param {Object} params
 * @param {number} [params.page=1] - 当前页码
 * @param {number} [params.size=9] - 每页数量
 * @param {string} [params.keyword] - 关键字搜索
 * @param {string} [params.imagery] - 意象筛选
 * @param {string} [params.sentiment] - 感情基调筛选
 * @param {string} [params.season] - 时令筛选
 */
export function getQuotes(params = {}) {
  const { page = 1, size = 9, ...rest } = params || {}

  return service({
    url: '/quotes',
    method: 'get',
    params: {
      page,
      size,
      ...rest
    }
  })
}
