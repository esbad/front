<script setup>
import { reactive, watch } from 'vue'
import { RouterLink, useRoute, useRouter } from 'vue-router'
import ClassicsBanner from '@/components/library/classics/ClassicsBanner.vue'
import ClassicsSidebar from '@/components/library/classics/ClassicsSidebar.vue'
import ClassicsList from '@/components/library/classics/ClassicsList.vue'

const route = useRoute()
const router = useRouter()

const queryParams = reactive({
  keyword: '',
  type: '',
  page: 1,
  size: 9
})

const syncFromRoute = () => {
  const q = route.query || {}
  queryParams.keyword = q.keyword || ''
  queryParams.type = q.type || ''
  const page = Number(q.page)
  const size = Number(q.size)
  queryParams.page = Number.isFinite(page) && page > 0 ? page : 1
  queryParams.size = Number.isFinite(size) && size > 0 ? size : 9
}

syncFromRoute()

watch(
  () => route.query,
  () => syncFromRoute(),
  { deep: true }
)

watch(
  () => ({ ...queryParams }),
  (val) => {
    const cleaned = Object.entries(val).reduce((acc, [key, value]) => {
      if (value === '' || value === null || value === undefined) return acc
      acc[key] = String(value)
      return acc
    }, {})

    if (JSON.stringify(cleaned) !== JSON.stringify(route.query || {})) {
      router.replace({ query: cleaned })
    }
  },
  { deep: true }
)

const handleFilterChange = (filters) => {
  queryParams.type = filters.type
  queryParams.page = 1
}
</script>

<template>
  <div class="classics-page">
    <ClassicsBanner />

    <main class="classics-main">
      <nav class="classics-breadcrumb">
        <RouterLink to="/">首页</RouterLink>
        <span>/</span>
        <RouterLink to="/library">诗文数据库</RouterLink>
        <span>/</span>
        <span class="current">典籍典藏</span>
      </nav>
      <div class="classics-grid">
        <aside class="classics-sidebar-wrap">
          <ClassicsSidebar @change="handleFilterChange" />
        </aside>

        <section class="classics-content">
          <ClassicsList :params="queryParams" />
        </section>
      </div>
    </main>
  </div>
</template>

<style scoped>
.classics-page {
  background: #f8fafc;
}

.classics-main {
  max-width: 1380px;
  margin: 0 auto;
  padding: 3rem 1rem 4rem;
}

.classics-breadcrumb {
  display: flex;
  align-items: center;
  gap: 0.45rem;
  font-size: 0.9rem;
  color: #6b7280;
  margin-bottom: 1rem;
}
.classics-breadcrumb a { color: #6b7280; text-decoration: none; }
.classics-breadcrumb a:hover { color: var(--stanford-red); }
.classics-breadcrumb .current { color: var(--stanford-black); font-weight: 800; }

.classics-grid {
  display: grid;
  grid-template-columns: 1fr;
  gap: 2.5rem;
}

.classics-sidebar-wrap {
  position: relative;
}

.classics-content {
  min-width: 0;
}

@media (min-width: 1024px) {
  .classics-main {
    padding: 3.5rem 1rem 5rem;
  }

  .classics-grid {
    grid-template-columns: 320px 1fr;
    gap: 2rem;
  }

  .classics-sidebar-wrap {
    position: sticky;
    top: 5.5rem;
    align-self: start;
  }
}
</style>
