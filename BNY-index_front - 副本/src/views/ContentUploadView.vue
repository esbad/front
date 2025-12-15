<script setup>
import { computed, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user.js'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()


const ROLE_ALIAS_MAP = {
  admin: 'ROLE_ADMIN',
  teacher: 'ROLE_TEACHER',
  auditor: 'ROLE_AUDITOR',
  editor: 'ROLE_EDITOR',
  user: 'ROLE_USER',
  guest: 'ROLE_VISITOR',
  visitor: 'ROLE_VISITOR'
}

const normalizeRoleCode = (role) => {
  if (!role) return ''
  if (Array.isArray(role)) return normalizeRoleCode(role[0])
  if (typeof role === 'string') {
    const raw = role.trim()
    if (!raw) return ''
    const alias = ROLE_ALIAS_MAP[raw.toLowerCase()]
    if (alias) return alias
    return raw.toUpperCase()
  }
  const fromObj = role.roleName || role.role_name || role.name || role.code || role.id || ''
  return normalizeRoleCode(fromObj)
}

const normalizedRoles = computed(() => {
  const info = userStore.userInfo || {}
  const roles = info.roles || info.roleList || info.role_list || []
  return Array.isArray(roles) ? roles.map((r) => normalizeRoleCode(r)).filter(Boolean) : []
})

const canManage = computed(() =>
  normalizedRoles.value.some((role) => role === 'ROLE_ADMIN' || role === 'ROLE_TEACHER')
)

const profile = computed(() => {
  if (Object.keys(userStore.userInfo || {}).length) {
    return {
      name: userStore.userInfo.username || userStore.userInfo.name || '用户',
      title: userStore.userInfo.title || '研究者',
      email: userStore.userInfo.email || 'unknown@domain.com',
      avatar: userStore.userInfo.avatar
    }
  }
  return {
    name: '赵子龙',
    title: '超级管理员 (Admin)',
    email: 'zhao.z@stanford.edu',
    avatar: 'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?q=80&w=320&auto=format&fit=crop'
  }
})

const types = [
  { key: 'poem', label: '诗文', icon: '📜' },
  { key: 'poet', label: '诗人', icon: '👨‍🎓' },
  { key: 'quote', label: '名句', icon: '💬' },
  { key: 'landscape', label: '风景名胜', icon: '🏔️' },
  { key: 'classic', label: '典籍', icon: '📚' }
]
const selectedType = ref('poem')

const form = ref({
  title: '',
  dynasty: '唐代',
  content: '',
  authorQuery: '',
  background: '',
  notes: '',
  placeName: '',
  placeCity: '',
  lng: '',
  lat: '',
  alt: '',
  placeDesc: ''
})

const submitting = ref(false)
const showNewPlace = ref(false)

const handleSubmit = async () => {
  submitting.value = true
  // 模拟提交流程
  setTimeout(() => {
    submitting.value = false
    alert('已提交审核（示例，无真实提交）')
  }, 600)
}

const navClass = (name) => ['nav__item', { active: route.name === name }]
</script>

<template>
  <div class="upload-page">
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
          <p class="role">{{ profile.title }}</p>
          <p class="muted">{{ profile.email }}</p>
        </div>

        <nav class="card nav">
          <RouterLink :to="{ name: 'user-center', query: { tab: 'profile' } }" :class="navClass('user-center')">
            个人信息
          </RouterLink>
          <RouterLink :to="{ name: 'user-center', query: { tab: 'favorites' } }" class="nav__item">
            我的藏书
          </RouterLink>
          <RouterLink
            v-if="canManage"
            :to="{ name: 'user-center', query: { tab: 'admin' } }"
            class="nav__item"
          >
            权限管理
          </RouterLink>
          <RouterLink :to="{ name: 'contribute' }" :class="navClass('contribute')">
            内容贡献
          </RouterLink>
          <button class="nav__item logout" @click="router.push({ name: 'home' })">
            返回首页
          </button>
        </nav>
      </aside>

      <section class="panel">
        <div class="card">
          <h2 class="panel__title">贡献新内容</h2>
          <p class="muted mb-6">请选择要上传的内容类型，并完善相关档案信息（示例页面，无真实提交）。</p>

          <div class="type-grid">
            <button
              v-for="item in types"
              :key="item.key"
              :class="['type-card', { selected: selectedType === item.key }]"
              type="button"
              @click="selectedType = item.key"
            >
              <span class="icon">{{ item.icon }}</span>
              <span class="label">{{ item.label }}</span>
            </button>
          </div>

          <form class="form" @submit.prevent="handleSubmit">
            <div class="form-block">
              <h3 class="block-title">基础信息</h3>
              <div class="grid two">
                <div class="form-control">
                  <label>标题 <span class="required">*</span></label>
                  <input v-model="form.title" type="text" placeholder="如：梦游天姥吟留别" required />
                </div>
                <div class="form-control">
                  <label>所属朝代 <span class="required">*</span></label>
                  <select v-model="form.dynasty">
                    <option>唐代</option>
                    <option>宋代</option>
                    <option>明代</option>
                    <option>清代</option>
                  </select>
                </div>
              </div>
            </div>

            <div class="form-block muted-block">
              <div class="block-head">
                <label>关联作者 <span class="required">*</span></label>
                <div class="btn-group">
                  <button type="button" class="btn primary">检索现有</button>
                  <button type="button" class="btn ghost">新增诗人</button>
                </div>
              </div>
              <div class="search-input">
                <span class="search-icon">🔍</span>
                <input v-model="form.authorQuery" type="text" placeholder="输入诗人姓名检索，如：李白" />
              </div>
            </div>

            <div class="form-block">
              <label>正文内容 <span class="required">*</span></label>
              <textarea v-model="form.content" rows="5" placeholder="请输入诗文正文..." required />
            </div>

            <div class="form-block muted-block">
              <div class="block-head">
                <label>关联地点 / 风景名胜</label>
                <div class="btn-group">
                  <button type="button" class="btn ghost">检索现有</button>
                  <button type="button" class="btn dark" @click.prevent="showNewPlace = !showNewPlace">
                    {{ showNewPlace ? '收起' : '新增地点' }}
                  </button>
                </div>
              </div>

              <div v-if="showNewPlace" class="nested-form">
                <div class="grid two">
                  <input v-model="form.placeName" type="text" placeholder="景点名称 (如: 剡溪)" />
                  <input v-model="form.placeCity" type="text" placeholder="所属市县 (如: 绍兴·嵊州)" />
                </div>
                <div class="grid three">
                  <input v-model="form.lng" type="text" placeholder="经度" />
                  <input v-model="form.lat" type="text" placeholder="纬度" />
                  <input v-model="form.alt" type="text" placeholder="海拔" />
                </div>
                <textarea v-model="form.placeDesc" rows="3" placeholder="景观概况描述..." />
              </div>
            </div>

            <div class="form-block">
              <h3 class="block-title">辅助研究资料</h3>
              <div class="grid one">
                <div class="form-control">
                  <label>注释 (Notes)</label>
                  <textarea v-model="form.notes" rows="3" placeholder="[1] 词语: 解释..." />
                </div>
                <div class="form-control">
                  <label>写作背景 (Background)</label>
                  <textarea v-model="form.background" rows="3" />
                </div>
              </div>
            </div>

            <div class="form-actions">
              <button type="button" class="btn ghost" @click="router.push({ name: 'user-center' })">取消</button>
              <button type="submit" class="btn primary" :disabled="submitting">
                {{ submitting ? '提交中...' : '提交审核' }}
              </button>
            </div>
          </form>
        </div>
      </section>
    </main>
  </div>
</template>

<style scoped>
.upload-page {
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

.card {
  background: #fff;
  border: 1px solid #e5e7eb;
  box-shadow: 0 4px 10px rgba(0, 0, 0, 0.03);
  border-radius: 6px;
  padding: 1.5rem;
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

.role {
  color: var(--stanford-red);
  font-size: 0.85rem;
  font-weight: 700;
  letter-spacing: 0.05em;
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
  display: block;
  transition: all 0.2s ease;
}

.nav__item:last-child {
  border-bottom: none;
}

.nav__item.active {
  color: var(--stanford-red);
  border-left: 4px solid var(--stanford-red);
  padding-left: calc(1.25rem - 4px);
  background: #fff;
}

.nav__item:hover {
  background: #f9fafb;
}

.nav__item.logout {
  color: #b91c1c;
  font-weight: 700;
}

.panel .card {
  padding: 1.75rem;
}

.panel__title {
  font-family: var(--font-serif);
  font-weight: 800;
  font-size: 1.5rem;
  margin-bottom: 0.4rem;
}

.mb-6 {
  margin-bottom: 1.5rem;
}

.type-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(120px, 1fr));
  gap: 0.75rem;
  margin-bottom: 1.5rem;
}

.type-card {
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  background: #fff;
  padding: 0.75rem;
  text-align: center;
  cursor: pointer;
  transition: all 0.2s ease;
}

.type-card:hover {
  border-color: var(--stanford-red);
  transform: translateY(-2px);
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.type-card.selected {
  background: var(--stanford-red);
  color: #fff;
  border-color: var(--stanford-red);
}

.type-card .icon {
  display: block;
  font-size: 1.2rem;
}

.type-card .label {
  font-weight: 700;
  font-size: 0.9rem;
}

.form {
  display: flex;
  flex-direction: column;
  gap: 1.25rem;
}

.form-block {
  display: flex;
  flex-direction: column;
  gap: 0.75rem;
}

.block-title {
  font-size: 0.85rem;
  letter-spacing: 0.05em;
  text-transform: uppercase;
  color: #9ca3af;
  border-bottom: 1px solid #f3f4f6;
  padding-bottom: 0.4rem;
}

.form-control {
  display: flex;
  flex-direction: column;
  gap: 0.4rem;
}

label {
  font-size: 0.9rem;
  color: #374151;
  font-weight: 700;
}

.required {
  color: #dc2626;
}

input,
select,
textarea {
  border: 1px solid #d1d5db;
  border-radius: 4px;
  padding: 0.65rem 0.75rem;
  font-size: 0.95rem;
  font-family: inherit;
  background: #fff;
}

textarea {
  resize: vertical;
  line-height: 1.5;
}

.grid {
  display: grid;
  gap: 1rem;
}

.grid.one {
  grid-template-columns: 1fr;
}

.grid.two {
  grid-template-columns: repeat(2, minmax(0, 1fr));
}

.grid.three {
  grid-template-columns: repeat(3, minmax(0, 1fr));
}

@media (max-width: 768px) {
  .grid.two,
  .grid.three {
    grid-template-columns: 1fr;
  }
}

.muted-block {
  background: #f8fafc;
  border: 1px dashed #cbd5e1;
  padding: 1.25rem;
  border-radius: 6px;
}

.block-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 1rem;
}

.btn-group {
  display: inline-flex;
  border: 1px solid #d1d5db;
  border-radius: 4px;
  overflow: hidden;
}

.btn {
  padding: 0.45rem 0.95rem;
  border: none;
  cursor: pointer;
  font-weight: 700;
  font-size: 0.9rem;
  transition: all 0.2s ease;
}

.btn.primary {
  background: var(--stanford-red);
  color: #fff;
}

.btn.ghost {
  background: #fff;
  color: #4b5563;
}

.btn.dark {
  background: #2e2d29;
  color: #fff;
}

.btn:hover:not(:disabled) {
  opacity: 0.9;
}

.btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.search-input {
  position: relative;
}

.search-icon {
  position: absolute;
  left: 0.75rem;
  top: 50%;
  transform: translateY(-50%);
  font-size: 0.85rem;
  color: #9ca3af;
}

.search-input input {
  padding-left: 2.25rem;
}

.nested-form {
  display: flex;
  flex-direction: column;
  gap: 0.9rem;
  animation: slideDown 0.3s ease-out;
}

@keyframes slideDown {
  from {
    opacity: 0;
    transform: translateY(-10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  gap: 0.75rem;
  border-top: 1px solid #f3f4f6;
  padding-top: 1rem;
}
</style>
