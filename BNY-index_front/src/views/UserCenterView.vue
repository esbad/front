<script setup>
import { computed, ref, watch, reactive, onMounted } from 'vue'
import { useUserStore } from '@/stores/user.js'
import { useRouter, useRoute } from 'vue-router'
import {
  getCurrentUser,
  updateCurrentUser,
  getUserFavorites,
  getAdminUsers,
  updateAdminUser,
  logoutUser
} from '@/api/user'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const ROLE_LABEL_MAP = {
  ROLE_ADMIN: '系统管理员',
  ROLE_TEACHER: '教师',
  ROLE_AUDITOR: '内容审核员',
  ROLE_EDITOR: '内容编辑',
  ROLE_USER: '注册用户',
  ROLE_VISITOR: '访客'
}

const ROLE_ALIAS_MAP = {
  admin: 'ROLE_ADMIN',
  teacher: 'ROLE_TEACHER',
  auditor: 'ROLE_AUDITOR',
  editor: 'ROLE_EDITOR',
  user: 'ROLE_USER',
  guest: 'ROLE_VISITOR',
  visitor: 'ROLE_VISITOR'
}

const defaultAvatar =
  'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?q=80&w=320&auto=format&fit=crop'

const activeTab = ref(route.query.tab || 'profile')

const profileLoading = ref(false)
const profileSaving = ref(false)
const profileForm = reactive({
  username: '',
  name: '',
  title: '',
  email: '',
  bio: '',
  avatar: defaultAvatar,
  roles: []
})
const profileSnapshot = ref(null)

const displayProfile = computed(() => {
  const info = userStore.userInfo || {}
  return {
    name: info.name || info.username || profileForm.name || '用户',
    title: info.title || profileForm.title || '研究者',
    email: info.email || profileForm.email || 'unknown@domain.com',
    bio: info.bio || profileForm.bio || '这里是您的个人简介，占位文案。',
    avatar: info.avatar || profileForm.avatar || defaultAvatar,
    roles: info.roles || info.roleList || info.role_list || profileForm.roles || []
  }
})

const normalizeRoleCode = (role) => {
  if (!role) return ''
  if (Array.isArray(role)) return normalizeRoleCode(role[0])
  if (typeof role === 'string') {
    const raw = role.trim()
    if (!raw) return ''
    const alias = ROLE_ALIAS_MAP[raw.toLowerCase()]
    if (alias) return alias
    const upper = raw.toUpperCase()
    return ROLE_LABEL_MAP[upper] ? upper : upper
  }
  const fromObj = role.roleName || role.role_name || role.name || role.code || role.id || ''
  return normalizeRoleCode(fromObj)
}

const normalizedRoles = computed(() =>
  Array.isArray(displayProfile.value.roles)
    ? displayProfile.value.roles.map((r) => normalizeRoleCode(r)).filter(Boolean)
    : []
)

const getRoleDisplayName = (role) => {
  if (role && typeof role === 'object') {
    const desc = role.roleDesc || role.role_desc || role.desc
    if (desc) return desc
  }
  const code = normalizeRoleCode(role)
  return ROLE_LABEL_MAP[code] || code || ''
}

const roleText = computed(() => {
  const roles = displayProfile.value.roles
  const labels = Array.isArray(roles)
    ? roles.map((item) => getRoleDisplayName(item)).filter(Boolean)
    : []
  return labels.length ? labels.join(' / ') : '访客'
})
const canManage = computed(() =>
  normalizedRoles.value.some((role) => role === 'ROLE_ADMIN' || role === 'ROLE_TEACHER')
)

const favorites = ref([])
const favoritesLoading = ref(false)
const favoritesTotal = ref(0)
const favoritesParams = reactive({
  page: 1,
  size: 20,
  type: ''
})
const favoriteTypes = [
  { label: '全部类型', value: '' },
  { label: '诗词', value: 'poem' },
  { label: '典籍', value: 'classic' },
  { label: '山水', value: 'landscape' },
  { label: '名句', value: 'quote' }
]
const favoritePageCount = computed(() =>
  Math.max(1, Math.ceil((favoritesTotal.value || 0) / (favoritesParams.size || 1)))
)

