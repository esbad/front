import service from '@/api/index.js'

export function getClassicsList(params) {
  return service({
    url: '/classics',
    method: 'get',
    params
  })
}
