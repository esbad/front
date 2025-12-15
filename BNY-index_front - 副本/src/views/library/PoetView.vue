<script setup>
import { reactive, watch } from 'vue'
import { RouterLink, useRoute, useRouter } from 'vue-router'
import PoetBanner from '@/components/library/poet/PoetBanner.vue'
import PoetSidebar from '@/components/library/poet/PoetSidebar.vue'
import PoetList from '@/components/library/poet/PoetList.vue'

const route = useRoute()
const router = useRouter()

const queryParams = reactive({
  keyword: '',
  dynasty: '',
  letter: '',
  page: 1,
  size: 9
})

const syncFromRoute = () => {
  const q = route.query || {}
  queryParams.keyword = q.keyword || ''
  queryParams.dynasty = q.dynasty || ''
  queryParams.letter = q.letter || ''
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

const handleFilterChange = (newFilters) => {
  queryParams.dynasty = newFilters.dynasty
  queryParams.letter = newFilters.letter
  queryParams.page = 1
}
</script>

<template>
  <div class="poet-page">
    <PoetBanner />

    <main class="poet-main">
      <div class="poet-grid">
        <aside class="poet-sidebar-wrap">
          <RouterLink to="/" class="poet-back">
            <span class="double-arrow">«</span>
            返回首页
          </RouterLink>
          <PoetSidebar @change="handleFilterChange" />
        </aside>

        <section class="poet-content">
          <PoetList :params="queryParams" />
        </section>
      </div>
    </main>
  </div>
</template>

<style scoped>
.poet-page {
  background: #f8fafc;
}

.poet-main {
  max-width: 1380px;
  margin: 0 auto;
  padding: 3rem 1rem 4rem;
}

.poet-grid {
  display: grid;
  grid-template-columns: 1fr;
  gap: 2.5rem;
}

.poet-sidebar-wrap {
  position: relative;
}

.poet-content {
  min-width: 0;
}

.poet-back {
  display: inline-flex;
  align-items: center;
  gap: 0.4rem;
  width: 100%;
  box-sizing: border-box;
  justify-content: flex-start;
  margin-bottom: 0.9rem;
  padding: 0.55rem 0.9rem;
  border-radius: 8px;
  color: #9ca3af;
  background: #f3f4f6;
  border: 1px solid #e5e7eb;
  font-weight: 700;
  transition: all 0.18s ease;
}

.poet-back:hover {
  color: var(--stanford-black);
  border-color: #d1d5db;
  background: #e5e7eb;
}

.double-arrow {
  font-size: 0.9rem;
  line-height: 1;
}

@media (min-width: 1024px) {
  .poet-main {
    padding: 3.5rem 1rem 5rem;
  }

  .poet-grid {
    grid-template-columns: 320px 1fr;
    gap: 2rem;
  }

  .poet-sidebar-wrap {
    position: sticky;
    top: 5.5rem;
    align-self: start;
  }
}
</style>