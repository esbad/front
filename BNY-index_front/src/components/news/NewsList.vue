<template>
  <div class="news-list">
    <div class="list-toolbar">
      <div class="search-box">
        <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 1 1-14 0 7 7 0 0 1 14 0z" />
        </svg>
        <input
          v-model="keyword"
          type="text"
          placeholder="搜索标题、标签或描述..."
        />
      </div>
    </div>

    <RouterLink
      v-for="(item, idx) in pageItems"
      :key="item.id || idx"
      class="news-row"
      :to="item.link || `/news/${encodeURIComponent(item.id)}`"
    >
      <div class="media">
        <img :src="item.image" :alt="item.title" loading="lazy" />
        <span v-if="item.status" class="status">{{ item.status }}</span>
      </div>

      <div class="body">
        <div class="meta">
          <span class="badge" v-if="item.badge || item.category">{{ item.badge || item.category }}</span>
          <span class="year" v-if="item.year || item.date">{{ item.year || item.date?.slice(0, 4) }}</span>
        </div>
        <h3 class="title">{{ item.title }}</h3>
        <p class="desc">{{ item.description }}</p>

        <div class="footer">
          <div class="tags" v-if="item.tags?.length">
            <span v-for="tag in item.tags" :key="tag" class="tag">{{ tag }}</span>
          </div>
          <span class="cta">
            {{ item.cta || '查看详情 →' }}
          </span>
        </div>
      </div>
    </RouterLink>

    <div class="pager">
      <button
        type="button"
        class="pager-btn"
        :disabled="page === 1"
        @click="page = Math.max(1, page - 1)"
      >
        上一页
      </button>
      <div class="pager-pages">
        <button
          v-for="p in pageCount"
          :key="p"
          type="button"
          class="pager-num"
          :class="{ active: p === page }"
          @click="page = p"
        >
          {{ p }}
        </button>
      </div>
      <button
        type="button"
        class="pager-btn"
        :disabled="page === pageCount"
        @click="page = Math.min(pageCount, page + 1)"
      >
        下一页
      </button>
    </div>
  </div>
</template>

<script setup>
import { computed, ref, watch } from 'vue'
import { RouterLink } from 'vue-router'

const props = defineProps({
  newsList: {
    type: Array,
    default: () => []
  }
})

const pageSize = 10
const page = ref(1)
const keyword = ref('')

const filtered = computed(() => {
  const q = keyword.value.trim().toLowerCase()
  if (!q) return props.newsList
  return props.newsList.filter((item) => {
    const text = `${item.title || ''} ${item.description || ''} ${(item.tags || []).join(' ')}`.toLowerCase()
    return text.includes(q)
  })
})

const pageCount = computed(() => Math.max(1, Math.ceil(filtered.value.length / pageSize)))

const pageItems = computed(() => {
  if (page.value > pageCount.value) page.value = pageCount.value
  const start = (page.value - 1) * pageSize
  return filtered.value.slice(start, start + pageSize)
})

watch(
  filtered,
  () => {
    page.value = 1
  },
  { flush: 'sync' }
)
</script>

<style scoped>
.news-list {
  display: flex;
  flex-direction: column;
  gap: 0.75rem;
}

.list-toolbar {
  display: flex;
  justify-content: flex-start;
  margin-bottom: 0.25rem;
}

.search-box {
  position: relative;
  width: 100%;
  max-width: 420px;
}

.search-box input {
  width: 100%;
  padding: 0.65rem 1rem 0.65rem 2.5rem;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  font-size: 0.95rem;
  transition: border-color 0.2s ease, box-shadow 0.2s ease;
}

.search-box input:focus {
  outline: none;
  border-color: #8c1515;
  box-shadow: 0 0 0 3px rgba(140, 21, 21, 0.12);
}

.search-box .icon {
  position: absolute;
  width: 16px;
  height: 16px;
  left: 0.9rem;
  top: 50%;
  transform: translateY(-50%);
  color: #9ca3af;
}

.news-row {
  display: block;
  text-decoration: none;
  color: inherit;
}

.news-row {
  display: grid;
  grid-template-columns: 0.8fr 1.2fr;
  gap: 0.9rem;
  padding: 0.55rem 0;
  border-bottom: 1px solid #e5e7eb;
  min-height: 150px;
  transition: transform 0.2s ease, background-color 0.2s ease;
}

.news-row:hover {
  transform: translateY(-2px);
  background: #fdfdfb;
}

.media {
  position: relative;
  border-radius: 8px;
  overflow: hidden;
  background: #f8fafc;
  aspect-ratio: 16 / 9;
  min-height: 150px;
  max-height: 200px;
}

.media img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.45s ease;
}

.news-row:hover .media img {
  transform: scale(1.03);
}

.status {
  position: absolute;
  top: 6px;
  left: 6px;
  background: #8c1515;
  color: #fff;
  font-weight: 800;
  letter-spacing: 0.05em;
  font-size: 0.7rem;
  padding: 0.18rem 0.5rem;
  border-radius: 4px;
}

.body {
  display: flex;
  flex-direction: column;
  gap: 0.4rem;
}

.meta {
  display: flex;
  align-items: center;
  gap: 0.55rem;
  color: #6b7280;
  font-size: 0.9rem;
}

.badge {
  color: #8c1515;
  font-weight: 800;
  letter-spacing: 0.06em;
  font-size: 0.8rem;
  background: #fef2f2;
  padding: 0.12rem 0.45rem;
  border-radius: 4px;
}

.year {
  font-weight: 700;
  color: #9ca3af;
}

.title {
  margin: 0;
  font-family: var(--font-serif);
  font-size: 1.32rem;
  color: #2e2d29;
}

.desc {
  margin: 0;
  color: #4d4f53;
  line-height: 1.65;
  font-size: 1rem;
}

.tags {
  display: flex;
  flex-wrap: wrap;
  gap: 0.3rem;
}

.tag {
  background: #f3f4f6;
  color: #4d4f53;
  font-size: 0.76rem;
  padding: 0.2rem 0.48rem;
  border-radius: 4px;
}

.footer {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 0.75rem;
  margin-top: auto;
}

.pager {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 0.75rem;
  padding: 0.75rem 0 0.25rem;
}

.pager-btn {
  border: 1px solid #d1d5db;
  background: #fff;
  padding: 0.35rem 0.9rem;
  border-radius: 4px;
  font-weight: 700;
  color: #2e2d29;
  transition: all 0.2s ease;
}

.pager-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.pager-btn:not(:disabled):hover {
  border-color: #8c1515;
  color: #8c1515;
}

.pager-pages {
  display: flex;
  gap: 0.4rem;
}

.pager-num {
  min-width: 34px;
  height: 34px;
  border-radius: 6px;
  border: 1px solid #d1d5db;
  background: #fff;
  font-weight: 700;
  color: #4d4f53;
  transition: all 0.2s ease;
}

.pager-num.active {
  background: #8c1515;
  color: #fff;
  border-color: #8c1515;
}

.pager-num:hover:not(.active) {
  border-color: #8c1515;
  color: #8c1515;
}

.cta {
  margin-top: auto;
  align-self: flex-end;
  color: #8c1515;
  font-weight: 800;
  text-decoration: none;
  border-bottom: 1px solid transparent;
  padding-bottom: 0.15rem;
  font-size: 0.92rem;
  transition: color 0.2s ease, border-color 0.2s ease;
}

.cta:hover {
  color: #641010;
  border-color: #641010;
}

@media (max-width: 900px) {
  .news-row {
    grid-template-columns: 1fr;
    gap: 1rem;
  }

  .cta {
    align-self: flex-start;
  }
}
</style>
