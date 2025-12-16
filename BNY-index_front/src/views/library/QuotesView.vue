<script setup>
import { reactive, watch } from 'vue'
import { RouterLink, useRoute, useRouter } from 'vue-router'
import QuotesBanner from '@/components/library/quotes/QuotesBanner.vue'
import QuotesSidebar from '@/components/library/quotes/QuotesSidebar.vue'
import QuotesList from '@/components/library/quotes/QuotesList.vue'

const route = useRoute()
const router = useRouter()

const queryParams = reactive({
  keyword: '',
  imagery: '',
  sentiment: '',
  season: '',
  page: 1,
  size: 9
})

const syncFromRoute = () => {
  const q = route.query || {}
  queryParams.keyword = q.keyword || ''
  queryParams.imagery = q.imagery || ''
  queryParams.sentiment = q.sentiment || ''
  queryParams.season = q.season || ''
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
  queryParams.season = filters.season
  queryParams.imagery = filters.imagery
  queryParams.sentiment = filters.sentiment
  queryParams.keyword = filters.keyword
  queryParams.page = 1
}
</script>

<template>
  <div class="quotes-page">
    <QuotesBanner />

    <main class="quotes-main">
      <nav class="quotes-breadcrumb">
        <RouterLink to="/">首页</RouterLink>
        <span>/</span>
        <RouterLink to="/library">诗文数据库</RouterLink>
        <span>/</span>
        <span class="current">名句典藏</span>
      </nav>
      <div class="quotes-grid">
        <aside class="quotes-sidebar-wrap">
          <QuotesSidebar @change="handleFilterChange" />
        </aside>

        <section class="quotes-content">
          <QuotesList :params="queryParams" />
        </section>
      </div>
    </main>
  </div>
</template>

<style scoped>
.quotes-page { background: #f9f9f7; }

.quotes-main {
  max-width: 1380px;
  margin: 0 auto;
  padding: 3rem 1rem 4rem;
}

.quotes-breadcrumb {
  display: flex;
  align-items: center;
  gap: 0.45rem;
  font-size: 0.9rem;
  color: #6b7280;
  margin-bottom: 1rem;
}
.quotes-breadcrumb a { color: #6b7280; text-decoration: none; }
.quotes-breadcrumb a:hover { color: var(--stanford-red); }
.quotes-breadcrumb .current { color: var(--stanford-black); font-weight: 800; }

.quotes-grid {
  display: grid;
  grid-template-columns: 1fr;
  gap: 2.5rem;
}

.quotes-sidebar-wrap { position: relative; }
.quotes-content { min-width: 0; }

@media (min-width: 1024px) {
  .quotes-main { padding: 3.5rem 1rem 5rem; }
  .quotes-grid {
    grid-template-columns: 320px 1fr;
    gap: 2rem;
  }
  .quotes-sidebar-wrap {
    position: sticky;
    top: 5.5rem;
    align-self: start;
  }
}
</style>
