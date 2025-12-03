<script setup>
import { ref, watch } from 'vue'
import { getPoetList } from '@/api/poet'
import PoetCard from './PoetCard.vue'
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
    id: 'P-001',
    name: '李白',
    period: '唐',
    count: 124,
    bio: '字太白，号青莲居士。浪漫主义诗人，诗风豪放飘逸，被誉为“诗仙”。',
    image: 'https://images.unsplash.com/photo-1552083375-1447ce886485?q=80&w=2070&auto=format&fit=crop'
  },
  {
    id: 'P-002',
    name: '杜甫',
    period: '唐',
    count: 36,
    bio: '字子美，自号少陵野老。现实主义诗人，与李白合称“李杜”，被尊为“诗圣”。',
    image: 'https://images.unsplash.com/photo-1531219435439-4daf74095152?q=80&w=1974&auto=format&fit=crop'
  },
  {
    id: 'P-003',
    name: '王维',
    period: '唐',
    count: 24,
    bio: '字摩诘，诗画双绝，被称为“诗佛”。山水田园诗名家，兼精佛理与绘画。',
    image: 'https://images.unsplash.com/photo-1478147427282-58a87a120781?q=80&w=1974&auto=format&fit=crop'
  }
]

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getPoetList({
      ...params,
      page: params.page || 1,
      size: params.size || 9,
      letter: (params.letter || '').toString().toUpperCase()
    })
    const data = res?.data?.data || res?.data || {}
    const rawList = Array.isArray(data?.rows) ? data.rows : data?.list || []

    total.value = Number(data?.total ?? rawList.length ?? fallback.length) || 0

    list.value = (rawList.length ? rawList : fallback).map((item, idx) => ({
      id: item.id ?? item.poetId ?? `P-${idx + 1}`,
      name: item.name || item.poetName || '佚名',
      period: item.dynasty || item.period || '唐',
      count: item.poemCount ?? item.count ?? 0,
      bio: item.bio || item.highlight || item.description || '暂无简介',
      image:
        item.avatarUrl ||
        item.image ||
        item.avatar ||
        'https://images.unsplash.com/photo-1552083375-1447ce886485?q=80&w=2070&auto=format&fit=crop',
      initial: item.initial || item.letter || ''
    }))
  } catch (error) {
    console.error('加载诗人列表失败', error)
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
  <div class="poet-list">
    <div class="list-toolbar">
      <div class="search-box">
        <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
        </svg>
        <input
          :value="params.keyword"
          @input="handleSearch"
          type="text"
          placeholder="搜索诗人姓名、字、号..."
        />
      </div>
      <div class="list-meta">共 {{ total }} 位诗人</div>
    </div>

    <div v-if="loading" class="poet-loading">加载中...</div>

    <div v-else class="poet-cards">
      <PoetCard
        v-for="item in list"
        :key="item.id"
        :poet="item"
      />
      <div v-if="list.length === 0" class="poet-empty">暂无诗人数据</div>
    </div>

    <PoemPagination
      v-model:page="params.page"
      :size="params.size"
      :total="total"
    />
  </div>
</template>

<style scoped>
.poet-list {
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

.poet-loading {
  text-align: center;
  padding: 2rem 0;
  color: #6b7280;
}

.poet-cards {
  display: grid;
  grid-template-columns: 1fr;
  gap: 1.5rem;
}

.poet-empty {
  text-align: center;
  padding: 2.5rem 0;
  color: #9ca3af;
}

@media (min-width: 768px) {
  .poet-cards {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (min-width: 1200px) {
  .poet-cards {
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
