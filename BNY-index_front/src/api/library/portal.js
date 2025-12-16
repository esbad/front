import service from '@/api/index.js'

export function getPortalDashboard() {
  return service({
    url: '/portal/dashboard',
    method: 'get'
  })
}
