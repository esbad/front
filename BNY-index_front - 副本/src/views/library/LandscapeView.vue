<script setup>
import { reactive, watch } from 'vue'
import { RouterLink, useRoute, useRouter } from 'vue-router'
import LandscapeBanner from '@/components/library/landscape/LandscapeBanner.vue'
import LandscapeSidebar from '@/components/library/landscape/LandscapeSidebar.vue'
import LandscapeList from '@/components/library/landscape/LandscapeList.vue'

const route = useRoute()
const router = useRouter()

const queryParams = reactive({
  keyword: '',
  city: '',
  county: '',
  time: '',
  page: 1,
  size: 6
})

const syncFromRoute = () => {
  const q = route.query || {}
  queryParams.keyword = q.keyword || ''
  queryParams.city = q.city || ''
  queryParams.county = q.county || ''
  queryParams.time = q.time || ''
  const page = Number(q.page)
  const size = Number(q.size)
  queryParams.page = Number.isFinite(page) && page > 0 ? page : 1
  queryParams.size = Number.isFinite(size) && size > 0 ? size : 6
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
  queryParams.city = filters.city
  queryParams.county = filters.county
  queryParams.time = filters.time
  queryParams.page = 1
}
</script>

<template>
  <div class="landscape-page">
    <LandscapeBanner />

    <main class="landscape-main">
      <div class="landscape-grid">
        <aside class="landscape-sidebar-wrap">
          <RouterLink to="/" class="landscape-back">
            <span class="double-arrow">«</span>
             返回首页
          </RouterLink>
          <LandscapeSidebar @change="handleFilterChange" />
        </aside>

        <section class="landscape-content">
          <LandscapeList :params="queryParams" />
        </section>
      </div>
    </main>
  </div>
</template>

<style scoped>
.landscape-page {
  background: #f8fafc;
}

.landscape-main {
  max-width: 1380px;
  margin: 0 auto;
  padding: 3rem 1rem 4rem;
}

.landscape-grid {
  display: grid;
  grid-template-columns: 1fr;
  gap: 2.5rem;
}

.landscape-sidebar-wrap {
  position: relative;
}

.landscape-content {
  min-width: 0;
}

.landscape-back {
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

.landscape-back:hover {
  color: var(--stanford-black);
  border-color: #d1d5db;
  background: #e5e7eb;
}

.double-arrow {
  font-size: 0.9rem;
  line-height: 1;
}

@media (min-width: 1024px) {
  .landscape-main {
    padding: 3.5rem 1rem 5rem;
  }

  .landscape-grid {
    grid-template-columns: 320px 1fr;
    gap: 2rem;
  }

  .landscape-sidebar-wrap {
    position: sticky;
    top: 5.5rem;
    align-self: start;
  }
}
</style>
