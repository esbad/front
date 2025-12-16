<script setup>
import { ref, watch } from 'vue'
import { getPoemList } from '@/api/library/poem'
import PoemCard from './PoemCard.vue'
import PoemPagination from './PoemPagination.vue'

const props = defineProps({
  params: {
    type: Object,
    required: true
  }
})

const params = props.params

const loading = ref(false)
const list = ref([])
const total = ref(0)

const fallbackList = [
  {
    id: 'T-001',
    title: '梦游天姥吟留别',
    author: '李白',
    dynasty: '盛唐',
    excerpt: '海客谈瀛洲，烟涛微茫信难求；越人语天姥，云霞明灭或可睹',
    category: '游仙',
    location: '绍兴 · 天姥山',
    image: 'https://images.unsplash.com/photo-1549643276-fbc2bd5f1873?q=80&w=2070&auto=format&fit=crop'
  },
  {
    id: 'T-042',
    title: '宿建德江',
    author: '孟浩然',
    dynasty: '盛唐',
    excerpt: '移舟泊烟渚，日暮客愁新。野旷天低树，江清月近人',
    category: '羁旅思乡',
    location: '建德 · 新安江',
    image: 'https://images.unsplash.com/photo-1512702870347-1426462479c2?q=80&w=2070&auto=format&fit=crop'
  },
  {
    id: 'T-088',
    title: '鸟鸣涧',
    author: '王维',
    dynasty: '盛唐',
    excerpt: '人闲桂花落，夜静春山空。月出惊山鸟，时鸣春涧中',
    category: '山水田园',
    location: '绍兴 · 若耶溪',
    image: 'https://images.unsplash.com/photo-1542129524-77c84462945d?q=80&w=2070&auto=format&fit=crop'
  }
]

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getPoemList(props.params)
    const data = res?.data?.data || res?.data || res
    const rawList = data?.rows || data?.list || []
    total.value = Number(data?.total) || rawList.length || Math.max(fallbackList.length, params.size + 1)

    const pickExcerpt = (item) => {
      if (item.snippet) return item.snippet
      if (item.preview) return item.preview
      if (item.excerpt) return item.excerpt
      if (Array.isArray(item.content)) return item.content.join(' ').slice(0, 60)
      if (typeof item.content === 'string') return item.content.slice(0, 60)
      return ''
    }

    list.value = (rawList.length ? rawList : fallbackList).map((item, idx) => {
      const locObj = item.location || {}
      const locParts = [locObj.adminDistrict, locObj.name || locObj.detail].filter(Boolean)
      const location = item.locationStr || locObj.full || (locParts.length ? locParts.join(' · ') : '')

      return {
        id: item.id || item.poemId || `P-${idx + 1}`,
        title: item.title || item.name || '未命名诗作',
        author: item.author || item.authorName || '佚名',
        dynasty: item.dynasty || '唐代',
        excerpt: pickExcerpt(item),
        category: Array.isArray(item.tags) && item.tags.length ? item.tags[0] : item.category || '诗词',
        location,
        image:
          item.image_url ||
          item.imageUrl ||
          item.image ||
          item.coverUrl ||
          'https://images.unsplash.com/photo-1549643276-fbc2bd5f1873?q=80&w=2070&auto=format&fit=crop'
      }
    })
  } catch (error) {
    console.error('加载列表失败', error)
    total.value = fallbackList.length
    list.value = fallbackList
  } finally {
    loading.value = false
  }
}

watch(
  () => props.params,
  () => fetchData(),
  { deep: true, immediate: true }
)

const handleSearch = (e) => {
  props.params.keyword = e.target.value.trim()
  props.params.page = 1
}
</script>

<template>
  <div class="poem-list">
    <div class="list-toolbar">
      <div class="search-box">
        <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
        </svg>
        <input
          :value="params.keyword"
          @input="handleSearch"
          type="text"
          placeholder="搜索诗文、作者或关键词..."
        />
      </div>
      <div class="sort-box">
        <span>排序：</span>
        <select v-model="params.sort">
          <option value="">最受关注</option>
          <option value="year">创作年代</option>
          <option value="recent">最近更新</option>
        </select>
      </div>
    </div>

    <div v-if="loading" class="poem-loading">加载中...</div>

    <div v-else class="poem-cards">
      <PoemCard
        v-for="item in list"
        :key="item.id"
        :poem="item"
      />
      <div v-if="list.length === 0" class="poem-empty">暂无相关诗文</div>
    </div>

    <PoemPagination
      v-model:page="params.page"
      :size="params.size"
      :total="total"
    />
  </div>
</template>

<style scoped>
.poem-list {
  display: flex;
  flex-direction: column;
  gap: 1.25rem;
}

.list-toolbar {
  display: flex;
  flex-direction: column;
  gap: 0.75rem;
  align-items: flex-start;
}

.search-box {
  position: relative;
  width: 100%;
}

.search-box input {
  width: 100%;
  padding: 0.85rem 1rem 0.85rem 2.75rem;
  border: 1px solid #e5e7eb;
  border-radius: 4px;
  font-size: 0.95rem;
  transition: border-color 0.2s, box-shadow 0.2s;
  background: white;
}

.search-box input:focus {
  border-color: var(--stanford-red);
  box-shadow: 0 0 0 3px rgba(140, 21, 21, 0.12);
  outline: none;
}

.search-box .icon {
  position: absolute;
  width: 16px;
  height: 16px;
  left: 1rem;
  top: 50%;
  transform: translateY(-50%);
  color: #9ca3af;
}

.sort-box {
  display: flex;
  align-items: center;
  gap: 0.4rem;
  color: #6b7280;
  font-size: 0.9rem;
}

.sort-box select {
  border: none;
  background: transparent;
  font-weight: 700;
  color: var(--stanford-black);
  cursor: pointer;
  padding: 0.15rem 0.25rem;
  outline: none;
}

.poem-loading {
  text-align: center;
  padding: 2rem 0;
  color: #6b7280;
}

.poem-cards {
  display: grid;
  gap: 1.5rem;
}

.poem-empty {
  text-align: center;
  padding: 2.5rem 0;
  color: #9ca3af;
}

@media (min-width: 640px) {
  .list-toolbar {
    flex-direction: row;
    justify-content: space-between;
    align-items: center;
  }

  .search-box {
    max-width: 420px;
  }
}
</style>
