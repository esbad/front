import service from '@/api/index.js'

export function getClassicsList(params = {}) {
  const { page = 1, size = 9, ...rest } = params || {}

  return service({
    url: '/library/classics',
    method: 'get',
    params: { page, size, ...rest }
  })
}

export function getClassicsDetail(id) {
  return service({
    url: `/library/classics/${id}`,
    method: 'get'
  })
}