const members = ref([])
const membersLoading = ref(false)
const membersTotal = ref(0)
const adminParams = reactive({
  page: 1,
  size: 20,
  keyword: ''
})
const adminPageCount = computed(() =>
  Math.max(1, Math.ceil((membersTotal.value || 0) / (adminParams.size || 1)))
)
const memberUpdating = reactive({})

const roleOptions = [
  { label: '系统管理员', value: 'ROLE_ADMIN' },
  { label: '教师', value: 'ROLE_TEACHER' },
  { label: '内容审核员', value: 'ROLE_AUDITOR' },
  { label: '内容编辑', value: 'ROLE_EDITOR' },
  { label: '注册用户', value: 'ROLE_USER' },
  { label: '访客', value: 'ROLE_VISITOR' }
]
const statusOptions = [
  { label: '正常', value: 'normal' },
  { label: '已禁用', value: 'banned' }
]

const goTo = (tab, updateRoute = true) => {
  const target = tab === 'admin' && !canManage.value ? 'profile' : tab
  activeTab.value = target
  if (updateRoute) {
    router.replace({ name: 'user-center', query: { tab: target } })
  }
}

const handleLogout = () => {
  logoutUser().finally(() => {
    userStore.logout()
    router.push('/')
  })
}

const fillProfileForm = (data = {}) => {
  const normalized = {
    username: data.username || '',
    name: data.name || data.username || '',
    title: data.title || '',
    email: data.email || '',
    bio: data.bio || '',
    avatar: data.avatar || defaultAvatar,
    roles: data.roles || data.roleList || data.role_list || []
  }
  Object.assign(profileForm, normalized)
  profileSnapshot.value = { ...normalized }
}

watch(
  () => route.query.tab,
  (val) => {
    if (!val) return
    if (val === 'admin' && !canManage.value) {
      goTo('profile')
      return
    }
    goTo(val, false)
  }
)

watch(canManage, (val) => {
  if (!val && activeTab.value === 'admin') {
    goTo('profile')
  } else if (val && activeTab.value === 'admin') {
    fetchMembers()
  }
})

const fetchProfile = async () => {
  if (!userStore.isLoggedIn) {
    fillProfileForm(userStore.userInfo || {})
    return
  }
  profileLoading.value = true
  try {
    const res = await getCurrentUser()
    const data = res?.data?.data || res?.data
    if (data) {
      userStore.setLoginState(userStore.token, data)
      fillProfileForm(data)
    }
  } catch (e) {
    console.error('获取用户信息失败', e)
  } finally {
    profileLoading.value = false
  }
}

const handleProfileSave = async () => {
  profileSaving.value = true
  try {
    const payload = {
      username: profileForm.username || profileForm.name,
      name: profileForm.name,
      title: profileForm.title,
      email: profileForm.email,
      bio: profileForm.bio
    }
    await updateCurrentUser(payload)
    await fetchProfile()
  } catch (e) {
    console.error('更新用户信息失败', e)
  } finally {
    profileSaving.value = false
  }
}

const handleProfileReset = () => {
  if (profileSnapshot.value) {
    Object.assign(profileForm, profileSnapshot.value)
  }
}

const fetchFavorites = async () => {
  if (!userStore.isLoggedIn) {
    favorites.value = []
    favoritesTotal.value = 0
    return
  }
  favoritesLoading.value = true
  try {
    const res = await getUserFavorites({ ...favoritesParams })
    const data = res?.data?.data || res?.data || {}
    favorites.value = Array.isArray(data.rows) ? data.rows : []
    favoritesTotal.value = Number(data.total) || favorites.value.length
  } catch (e) {
    console.error('获取收藏失败', e)
    favorites.value = []
    favoritesTotal.value = 0
  } finally {
    favoritesLoading.value = false
  }
}

