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
    displayTitle: '全唐诗 (数字化全本)',
    meta: '清 · 康熙',
    author: '清·彭定求 等编 · 900卷',
    desc: '唐诗总集，收录二千余诗人、四万八千余首诗。本库已完成全文数字化与诗人关联。',
    actionLabel: '在线阅读',
    format: 'TXT / PDF',
    badge: '核心馆藏',
    spineColor: '#3d4c53'
  },
  {
    id: 'C-002',
    title: '嘉泰会稽志',
    displayTitle: '嘉泰会稽志',
    meta: '宋 · 施宿',
    author: '宋·施宿 纂修',
    desc: '宋代越州方志，记录山川、风俗、人物、古迹，是唐诗之路地理考证的重要依据。',
    actionLabel: '查看影像',
    format: 'JPG (高清)',
    badge: '古本影印',
    spineColor: '#8C7B65'
  },
  {
    id: 'C-003',
    title: '浙东唐诗之路研究',
    displayTitle: '浙东唐诗之路研究',
    meta: '2018',
    author: '竺岳兵 著 · 2018年',
    desc: '阐述浙东唐诗之路的形成、路线与文化内涵的研究成果，已获授权收录电子版。',
    actionLabel: '下载文献',
    format: 'PDF',
    badge: '现代学术',
    spineColor: '#b71c1c'
  }
]

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getClassicsList(params)
    const data = res?.data?.data || res?.data || res
    const rawList = data?.list || []
    total.value = Number(data?.total) || rawList.length || Math.max(fallback.length, params.size + 1)

    list.value = (rawList.length ? rawList : fallback).map((item, idx) => ({
      id: item.id || item.bookId || `C-${idx + 1}`,
      title: item.title || item.name || '未命名典籍',
      displayTitle: item.displayTitle || item.title || item.name || '未命名典籍',
      meta: item.meta || item.year || '',
      author: item.author || item.editor || '佚名',
      desc: item.desc || item.description || '暂无简介',
      actionLabel: item.actionLabel || '查看详情',
      format: item.format || 'PDF',
      badge: item.badge || '',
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
          placeholder="搜索书名、作者、ISBN..."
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
