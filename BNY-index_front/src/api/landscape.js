import service from '@/api/index.js'

/**
 * 获取风景名胜列表
 * 对应接口：GET /api/locations
 * @param {Object} params
 * @param {number} [params.page=1] - 当前页码
 * @param {number} [params.size=6] - 每页数量
 * @param {string} [params.keyword] - 名称/描述/历史 搜索
 * @param {string} [params.city] - 市（前端拆分后传）
 * @param {string} [params.county] - 县（前端拆分后传）
 * @param {string} [params.time] - 推荐季节标签（前端拆分后传）
 * @param {number|string} [params.isVerified] - 是否考证（0/1）
 */
export function getLandscapeList(params = {}) {
  const { page = 1, size = 6, keyword = '', city = '', county = '', time = '', isVerified = '' } = params

  return service({
    url: '/locations',
    method: 'get',
    params: { page, size, keyword, city, county, time, isVerified }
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
