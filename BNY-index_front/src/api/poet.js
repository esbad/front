import service from '@/api/index.js'

export function getPoetList(params) {
  return service({
    url: '/poets',
    method: 'get',
    params
  })
}

export function getPoetFilters() {
  return service({
    url: '/poets/filters',
    method: 'get'
  })
}

/**
 * 获取诗人详情
 * @param {number|string} id
 */
export function getPoetDetail(id) {
  return service({
    url: `/poets/${id}`,
    method: 'get'
  })
}
