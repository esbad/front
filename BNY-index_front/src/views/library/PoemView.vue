<script setup>
import { reactive, watch } from 'vue'
import { RouterLink, useRoute, useRouter } from 'vue-router'
import PoemBanner from '@/components/library/poem/PoemBanner.vue'
import PoemSidebar from '@/components/library/poem/PoemSidebar.vue'
import PoemList from '@/components/library/poem/PoemList.vue'

const route = useRoute()
const router = useRouter()

const queryParams = reactive({
  keyword: '',
  dynasty: '',
  categoryId: null,
  sort: '',
  poetId: '',
  page: 1,
  size: 5
})

const syncFromRoute = () => {
  const q = route.query || {}
  queryParams.keyword = q.keyword || ''
  queryParams.dynasty = q.dynasty || ''
  queryParams.categoryId = q.categoryId ? Number(q.categoryId) : null
  queryParams.sort = q.sort || ''
  queryParams.poetId = q.poetId || q.authorName || ''
  const page = Number(q.page)
  const size = Number(q.size)
  queryParams.page = Number.isFinite(page) && page > 0 ? page : 1
  queryParams.size = Number.isFinite(size) && size > 0 ? size : 5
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

const handleFilterChange = (newFilters) => {
  queryParams.dynasty = newFilters.dynasty
  queryParams.categoryId = newFilters.categoryId
  queryParams.page = 1
}
</script>

<template>
  <div class="poem-page">
    <PoemBanner />

    <main class="poem-main">
      <nav class="poem-breadcrumb">
        <RouterLink to="/">首页</RouterLink>
        <span>/</span>
        <RouterLink to="/library">诗文数据库</RouterLink>
        <span>/</span>
        <span class="current">诗文典藏</span>
      </nav>
      <div class="poem-grid">
        <aside class="poem-sidebar-wrap">
          <PoemSidebar @change="handleFilterChange" />
        </aside>

        <section class="poem-content">
          <PoemList :params="queryParams" />
        </section>
      </div>
    </main>
  </div>
</template>

<style scoped>
.poem-page {
  background: #f8fafc;
}

.poem-main {
  max-width: 1380px;
  margin: 0 auto;
  padding: 3rem 1rem 4rem;
}

.poem-breadcrumb {
  display: flex;
  align-items: center;
  gap: 0.45rem;
  font-size: 0.9rem;
  color: #6b7280;
  margin-bottom: 1rem;
}
.poem-breadcrumb a { color: #6b7280; text-decoration: none; }
.poem-breadcrumb a:hover { color: var(--stanford-red); }
.poem-breadcrumb .current { color: var(--stanford-black); font-weight: 800; }

.poem-grid {
  display: grid;
  grid-template-columns: 1fr;
  gap: 2.5rem;
}

.poem-sidebar-wrap {
  position: relative;
}

.poem-content {
  min-width: 0;
}

@media (min-width: 1024px) {
  .poem-main {
    padding: 3.5rem 1rem 5rem;
  }

  .poem-grid {
    grid-template-columns: 320px 1fr;
    gap: 2rem;
  }

  .poem-sidebar-wrap {
    position: sticky;
    top: 5.5rem;
    align-self: start;
  }
}
</style>
