import service from '@/api/index.js'

export function getQuotes(params = {}) {
  const { page = 1, size = 9, ...rest } = params || {}

  return service({
    url: '/quotes',
    method: 'get',
    params: {
      page,
      size,
      ...rest
    }
  })
}
