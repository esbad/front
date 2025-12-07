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
    id: 1,
    name: '兰亭',
    address: '绍兴·柯桥',
    time: '春季、秋季',
    poemCount: 124,
    description: '兰亭位于浙江省绍兴市柯桥区兰亭镇，地处会稽山阴，是王羲之《兰亭集序》的诞生地。',
    coverImage: 'https://images.unsplash.com/photo-1505567745926-ba89000d255a?q=80&w=2071&auto=format&fit=crop'
  },
  {
    id: 2,
    name: '天台山',
    address: '台州·天台',
    time: '四季皆宜',
    poemCount: 96,
    description: '天台山为道教圣地，奇峰叠翠、云海缭绕，自古是诗僧隐士的栖居之所。',
    coverImage: 'https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?q=80&w=2070&auto=format&fit=crop'
  },
  {
    id: 3,
    name: '镜湖',
    address: '绍兴·越城',
    time: '夏季',
    poemCount: 58,
    description: '镜湖湖面开阔如镜，烟波浩渺，是历代文人雅集的江南胜景。',
    coverImage: 'https://images.unsplash.com/photo-1549887534-1541e9326642?q=80&w=1965&auto=format&fit=crop'
  }
]

const mapRowToSpot = (item, idx) => {
  const cover = item.coverImage || item.cover || item.image
  return {
    id: item.id ?? item.spotId ?? `L-${idx + 1}`,
    name: item.name || item.title || '未命名景点',
    address: item.address || item.location || '浙江',
    time: item.time || '',
    poemCount: item.poemCount ?? item.count ?? 0,
    description: item.description || item.desc || '暂无简介',
    coverImage:
      cover ||
      'https://images.unsplash.com/photo-1505567745926-ba89000d255a?q=80&w=2071&auto=format&fit=crop'
  }
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getLandscapeList(params)
    const data = res?.data?.data || res?.data || {}
    const rawList = data?.rows || data?.list || []
    total.value = Number(data?.total) || rawList.length || fallback.length

    const source = rawList.length ? rawList : fallback
    list.value = source.map((item, idx) => mapRowToSpot(item, idx))
  } catch (error) {
    console.error('加载景观列表失败', error)
    total.value = fallback.length
    list.value = fallback.map((item, idx) => mapRowToSpot(item, idx))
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
