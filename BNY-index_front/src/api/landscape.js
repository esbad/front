import service from '@/api/index.js'

export function getLandscapeList(params) {
  return service({
    url: '/locations',
    method: 'get',
    params
  })
}

export function getLandscapeDetail(id) {
  return service({
    url: `/locations/${id}`,
    method: 'get'
  })
}
