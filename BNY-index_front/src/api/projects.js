import service from '@/api/index.js'

export function getProjectsList(params = {}) {
  return service({
    url: '/projects',
    method: 'get',
    params
  })
}

export function getProjectDetail(id) {
  return service({
    url: `/projects/${id}`,
    method: 'get'
  })
}

export function createProject(data) {
  return service({
    url: '/projects',
    method: 'post',
    data
  })
}

export function updateProject(id, data) {
  return service({
    url: `/projects/${id}`,
    method: 'put',
    data
  })
}

export function deleteProject(id) {
  return service({
    url: `/projects/${id}`,
    method: 'delete'
  })
}

export function importProjectsExcel(file) {
  const formData = new FormData()
  formData.append('file', file)
  return service({
    url: '/projects/import',
    method: 'post',
    data: formData,
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}
