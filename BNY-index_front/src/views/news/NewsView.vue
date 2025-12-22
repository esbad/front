<script setup>
import { ref, watch } from 'vue'
import { RouterLink } from 'vue-router'
import NewsList from '@/components/news/NewsList.vue'
import { getNewsList } from '@/api/news'
import { newsStories } from '@/data/news'

const categories = [
  { key: 'all', label: '全部内容' },
  { key: 'research', label: '项目研究' },
  { key: 'academic', label: '学术交流' },
  { key: 'service', label: '社会服务' },
  { key: 'competition', label: '竞赛回顾' },
  { key: 'field', label: '实地考察' }
]

const activeCategory = ref('all')
const searchKeyword = ref('')
const newsList = ref([])

const mapItem = (item = {}) => ({
  id: item.id,
  title: item.title,
  type: item.type,
  badge: item.badge || item.kicker,
  description: item.summary || item.description,
  image: item.cover_image || item.hero_image || item.image,
  date: item.publish_date || item.date,
  cta: item.cta_text || item.cta,
  link: item.cta_link || `/news/${encodeURIComponent(item.id)}`,
  tags: item.tags || []
})

const getFallbackList = () => newsStories.map(mapItem)

const fetchNews = async () => {
  const params = { page: 1, page_size: 50 }
  if (activeCategory.value !== 'all') params.type = activeCategory.value
  if (searchKeyword.value.trim()) params.keyword = searchKeyword.value.trim()
  try {
    const res = await getNewsList(params)
    const items = res?.data?.items || res?.data?.data || res?.data?.rows || []
    const mapped = items.map(mapItem)
    newsList.value = mapped.length ? mapped : getFallbackList()
  } catch (error) {
    console.error('获取新闻列表失败', error)
    newsList.value = getFallbackList()
  }
}

watch([activeCategory, searchKeyword], fetchNews, { immediate: true })

const setCategory = (key) => {
  activeCategory.value = key
}
</script>

<template>
  <main class="news-page">
    <nav class="filter-bar">
      <div class="container filter-inner">
        <div class="filter-label">新闻资讯集</div>
        <div class="filter-buttons" role="tablist" aria-label="news categories">
          <button
            v-for="category in categories"
            :key="category.key"
            type="button"
            class="filter-btn"
            :class="{ active: activeCategory === category.key }"
            @click="setCategory(category.key)"
          >
            {{ category.label }}
          </button>
        </div>
      </div>
    </nav>

    <section class="stories">
      <div class="container">
        <div class="stories-head">
          <nav class="news-breadcrumb">
            <RouterLink to="/">首页</RouterLink>
            <span>/</span>
            <span class="current">新闻资讯集</span>
          </nav>
          <RouterLink to="/news/editor" class="create-btn">上传新闻</RouterLink>
          <div class="search-inline">
            <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 1 1-14 0 7 7 0 0 1 14 0z" />
            </svg>
            <input
              v-model="searchKeyword"
              type="text"
              placeholder="搜索标题、标签或描述..."
              aria-label="搜索标题、标签或描述"
            />
          </div>
        </div>
        <NewsList :news-list="newsList" />
      </div>
    </section>
  </main>
</template>

<style scoped>
.container {
  max-width: 1080px;
  margin: 0 auto;
  padding: 0 0.75rem;
}

.news-page {
  background: #fff;
  color: var(--stanford-black);
}

.filter-bar {
  position: sticky;
  top: 0;
  z-index: 30;
  background-color: rgba(255, 255, 255, 0.96);
  border-bottom: 1px solid #e5e7eb;
  backdrop-filter: blur(10px);
}

.filter-inner {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 1rem;
  min-height: 64px;
}

.filter-label {
  color: var(--stanford-red);
  font-weight: 800;
  letter-spacing: 0.08em;
  text-transform: uppercase;
  font-size: 0.9rem;
}

.filter-buttons {
  display: flex;
  align-items: center;
  gap: 1.25rem;
  overflow-x: auto;
  padding: 0.75rem 0;
}

.filter-buttons::-webkit-scrollbar {
  display: none;
}

.filter-btn {
  position: relative;
  font-weight: 700;
  font-size: 0.98rem;
  color: var(--stanford-black);
  padding: 0.35rem 0;
  white-space: nowrap;
  transition: color 0.2s ease;
}

.filter-btn::after {
  content: '';
  position: absolute;
  left: 0;
  bottom: -6px;
  width: 100%;
  height: 2px;
  background: var(--stanford-red);
  transform: scaleX(0);
  transform-origin: bottom right;
  transition: transform 0.25s ease;
}

.filter-btn:hover {
  color: var(--stanford-red);
}

.filter-btn:hover::after {
  transform: scaleX(1);
  transform-origin: bottom left;
}

.filter-btn.active {
  color: var(--stanford-red);
}

.filter-btn.active::after {
  transform: scaleX(1);
  transform-origin: bottom left;
}

.stories {
  background: #f8fafc;
  padding: 1.2rem 0 2.6rem;
}

.news-breadcrumb {
  display: flex;
  align-items: center;
  gap: 0.45rem;
  font-size: 0.95rem;
  color: #6b7280;
  padding: 0;
  margin: 0;
}

.news-breadcrumb a {
  color: #6b7280;
  text-decoration: none;
}

.news-breadcrumb a:hover {
  color: var(--stanford-red);
}

.news-breadcrumb .current {
  color: var(--stanford-black);
  font-weight: 800;
}

:deep(.news-list) {
  width: 100%;
}

:deep(.list-toolbar) {
  display: none;
}

.stories-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 1rem;
  flex-wrap: wrap;
  margin-bottom: 0.75rem;
}

.create-btn {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  padding: 0.55rem 0.9rem;
  border-radius: 6px;
  border: 1px solid #8c1515;
  color: #8c1515;
  font-weight: 700;
  background: #fff;
  white-space: nowrap;
  transition: background-color 0.2s ease, color 0.2s ease, border-color 0.2s ease;
}

.create-btn:hover {
  background: #fff1f2;
  border-color: #8c1515;
  color: #8c1515;
}

.search-inline {
  position: relative;
  width: min(420px, 48vw);
}

.search-inline input {
  width: 100%;
  padding: 0.65rem 1rem 0.65rem 2.5rem;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  font-size: 0.95rem;
  transition: border-color 0.2s ease, box-shadow 0.2s ease;
}

.search-inline input:focus {
  outline: none;
  border-color: #8c1515;
  box-shadow: 0 0 0 3px rgba(140, 21, 21, 0.12);
}

.search-inline .icon {
  position: absolute;
  width: 16px;
  height: 16px;
  left: 0.9rem;
  top: 50%;
  transform: translateY(-50%);
  color: #9ca3af;
}

@media (max-width: 960px) {
  .filter-inner {
    flex-direction: column;
    align-items: flex-start;
  }

  .stories-head {
    width: 100%;
    flex-direction: column;
    align-items: flex-start;
  }

  .search-inline {
    width: 100%;
  }
}

@media (max-width: 640px) {
  .filter-buttons {
    width: 100%;
  }

  .filter-bar {
    top: 0;
  }
}
</style>
