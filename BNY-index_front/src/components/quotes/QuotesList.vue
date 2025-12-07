<script setup>
import { ref, watch } from 'vue'
import { RouterLink } from 'vue-router'
import { getQuotes } from '@/api/quotes'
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
    id: 'Q-001',
    poemId: 20001,
    content: '安能摧眉折腰事权贵，使我不得开心颜？',
    author: '李白',
    source: '《梦游天姥吟留别》'
  },
  {
    id: 'Q-002',
    poemId: 20001,
    content: '脚著谢公屐，身登青云梯。',
    author: '李白',
    source: '《梦游天姥吟留别》'
  },
  {
    id: 'Q-003',
    poemId: 20001,
    content: '天姥连天向天横，势拔五岳掩赤城。',
    author: '李白',
    source: '《梦游天姥吟留别》'
  },
  {
    id: 'Q-004',
    poemId: 20001,
    content: '世间行乐亦如此，古来万事东流水。',
    author: '李白',
    source: '《梦游天姥吟留别》'
  }
]

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getQuotes(params)
    const data = res?.data?.data || res?.data || res
    const rawList = data?.list || []
    total.value = Number(data?.total) || rawList.length || Math.max(fallback.length, params.size + 1)
    list.value = rawList.length ? rawList : fallback
  } catch (error) {
    console.error('加载名句失败', error)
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
  <div class="quotes-list">
    <div class="list-toolbar">
      <div class="search-box">
        <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
        </svg>
        <input
          :value="params.keyword"
          @input="handleSearch"
          type="text"
          placeholder="搜索名句、作者、出处..."
        />
      </div>
    </div>

    <div class="quote-list-container">
      <div v-if="loading" class="quote-loading">加载中...</div>

      <div v-else>
        <RouterLink
          v-for="item in list"
          :key="item.id"
          class="quote-item"
          :to="{
            path: item.poemId ? `/poems/${item.poemId}` : '/poems',
            query: { highlight: item.content }
          }"
        >
          <div class="quote-line">
            <h3 class="quote-text">“{{ item.content }}”</h3>
            <div class="quote-meta">
              <span class="dash"></span>
              <span class="author">{{ item.author }}</span>
              <span class="source" v-if="item.source">{{ item.source }}</span>
            </div>
          </div>
        </RouterLink>

        <div v-if="list.length === 0" class="quote-empty">暂无名句</div>
      </div>
    </div>

    <PoemPagination
      v-model:page="params.page"
      :size="params.size"
      :total="total"
    />
  </div>
</template>

<style scoped>
.quotes-list {
  display: flex;
  flex-direction: column;
  gap: 1.25rem;
}

.list-toolbar {
  display: flex;
  justify-content: flex-start;
}

.search-box {
  position: relative;
  width: 100%;
  max-width: 420px;
}

.search-box input {
  width: 100%;
  padding: 0.75rem 0.95rem 0.75rem 2.6rem;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  background: #fdfdfb;
  transition: border-color 0.2s ease, box-shadow 0.2s ease;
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
  left: 0.9rem;
  top: 50%;
  transform: translateY(-50%);
  color: #9ca3af;
}

.quote-list-container {
  background: white;
  border: 1px solid #e5e7eb;
  box-shadow: 0 1px 2px 0 rgba(0, 0, 0, 0.05);
  border-radius: 6px;
  overflow: hidden;
}

.quote-loading,
.quote-empty {
  text-align: center;
  padding: 2rem 0;
  color: #6b7280;
}

.quote-item {
  display: block;
  padding: 1.25rem 1.5rem;
  border-bottom: 1px dashed #d1d5db;
  transition: background-color 0.25s ease;
  text-decoration: none;
}
.quote-item:last-child {
  border-bottom: none;
}
.quote-item:hover {
  background: #fef2f2;
}

.quote-line {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.quote-text {
  font-family: var(--font-serif);
  font-size: 1.15rem;
  color: var(--stanford-black);
  line-height: 1.6;
  font-weight: 700;
}

.quote-meta {
  display: flex;
  align-items: center;
  gap: 0.6rem;
  flex-wrap: wrap;
  color: #6b7280;
  font-size: 0.92rem;
}

.dash {
  display: inline-block;
  width: 1.2rem;
  height: 1px;
  background: #9ca3af;
}

.author { font-weight: 700; color: var(--stanford-black); }
.source { color: #9ca3af; }

@media (max-width: 640px) {
  .quote-item { padding: 1rem 1.1rem; }
  .quote-text { font-size: 1.05rem; }
}
</style>
