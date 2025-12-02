<script setup>
import { reactive, watch } from 'vue'
import { useRoute } from 'vue-router'
import PoemBanner from '@/components/poem/PoemBanner.vue'
import PoemSidebar from '@/components/poem/PoemSidebar.vue'
import PoemList from '@/components/poem/PoemList.vue'

const route = useRoute()

const queryParams = reactive({
  keyword: '',
  dynasty: '',
  categoryId: null,
  sort: '',
  authorId: '',
  page: 1,
  size: 20
})

const syncFromRoute = () => {
  const q = route.query || {}
  queryParams.keyword = q.keyword || ''
  queryParams.dynasty = q.dynasty || ''
  queryParams.categoryId = q.categoryId ? Number(q.categoryId) : null
  queryParams.sort = q.sort || ''
  queryParams.authorId = q.authorId || q.author || ''
  queryParams.page = q.page ? Number(q.page) : 1
  queryParams.size = q.size ? Number(q.size) : 20
}

syncFromRoute()

watch(
  () => route.query,
  () => syncFromRoute(),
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
      <div class="poem-grid">
        <aside class="poem-sidebar-wrap">
          <RouterLink to="/" class="poem-back">
            <span class="double-arrow">«</span>
            返回首页
          </RouterLink>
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

.poem-back {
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

.poem-back:hover {
  color: var(--stanford-black);
  border-color: #d1d5db;
  background: #e5e7eb;
}

.double-arrow {
  font-size: 0.9rem;
  line-height: 1;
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
