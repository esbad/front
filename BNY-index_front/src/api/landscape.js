import service from '@/api/index.js'

export function getLandscapeList(params) {
  return service({
    url: '/landscapes',
    method: 'get',
    params
  })
}

export function getLandscapeDetail(id) {
  return service({
    url: `/landscapes/${id}`,
    method: 'get'
  })
}
