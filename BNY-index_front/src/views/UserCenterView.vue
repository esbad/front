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

const activeTab = ref(route.query.tab || 'profile')

const profile = computed(() => {
  if (Object.keys(userStore.userInfo || {}).length) {
    return {
      name: userStore.userInfo.username || userStore.userInfo.name || '用户',
      title: userStore.userInfo.title || '研究者',
      email: userStore.userInfo.email || 'unknown@domain.com',
      bio: userStore.userInfo.bio || '这里是您的个人简介，占位文案。',
      avatar: userStore.userInfo.avatar
    }
  }
  // 未登录占位数据
  return {
    name: '赵子龙',
    title: '博士候选人',
    email: 'zhao.z@stanford.edu',
    bio: '主要负责唐代驿道系统的考证与路径算法优化。对数字人文与历史地理交叉领域有浓厚兴趣。',
    avatar: 'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?q=80&w=320&auto=format&fit=crop'
  }
})

const favorites = ref([])
const favoritesLoading = ref(false)
const favoritesParams = reactive({
  page: 1,
  size: 20,
  type: ''
})

const members = ref([])
const membersLoading = ref(false)
const adminParams = reactive({
  page: 1,
  size: 20,
  keyword: ''
})

const goTo = (tab) => {
  activeTab.value = tab
  router.replace({ name: 'user-center', query: { tab } })
}

const handleLogout = () => {
  logoutUser().finally(() => {
    userStore.logout()
    router.push('/')
  })
}

watch(
  () => route.query.tab,
  (val) => {
    if (val) activeTab.value = val
  }
)

const fetchProfile = async () => {
  try {
    const res = await getCurrentUser()
    const data = res?.data?.data || res?.data
    if (data) {
      userStore.setLoginState(userStore.token, data)
    }
  } catch (e) {
    console.error('获取用户信息失败', e)
  }
}

const fetchFavorites = async () => {
  favoritesLoading.value = true
  try {
    const res = await getUserFavorites({ ...favoritesParams })
    const data = res?.data?.data || res?.data || {}
    favorites.value = Array.isArray(data.rows) ? data.rows : []
  } catch (e) {
    console.error('获取收藏失败', e)
    favorites.value = []
  } finally {
    favoritesLoading.value = false
  }
}

const fetchMembers = async () => {
  membersLoading.value = true
  try {
    const res = await getAdminUsers({ ...adminParams })
    const data = res?.data?.data || res?.data || {}
    members.value = Array.isArray(data.rows) ? data.rows : []
  } catch (e) {
    console.error('获取用户列表失败', e)
    members.value = []
  } finally {
    membersLoading.value = false
  }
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
            <img :src="profile.avatar" alt="avatar" />
          </div>
          <h2>{{ profile.name }}</h2>
          <p class="role">超级管理员 (Admin)</p>
          <p class="muted">{{ profile.email }}</p>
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
          <form class="form-grid">
            <div class="form-control">
              <label>姓名</label>
              <input type="text" :value="profile.name" readonly />
            </div>
            <div class="form-control">
              <label>学术头衔 / 职位</label>
              <input type="text" :value="profile.title" />
            </div>
            <div class="form-control full">
              <label>电子邮箱</label>
              <input type="email" :value="profile.email" disabled />
              <small>* 邮箱即账号，不可修改</small>
            </div>
            <div class="form-control full">
              <label>个人简介</label>
              <textarea rows="4">{{ profile.bio }}</textarea>
            </div>
            <div class="actions">
              <button type="button" class="btn btn-primary">保存修改</button>
              <button type="button" class="btn ghost">重置</button>
            </div>
          </form>
        </div>

        <div v-show="activeTab === 'favorites'" class="card">
          <div class="panel__title">
            <h2>我的收藏夹</h2>
          </div>
          <div class="favorites">
            <article v-for="item in favorites" :key="item.title" class="favorite">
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
                  <button class="remove" title="取消收藏">✕</button>
                </div>
                <p class="muted">{{ item.meta }}</p>
                <RouterLink :to="item.to" class="link">查看 &rarr;</RouterLink>
              </div>
            </article>
          </div>
        </div>

        <div v-show="activeTab === 'admin'" class="card">
          <div class="panel__title admin__title">
            <h2>用户权限管理</h2>
            <div class="search">
              <input type="text" placeholder="搜索用户..." />
              <button class="btn btn-primary small">搜索</button>
            </div>
          </div>

          <div class="table-wrap">
            <table>
              <thead>
                <tr>
                  <th>用户</th>
                  <th>当前身份</th>
                  <th>状态</th>
                  <th class="text-right">操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="member in members" :key="member.email" :class="{ inactive: member.color === 'muted' }">
                  <td>
                    <div class="user-cell">
                      <div class="avatar-small" :data-color="member.color">{{ member.name.slice(0, 1) }}</div>
                      <div>
                        <div class="strong">{{ member.name }}</div>
                        <div class="muted text-xs">{{ member.email }}</div>
                      </div>
                    </div>
                  </td>
                  <td>
                    <span class="badge" :data-color="member.color">{{ member.badge }}</span>
                  </td>
                  <td>
                    <span class="status" :data-color="member.color">{{ member.status }}</span>
                  </td>
                  <td class="text-right">
                    <select>
                      <option>更改权限...</option>
                      <option>设为管理员</option>
                      <option>设为访客</option>
                      <option>禁用账号</option>
                    </select>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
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
</style>
