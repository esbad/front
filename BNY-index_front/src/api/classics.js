import service from '@/api/index.js'

export function getClassicsList(params) {
  return service({
    url: '/classics',
    method: 'get',
    params
  })
}

/**
 * 获取典籍详情
 * @param {number|string} id
 */
export function getClassicsDetail(id) {
  return service({
    url: `/classics/${id}`,
    method: 'get'
  })
}
