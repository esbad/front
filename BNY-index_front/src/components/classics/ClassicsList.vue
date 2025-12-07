<script setup>
import { ref, watch } from 'vue'
import { getClassicsList } from '@/api/classics'
import ClassicsCard from './ClassicsCard.vue'
import PoemPagination from '@/components/poem/PoemPagination.vue'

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

const fallback = [
  {
    id: 'C-001',
    title: '全唐诗',
    displayTitle: '全唐诗',
    meta: '清 · 康熙四十四年',
    author: '彭定求 等编',
    desc: '收录二千二百余位诗人，四万余首诗文，清代官修诗歌总集。',
    actionLabel: '查看详情',
    format: '古籍善本',
    badge: '馆藏精选',
    spineColor: '#3d4c53'
  },
  {
    id: 'C-002',
    title: '宋本楚辞',
    displayTitle: '宋本楚辞',
    meta: '宋 · 宝庆元年',
    author: '洪兴祖 集注',
    desc: '宋刻珍本，保存完备的校勘、注释体系，是研究楚辞的重要版本。',
    actionLabel: '查看详情',
    format: '馆藏古籍',
    badge: '珍本',
    spineColor: '#8C7B65'
  }
]

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getClassicsList({ ...params })
    const data = res?.data?.data ?? res?.data ?? res
    const rawList = Array.isArray(data?.rows) ? data.rows : Array.isArray(data?.list) ? data.list : []
    total.value = Number(data?.total ?? rawList.length ?? fallback.length) || fallback.length

    list.value = (rawList.length ? rawList : fallback).map((item, idx) => ({
      id: item.id || item.bookId || `C-${idx + 1}`,
      title: item.name || item.title || '未命名典籍',
      displayTitle: item.name || item.title || '未命名典籍',
      meta: item.dynasty || item.meta || item.year || '',
      author: item.poet || item.author || item.editor || item.editors || '佚名',
      desc: item.introduce || item.desc || item.description || '暂无简介',
      actionLabel: item.actionLabel || '查看详情',
      format: item.type || item.format || '',
      badge: item.type || item.badge || '',
      spineColor: item.spineColor || undefined
    }))
  } catch (error) {
    console.error('加载典籍列表失败', error)
    total.value = fallback.length
    list.value = fallback
  } finally {
    loading.value = false
  }
}

watch(
  () => ({ ...params }),
  () => fetchData(),
  { deep: true, immediate: true }
)

const handleSearch = (e) => {
  params.keyword = e.target.value.trim()
  params.page = 1
}
</script>

<template>
  <div class="classics-list">
    <div class="list-toolbar">
      <div class="search-box">
        <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
        </svg>
        <input
          :value="params.keyword"
          @input="handleSearch"
          type="text"
          placeholder="搜索书名、作者、馆藏分类..."
        />
      </div>
      <div class="list-meta">
        共 {{ total }} 条典籍
      </div>
    </div>

    <div v-if="loading" class="classics-loading">加载中...</div>

    <div v-else class="classics-cards">
      <ClassicsCard
        v-for="item in list"
        :key="item.id"
        :book="item"
      />
      <div v-if="list.length === 0" class="classics-empty">暂无典籍数据</div>
    </div>

    <PoemPagination
      v-model:page="params.page"
      :size="params.size"
      :total="total"
    />
  </div>
</template>

<style scoped>
.classics-list {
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

.list-meta {
  color: #6b7280;
  font-size: 0.9rem;
  font-style: italic;
}

.classics-loading {
  text-align: center;
  padding: 2rem 0;
  color: #6b7280;
}

.classics-cards {
  display: grid;
  grid-template-columns: 1fr;
  gap: 1.5rem;
}

.classics-empty {
  text-align: center;
  padding: 2.5rem 0;
  color: #9ca3af;
}

@media (min-width: 768px) {
  .classics-cards {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (min-width: 1200px) {
  .classics-cards {
    grid-template-columns: repeat(3, 1fr);
  }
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
