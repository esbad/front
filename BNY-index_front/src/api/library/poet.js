import service from '@/api/index.js'

export function getPoetList(params = {}) {
  const { page = 1, size = 9, keyword = '', dynasty = '', letter = '' } = params

  return service({
    url: '/library/poets',
    method: 'get',
    params: { page, size, keyword, dynasty, letter }
  })
}

export function getPoetDynasties() {
  return service({
    url: '/library/categories/dynasties',
    method: 'get'
  })
}

// 兼容旧调用
export const getPoetFilters = getPoetDynasties

export function getPoetDetail(id) {
  return service({
    url: `/library/poets/${id}`,
    method: 'get'
  })
}

export function getPoetPoems(id, params = {}) {
  if (!id) return Promise.resolve({ data: { data: { rows: [] } } })
  const { page = 1, size = 10, ...rest } = params
  return service({
    url: `/library/poets/${id}/poems`,
    method: 'get',
    params: { page, size, ...rest }
  })
}