const changeFavoritesPage = (page) => {
  const maxPage = Math.max(1, favoritePageCount.value)
  const nextPage = Math.min(Math.max(page, 1), maxPage)
  if (nextPage !== favoritesParams.page) {
    favoritesParams.page = nextPage
    fetchFavorites()
  }
}

const handleFavoriteFilter = () => {
  favoritesParams.page = 1
  fetchFavorites()
}

const fetchMembers = async () => {
  if (!canManage.value) return
  membersLoading.value = true
  try {
    const res = await getAdminUsers({ ...adminParams })
    const data = res?.data?.data || res?.data || {}
    members.value = Array.isArray(data.rows) ? data.rows : []
    membersTotal.value = Number(data.total) || members.value.length
  } catch (e) {
    console.error('获取用户列表失败', e)
    members.value = []
    membersTotal.value = 0
  } finally {
    membersLoading.value = false
  }
}

const handleAdminSearch = () => {
  adminParams.page = 1
  fetchMembers()
}

const changeAdminPage = (page) => {
  const maxPage = Math.max(1, adminPageCount.value)
  const nextPage = Math.min(Math.max(page, 1), maxPage)
  if (nextPage !== adminParams.page) {
    adminParams.page = nextPage
    fetchMembers()
  }
}

const getRoleLabel = (role) => getRoleDisplayName(role) || '未分配'
const getRoleColor = (role) => {
  const normalized = normalizeRoleCode(role)
  if (normalized === 'ROLE_ADMIN' || normalized === 'ROLE_TEACHER') return 'blue'
  if (normalized === 'ROLE_VISITOR') return 'muted'
  return 'gray'
}
const getStatusLabel = (status) => (status === 'banned' ? '已禁用' : '正常')
const getStatusColor = (status) => (status === 'banned' ? 'muted' : 'blue')

const formatRoleForApi = (role) => {
  const code = normalizeRoleCode(role)
  if (!code) return ''
  return code.toLowerCase().replace(/^role_/, '')
}

const updateMemberField = async (member, payload) => {
  if (!member?.id) return
  const prev = { role: member.role, status: member.status }
  memberUpdating[member.id] = true
  try {
    const request = {}
    if (payload.role !== undefined) {
      const normalizedRole = normalizeRoleCode(payload.role)
      member.role = normalizedRole
      request.role = formatRoleForApi(normalizedRole)
    }
    if (payload.status !== undefined) {
      member.status = payload.status
      request.status = payload.status
    }
    if (!Object.keys(request).length) return
    if (payload.status !== undefined) member.status = payload.status
    await updateAdminUser(member.id, request)
  } catch (e) {
    member.role = prev.role
    member.status = prev.status
    console.error('更新用户信息失败', e)
  } finally {
    memberUpdating[member.id] = false
  }
}

const handleRoleChange = (member, value) => {
  const current = normalizeRoleCode(member.role)
  if (!value || value === current) return
  updateMemberField(member, { role: value })
}

const handleStatusChange = (member, value) => {
  if (!value || value === member.status) return
  updateMemberField(member, { status: value })
}

watch(
  () => activeTab.value,
  (val) => {
    if (val === 'favorites') fetchFavorites()
    if (val === 'admin') fetchMembers()
  },
  { immediate: true }
)

onMounted(() => {
  fetchProfile()
})
</script>

