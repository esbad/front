<script setup>
import { reactive } from 'vue'
import { RouterLink } from 'vue-router'
import ClassicsBanner from '@/components/classics/ClassicsBanner.vue'
import ClassicsSidebar from '@/components/classics/ClassicsSidebar.vue'
import ClassicsList from '@/components/classics/ClassicsList.vue'

const queryParams = reactive({
  keyword: '',
  category: '',
  format: [],
  page: 1,
  size: 9
})

const handleFilterChange = (filters) => {
  queryParams.category = filters.category
  queryParams.format = filters.format
  queryParams.page = 1
}
</script>

<template>
  <div class="classics-page">
    <ClassicsBanner />

    <main class="classics-main">
      <div class="classics-grid">
        <aside class="classics-sidebar-wrap">
          <RouterLink to="/" class="classics-back">
            <span class="double-arrow">«</span>
            返回首页
          </RouterLink>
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

.classics-back {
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

.classics-back:hover {
  color: var(--stanford-black);
  border-color: #d1d5db;
  background: #e5e7eb;
}

.double-arrow {
  font-size: 0.9rem;
  line-height: 1;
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
