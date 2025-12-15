import service from '@/api/index.js'

/**
 * 获取风景名胜列表
 * 对应接口：GET /api/locations
 * @param {Object} params
 * @param {number} [params.page=1] - 当前页码
 * @param {number} [params.size=6] - 每页数量
 * @param {string} [params.keyword] - 景点名称搜索
 * @param {string} [params.address] - 所在地筛选
 * @param {string} [params.time] - 适宜季节筛选
 */
export function getLandscapeList(params = {}) {
  const { page = 1, size = 6, keyword = '', address = '', time = '' } = params

  return service({
    url: '/locations',
    method: 'get',
    params: { page, size, keyword, address, time }
  })
}

/**
 * 获取风景名胜详情
 * 对应接口：GET /api/locations/{id}
 * @param {number|string} id - 景点ID
 */
export function getLandscapeDetail(id) {
  return service({
    url: `/locations/${id}`,
    method: 'get'
  })
}
