<script setup>
import { ref, watch } from 'vue'
import { getLandscapeList } from '@/api/landscape'
import LandscapeCard from './LandscapeCard.vue'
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
    id: 101,
    name: '天姥山',
    location: '绍兴 · 新昌',
    type: '名山',
    count: '120+',
    desc: '李白《梦游天姥吟留别》中的神仙居所，云霞明灭，仙气缭绕。',
    image: 'https://images.unsplash.com/photo-1505567745926-ba89000d255a?q=80&w=2071&auto=format&fit=crop'
  },
  {
    id: 'L-002',
    name: '镜湖',
    location: '绍兴 · 越城',
    type: '水系',
    count: '85',
    desc: '亦称鉴湖，贺知章归隐之地，湖水如镜，雅集名士的佳处。',
    image: 'https://images.unsplash.com/photo-1549887534-1541e9326642?q=80&w=1965&auto=format&fit=crop'
  },
  {
    id: 'L-003',
    name: '天台山',
    location: '台州 · 天台',
    type: '名山',
    count: '110+',
    desc: '天台宗发祥地，奇峰叠翠、瀑布飞悬，诗僧与隐士的栖息地。',
    image: 'https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?q=80&w=2070&auto=format&fit=crop'
  },
  {
    id: 'L-004',
    name: '剡溪',
    location: '绍兴 · 嵊州',
    type: '水系',
    count: '60',
    desc: '浙东唐诗之路的黄金水路，“明月照我影，送我至剡溪”。',
    image: 'https://images.unsplash.com/photo-1504280506541-1763299f5005?q=80&w=2070&auto=format&fit=crop'
  }
]

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getLandscapeList(params)
    const data = res?.data?.data || res?.data || res
    const rawList = data?.list || []
    total.value = Number(data?.total) || rawList.length || Math.max(fallback.length, params.size + 1)

    list.value = (rawList.length ? rawList : fallback).map((item, idx) => ({
      id: item.id || item.spotId || `L-${idx + 1}`,
      name: item.name || item.title || '未命名景点',
      location: item.location || item.loc || '浙东',
      type: item.type || '景观',
      count: item.count || item.poemCount || '0',
      desc: item.desc || item.description || '暂无简介',
      image:
        item.image ||
        item.cover ||
        'https://images.unsplash.com/photo-1505567745926-ba89000d255a?q=80&w=2071&auto=format&fit=crop'
    }))
  } catch (error) {
    console.error('加载景观列表失败', error)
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
  <div class="landscape-list">
    <div class="list-toolbar">
      <div class="search-box">
        <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
        </svg>
        <input
          :value="params.keyword"
          @input="handleSearch"
          type="text"
          placeholder="搜索景点名称..."
        />
      </div>
    </div>

    <div v-if="loading" class="landscape-loading">加载中...</div>

    <div v-else class="landscape-cards">
      <LandscapeCard
        v-for="item in list"
        :key="item.id"
        :spot="item"
      />
      <div v-if="list.length === 0" class="landscape-empty">暂无景点数据</div>
    </div>

    <PoemPagination
      v-model:page="params.page"
      :size="params.size"
      :total="total"
    />
  </div>
</template>

<style scoped>
.landscape-list {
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

.landscape-loading {
  text-align: center;
  padding: 2rem 0;
  color: #6b7280;
}

.landscape-cards {
  display: grid;
  grid-template-columns: 1fr;
  gap: 1.5rem;
}

.landscape-empty {
  text-align: center;
  padding: 2.5rem 0;
  color: #9ca3af;
}

@media (min-width: 1024px) {
  .landscape-cards {
    grid-template-columns: repeat(2, 1fr);
  }
}
</style>
