import service from '@/api/index.js'

export function getLandscapeList(params = {}) {
  const { page = 1, size = 6, keyword = '', address = '', time = '' } = params

  return service({
    url: '/library/locations',
    method: 'get',
    params: { page, size, keyword, address, time }
  })
}

export function getLandscapeDetail(id) {
  return service({
    url: `/library/locations/${id}`,
    method: 'get'
  })
}
