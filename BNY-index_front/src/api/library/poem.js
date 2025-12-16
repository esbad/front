import service from '@/api/index.js'

export function getPoemList(params = {}) {
  const { page = 1, size = 5, keyword = '', dynasty = '', categoryId = '', sort = '' } = params

  return service({
    url: '/library/poems',
    method: 'get',
    params: { page, size, keyword, dynasty, categoryId, sort }
  })
}

export function getCategories() {
  return service({
    url: '/library/categories/all',
    method: 'get'
  })
}

export function getPoemDetail(id) {
  return service({
    url: `/library/poems/${id}`,
    method: 'get'
  })
}
