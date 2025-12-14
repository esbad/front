import service from '@/api/index.js'

/**
 * 获取词库映射（词 -> id），用于前端运行时高亮与超链接
 * 对应接口：GET /api/words/map
 * @param {Object} params
 * @param {number} [params.min_freq] - 可选，后端若支持用来过滤低频词
 * @returns {Promise}
 */
export function getWordMap(params = {}) {
  return service({
    url: '/words/map',
    method: 'get',
    params
  })
}

/**
 * 获取字词列表
 * 对应接口：GET /api/words
 * @param {Object} params
 * @param {number} [params.page=1] - 当前页
 * @param {number} [params.size=9] - 每页数量
 * @param {string} [params.keyword] - 关键字（word/length）
 * @param {string} [params.category] - 字词类型
 * @param {string} [params.sort='freq_desc'] - 排序方式
 */
export function getWordList(params = {}) {
  const { page = 1, size = 9, keyword = '', category = '', sort = 'freq_desc' } = params

  return service({
    url: '/words',
    method: 'get',
    params: { page, size, keyword, category, sort }
  })
}

/**
 * 获取词条详情
 * 对应接口：GET /api/words/{id}
 */
export function getWordDetail(id) {
  return service({
    url: `/words/${id}`,
    method: 'get'
  })
}

/**
 * 获取包含该词的诗文列表
 * 对应接口：GET /api/words/{id}/poems
 * @param {number|string} id
 * @param {{page?:number,size?:number}} params
 */
export function getPoems(id, params = {}) {
  return service({
    url: `/words/${id}/poems`,
    method: 'get',
    params
  })
}