<template>
  <div class="user-center">
    <main class="container content">
      <aside class="sidebar">
        <RouterLink class="back-card" :to="{ name: 'home' }">
          « 返回首页
        </RouterLink>
        <div class="card profile">
          <div class="avatar">
            <img :src="displayProfile.avatar" alt="avatar" />
          </div>
          <h2>{{ displayProfile.name }}</h2>
          <p class="role">{{ roleText }}</p>
          <p class="muted">{{ displayProfile.email }}</p>
        </div>

        <nav class="card nav">
          <button
            :class="['nav__item', { active: activeTab === 'profile' }]"
            @click="goTo('profile')"
          >
            个人信息
          </button>
          <button
            :class="['nav__item', { active: activeTab === 'favorites' }]"
            @click="goTo('favorites')"
          >
            我的藏书
          </button>
          <button
            v-if="canManage"
            :class="['nav__item', { active: activeTab === 'admin' }]"
            @click="goTo('admin')"
          >
            权限管理
          </button>
          <RouterLink class="nav__item" :to="{ name: 'contribute' }">
            内容贡献
          </RouterLink>
          <button class="nav__item logout" @click="handleLogout">
            退出登录
          </button>
        </nav>
      </aside>

      <section class="panel">
        <div v-show="activeTab === 'profile'" class="card">
          <div class="panel__title">
            <h2>编辑个人资料</h2>
          </div>
          <div v-if="profileLoading" class="muted">加载中...</div>
          <form v-else class="form-grid" @submit.prevent>
            <div class="form-control">
              <label>用户名</label>
              <input v-model="profileForm.username" type="text" placeholder="登录用户名" />
            </div>
            <div class="form-control">
              <label>姓名</label>
              <input v-model="profileForm.name" type="text" placeholder="姓名" />
            </div>
            <div class="form-control">
              <label>学术头衔 / 职位</label>
              <input v-model="profileForm.title" type="text" placeholder="头衔或职位" />
            </div>
            <div class="form-control full">
              <label>电子邮箱</label>
              <input
                v-model="profileForm.email"
                type="email"
                placeholder="email@domain.com"
              />
              <small>* 与账户关联的邮箱。</small>
            </div>
            <div class="form-control full">
              <label>个人简介</label>
              <textarea v-model="profileForm.bio" rows="4" placeholder="填写个人简介"></textarea>
            </div>
            <div class="actions">
              <button
                type="button"
                class="btn btn-primary"
                :disabled="profileSaving"
                @click="handleProfileSave"
              >
                {{ profileSaving ? '保存中...' : '保存修改' }}
              </button>
              <button type="button" class="btn ghost" :disabled="profileSaving" @click="handleProfileReset">
                重置
              </button>
            </div>
          </form>
        </div>

        <div v-show="activeTab === 'favorites'" class="card">
          <div class="panel__title favorites__title">
            <h2>我的收藏夹</h2>
            <div class="filters">
              <select v-model="favoritesParams.type" @change="handleFavoriteFilter">
                <option v-for="item in favoriteTypes" :key="item.value || 'all'" :value="item.value">
                  {{ item.label }}
                </option>
              </select>
            </div>
          </div>

          <div v-if="favoritesLoading" class="muted">加载中...</div>
          <div v-else-if="!favorites.length" class="empty-state">暂无收藏内容</div>
          <div v-else class="favorites">
            <article v-for="item in favorites" :key="item.id || item.title" class="favorite">
              <div class="favorite__cover" :class="{ 'has-cover': !!item.cover }">
                <template v-if="item.cover">
                  <img :src="item.cover" alt="" />
                </template>
                <template v-else>
                  <span>{{ item.type }}</span>
                </template>
              </div>
              <div class="favorite__body">
                <div class="favorite__head">
                  <h3>{{ item.title }}</h3>
                </div>
                <p class="muted">{{ item.meta }}</p>
                <RouterLink :to="item.link || item.to || '/'" class="link">查看 &rarr;</RouterLink>
              </div>
            </article>
          </div>
          <div v-if="favoritePageCount > 1" class="pagination">
            <button
              class="btn ghost small"
              :disabled="favoritesParams.page <= 1 || favoritesLoading"
              @click="changeFavoritesPage(favoritesParams.page - 1)"
            >
              上一页
            </button>
            <span class="muted">
              第 {{ favoritesParams.page }} / {{ favoritePageCount }} 页 · 共 {{ favoritesTotal }} 条
            </span>
            <button
              class="btn ghost small"
              :disabled="favoritesParams.page >= favoritePageCount || favoritesLoading"
              @click="changeFavoritesPage(favoritesParams.page + 1)"
            >
              下一页
            </button>
          </div>
        </div>

        <div v-show="activeTab === 'admin'" class="card">
          <template v-if="canManage">
            <div class="panel__title admin__title">
              <h2>用户权限管理</h2>
              <div class="search">
                <input
                  v-model="adminParams.keyword"
                  type="text"
                  placeholder="搜索用户名/邮箱..."
                  @keyup.enter="handleAdminSearch"
                />
                <button class="btn btn-primary small" :disabled="membersLoading" @click="handleAdminSearch">
                  搜索
                </button>
              </div>
            </div>

            <div class="table-wrap">
              <div v-if="membersLoading" class="muted">加载中...</div>
              <div v-else-if="!members.length" class="empty-state">暂无用户数据</div>
              <table v-else>
                <thead>
                  <tr>
                    <th>用户</th>
                    <th>当前身份</th>
                    <th>状态</th>
                    <th class="text-right">操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr
                    v-for="member in members"
                    :key="member.id || member.email"
                    :class="{ inactive: member.status === 'banned' }"
                  >
                    <td>
                      <div class="user-cell">
                        <div class="avatar-small" :data-color="getRoleColor(member.role)">
                          {{ member.name?.slice(0, 1) || '?' }}
                        </div>
                        <div>
                          <div class="strong">{{ member.name || member.username }}</div>
                          <div class="muted text-xs">{{ member.email }}</div>
                        </div>
                      </div>
                    </td>
                    <td>
                      <span class="badge" :data-color="getRoleColor(member.role)">
                        {{ getRoleLabel(member.role) }}
                      </span>
                    </td>
                    <td>
                      <span class="status" :data-color="getStatusColor(member.status)">
                        {{ getStatusLabel(member.status) }}
                      </span>
                    </td>
            <td class="text-right actions-col">
              <select
                :value="normalizeRoleCode(member.role)"
                :disabled="memberUpdating[member.id]"
                @change="handleRoleChange(member, $event.target.value)"
              >
                        <option value="">更改角色...</option>
                        <option v-for="item in roleOptions" :key="item.value" :value="item.value">
                          {{ item.label }}
                        </option>
                      </select>
                      <select
                        :value="member.status"
                        :disabled="memberUpdating[member.id]"
                        @change="handleStatusChange(member, $event.target.value)"
                      >
                        <option value="">更新状态...</option>
                        <option v-for="item in statusOptions" :key="item.value" :value="item.value">
                          {{ item.label }}
                        </option>
                      </select>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>

            <div v-if="adminPageCount > 1" class="pagination">
              <button
                class="btn ghost small"
                :disabled="adminParams.page <= 1 || membersLoading"
                @click="changeAdminPage(adminParams.page - 1)"
              >
                上一页
              </button>
              <span class="muted">
                第 {{ adminParams.page }} / {{ adminPageCount }} 页 · 共 {{ membersTotal }} 人
              </span>
              <button
                class="btn ghost small"
                :disabled="adminParams.page >= adminPageCount || membersLoading"
                @click="changeAdminPage(adminParams.page + 1)"
              >
                下一页
              </button>
            </div>
          </template>
          <div v-else class="empty-state">需要管理员角色才可查看该页面。</div>
        </div>
      </section>
    </main>
  </div>
