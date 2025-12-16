import service from '@/api/index.js'

export function getWordMap(params = {}) {
  return service({
    url: '/library/words/map',
    method: 'get',
    params
  })
}

export function getWordDetail(id) {
  return service({
    url: `/library/words/${id}`,
    method: 'get'
  })
}

export function getWordPoems(id, params = {}) {
  return service({
    url: `/library/words/${id}/poems`,
    method: 'get',
    params
  })
}

export function getWordList(params = {}) {
  const { page = 1, size = 10, ...rest } = params || {}
  return service({
    url: '/library/words',
    method: 'get',
    params: { page, size, ...rest }
  })
}

// 兼容旧调用
export const getPoems = (id, params = {}) => getWordPoems(id, params)
