import service from '@/api/index.js'

export function getQuotes(params) {
  return service({
    url: '/quotes',
    method: 'get',
    params
  })
}