</template>

<style scoped>
.user-center {
  background: #f9f9f7;
  min-height: 100vh;
  padding: 2rem 0 3rem;
}

.content {
  display: grid;
  grid-template-columns: 1fr;
  gap: 1.5rem;
  padding: 0 1rem;
}

@media (min-width: 1024px) {
  .content {
    grid-template-columns: 280px 1fr;
    align-items: start;
  }
}

.back-card {
  display: block;
  margin-bottom: 1rem;
  padding: 0.85rem 1rem;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  background: #f8fafc;
  color: #4b5563;
  font-weight: 700;
  box-shadow: 0 4px 10px rgba(0, 0, 0, 0.02);
}

.back-card:hover {
  background: #eef2f7;
  color: var(--stanford-red);
}

.card {
  background: #fff;
  border: 1px solid #e5e7eb;
  box-shadow: 0 4px 10px rgba(0, 0, 0, 0.03);
  border-radius: 6px;
  padding: 1.5rem;
}

.profile {
  text-align: center;
}

.avatar {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  overflow: hidden;
  margin: 0 auto 1rem;
  border: 2px solid #f3f4f6;
}

.avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.profile h2 {
  font-family: var(--font-serif);
  font-weight: 800;
  margin-bottom: 0.25rem;
}

.profile .role {
  color: var(--stanford-red);
  font-size: 0.8rem;
  font-weight: 700;
  letter-spacing: 0.08em;
  text-transform: uppercase;
}

