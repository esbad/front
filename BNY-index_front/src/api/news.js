import service from '@/api/index.js'

export function getHomeLatestNews() {
  return service({
    url: '/news/home-latest',
    method: 'get'
  })
}

export function getNewsList(params = {}) {
  return service({
    url: '/news',
    method: 'get',
    params
  })
}

export function getNewsDetail(id) {
  return service({
    url: `/news/${id}`,
    method: 'get'
  })
}
