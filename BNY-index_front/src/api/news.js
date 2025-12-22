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

export function createNews(data) {
  return service({
    url: '/news',
    method: 'post',
    data
  })
}

export function updateNews(id, data) {
  return service({
    url: `/news/${id}`,
    method: 'put',
    data
  })
}

export function getNewsAttachments(id) {
  return service({
    url: `/news/${id}/attachments`,
    method: 'get'
  })
}

export function addNewsAttachment(id, data) {
  return service({
    url: `/news/${id}/attachments`,
    method: 'post',
    data
  })
}

export function deleteNewsAttachment(id, attachmentId) {
  return service({
    url: `/news/${id}/attachments/${attachmentId}`,
    method: 'delete'
  })
}

export function uploadNewsAttachment(file) {
  const formData = new FormData()
  formData.append('file', file)
  return service({
    url: '/news/upload-attachment',
    method: 'post',
    data: formData,
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}

export function uploadNewsCoverImage(file) {
  const formData = new FormData()
  formData.append('file', file)
  return service({
    url: '/news/upload-cover',
    method: 'post',
    data: formData,
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}

export function uploadNewsHeroImage(file) {
  const formData = new FormData()
  formData.append('file', file)
  return service({
    url: '/news/upload-hero',
    method: 'post',
    data: formData,
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}

export function uploadNewsContentImage(file) {
  const formData = new FormData()
  formData.append('file', file)
  return service({
    url: '/news/upload-content-image',
    method: 'post',
    data: formData,
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}