.muted {
  color: #6b7280;
}

.nav {
  padding: 0;
  overflow: hidden;
}

.nav__item {
  width: 100%;
  text-align: left;
  padding: 0.9rem 1.25rem;
  border-bottom: 1px solid #f3f4f6;
  color: #4b5563;
  font-weight: 600;
  font-size: 0.95rem;
  background: transparent;
  display: block;
  transition: all 0.2s ease;
}

.nav__item:last-child {
  border-bottom: none;
}

.nav__item.active {
  background: #fff;
  color: var(--stanford-red);
  border-left: 4px solid var(--stanford-red);
  padding-left: calc(1.25rem - 4px);
  box-shadow: inset 0 -1px 0 #f3f4f6;
}

.nav__item:hover {
  background: #f9fafb;
}

.nav__item.logout {
  color: #b91c1c;
  font-weight: 700;
}

.nav__item.active.router-link-active {
  color: var(--stanford-red);
  border-left: 4px solid var(--stanford-red);
  padding-left: calc(1.25rem - 4px);
  background: #fff;
}

.panel .card {
  padding: 1.75rem;
}

.panel__title {
  border-bottom: 1px solid #f3f4f6;
  margin-bottom: 1rem;
  padding-bottom: 0.5rem;
}

.panel__title h2 {
  font-family: var(--font-serif);
  font-size: 1.4rem;
  font-weight: 800;
}

.favorites__title {
  display: flex;
  justify-content: space-between;
  gap: 1rem;
  align-items: center;
  flex-wrap: wrap;
}

.form-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 1.25rem;
}

.form-control {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.form-control.full {
  grid-column: 1 / -1;
}

.empty-state {
  padding: 1rem;
  border: 1px dashed #e5e7eb;
  background: #f9fafb;
  border-radius: 6px;
  text-align: center;
  color: #6b7280;
}

label {
  font-size: 0.85rem;
  color: #6b7280;
  font-weight: 700;
  letter-spacing: 0.05em;
}

input,
textarea,
select {
  border: 1px solid #d1d5db;
  border-radius: 4px;
  padding: 0.65rem 0.75rem;
  font-size: 0.95rem;
  font-family: inherit;
  background: #fff;
}

input:disabled {
  background: #f3f4f6;
  color: #6b7280;
}

textarea {
  resize: vertical;
  min-height: 120px;
  line-height: 1.5;
}

small {
  color: #9ca3af;
  font-size: 0.75rem;
}

.filters select {
  min-width: 180px;
}

.actions {
  display: flex;
  gap: 0.75rem;
  margin-top: 0.5rem;
}

.btn {
  padding: 0.6rem 1.25rem;
  border-radius: 4px;
  font-weight: 700;
  cursor: pointer;
  border: none;
  transition: all 0.2s ease;
}

.btn-primary {
  background: var(--stanford-red);
  color: #fff;
}

.btn-primary:hover {
  background: var(--stanford-red-dark);
}

.btn.ghost {
  background: #fff;
  border: 1px solid #d1d5db;
  color: #4b5563;
}

.btn.ghost:hover {
  background: #f9fafb;
}

.favorites {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(260px, 1fr));
  gap: 1rem;
}

.favorite {
  display: flex;
  gap: 1rem;
  border: 1px solid #e5e7eb;
  padding: 1rem;
  border-radius: 6px;
  transition: box-shadow 0.2s ease, transform 0.2s ease;
}

.favorite:hover {
  box-shadow: 0 10px 20px rgba(0, 0, 0, 0.05);
  transform: translateY(-2px);
}

.favorite__cover {
  width: 64px;
  height: 64px;
  display: grid;
  place-items: center;
  background: #fef2f2;
  color: var(--stanford-red);
  font-weight: 800;
  border-radius: 4px;
  border: 1px solid #fde8e8;
  overflow: hidden;
}

.favorite__cover.has-cover {
  background: #f3f4f6;
  border-color: #e5e7eb;
}

.favorite__cover img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.favorite__body {
  flex: 1;
}

.favorite__head {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 0.5rem;
}

.favorite h3 {
  font-family: var(--font-serif);
  font-weight: 800;
  color: #111827;
  font-size: 1.05rem;
}

.remove {
  color: #9ca3af;
  cursor: pointer;
}

.link {
  display: inline-block;
  margin-top: 0.35rem;
  color: var(--stanford-red);
  font-weight: 700;
  font-size: 0.9rem;
}

.admin__title {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 1rem;
}

.search {
  display: flex;
  gap: 0.5rem;
  align-items: center;
}

.search input {
  min-width: 220px;
}

.btn.small {
  padding: 0.45rem 0.9rem;
  font-size: 0.9rem;
}

.table-wrap {
  width: 100%;
  overflow-x: auto;
}

table {
  width: 100%;
  border-collapse: collapse;
  margin-top: 1rem;
}

th,
td {
  padding: 0.9rem 0.75rem;
  text-align: left;
  border-bottom: 1px solid #f3f4f6;
}

th {
  font-size: 0.75rem;
  letter-spacing: 0.08em;
  text-transform: uppercase;
  color: #6b7280;
}

.user-cell {
  display: flex;
  align-items: center;
  gap: 0.6rem;
}

.avatar-small {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  display: grid;
  place-items: center;
  font-weight: 800;
  color: #fff;
}

.avatar-small[data-color='blue'] {
  background: #dbeafe;
  color: #1d4ed8;
}

.avatar-small[data-color='gray'] {
  background: #e5e7eb;
  color: #374151;
}

.avatar-small[data-color='muted'] {
  background: #e5e7eb;
  color: #9ca3af;
}

.actions-col {
  display: flex;
  justify-content: flex-end;
  gap: 0.6rem;
  flex-wrap: wrap;
}

.badge {
  display: inline-flex;
  align-items: center;
  padding: 0.25rem 0.6rem;
  border-radius: 999px;
  font-weight: 700;
  font-size: 0.8rem;
}

.badge[data-color='blue'] {
  background: #dbeafe;
  color: #1d4ed8;
}

.badge[data-color='gray'] {
  background: #e5e7eb;
  color: #374151;
}

.badge[data-color='muted'] {
  background: #f3f4f6;
  color: #9ca3af;
}

.status {
  font-weight: 800;
  font-size: 0.85rem;
}

.status[data-color='blue'] {
  color: #16a34a;
}

.status[data-color='gray'] {
  color: #16a34a;
}

.status[data-color='muted'] {
  color: #ef4444;
}

.text-right {
  text-align: right;
}

.text-xs {
  font-size: 0.8rem;
}

tr.inactive td {
  color: #9ca3af;
}

.pagination {
  display: flex;
  align-items: center;
  gap: 0.75rem;
  margin-top: 1rem;
  flex-wrap: wrap;
}
</style>
