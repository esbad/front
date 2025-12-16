<script setup>
import { computed, reactive, ref, watch, onMounted } from 'vue'
import { RouterLink } from 'vue-router'
import PoemPagination from '@/components/library/poem/PoemPagination.vue'
import RegionalWordCloud from '@/components/library/words/RegionalWordCloud.vue'
import { getWordList } from '@/api/library/words'

const tabs = ['全库高频词', '绍兴·意象分布', '唐代·情感色谱']
const activeTab = ref(tabs[0])

const state = reactive({
  keyword: '',
  category: '全部',
  sort: 'freq', // freq | pinyin
  page: 1,
  size: 12
})

const words = ref([])
const total = ref(0)
const loading = ref(false)

const fallbackWords = ref([
  { word: '明月', pinyin: 'míng yuè', count: 1204, category: '自然', badge: 'Top 1' },
  { word: '东风', pinyin: 'dōng fēng', count: 650, category: '自然' },
  { word: '芳草', pinyin: 'fāng cǎo', count: 210, category: '自然' },
  { word: '天涯', pinyin: 'tiān yá', count: 190, category: '地名' },
  { word: '相思', pinyin: 'xiāng sī', count: 380, category: '情感' },
  { word: '黄昏', pinyin: 'huáng hūn', count: 150, category: '时令' },
  { word: '扁舟', pinyin: 'piān zhōu', count: 120, category: '器物' },
  { word: '离别', pinyin: 'lí bié', count: 340, category: '情感' },
  { word: '剡溪', pinyin: 'shàn xī', count: 892, category: '地名' },
  { word: '江南', pinyin: 'jiāng nán', count: 450, category: '地名' }
])

const categories = computed(() => {
  const source = words.value.length ? words.value : fallbackWords.value
  const set = new Set(source.map((i) => i.category).filter(Boolean))
  return ['全部', ...Array.from(set)]
})

const filteredFallback = computed(() => {
  const kw = state.keyword.trim().toLowerCase()
  return fallbackWords.value
    .filter((item) => {
      const matchKw =
        !kw ||
        item.word.toLowerCase().includes(kw) ||
        (item.pinyin && item.pinyin.toLowerCase().includes(kw))
      const matchCategory = state.category === '全部' || item.category === state.category
      return matchKw && matchCategory
    })
    .sort((a, b) => {
      if (state.sort === 'pinyin') {
        return (a.pinyin || '').localeCompare(b.pinyin || '')
      }
      return (b.count || 0) - (a.count || 0)
    })
})

const pagedWords = computed(() => {
  if (words.value.length) return words.value
  const start = (state.page - 1) * state.size
  return filteredFallback.value.slice(start, start + state.size)
})

const effectiveTotal = computed(() => (words.value.length ? total.value : filteredFallback.value.length))

const fetchWords = async () => {
  loading.value = true
  try {
    const sortParam = state.sort === 'pinyin' ? 'pinyin' : 'freq_desc'
    const categoryParam = state.category === '全部' ? '' : state.category
    const res = await getWordList({
      page: state.page,
      size: state.size,
      keyword: state.keyword,
      category: categoryParam,
      sort: sortParam
    })
    const data = res?.data?.data || {}
    const list = data.list || data.rows || []
    words.value = list.map((item, idx) => ({
      id: item.id || item.word || item.name || `word-${idx + 1}`,
      word: item.word || item.name || `词条-${idx + 1}`,
      pinyin: item.pinyin || '',
      count: item.frequency || item.freq || item.count || 0,
      category: item.category || ''
    }))
    total.value = Number(data.total) || list.length || 0
  } catch (error) {
    console.error('获取字词列表失败', error)
    words.value = []
    total.value = filteredFallback.value.length
  } finally {
    loading.value = false
  }
}

const handlePageChange = (page) => {
  state.page = page
}

const handleFilterChange = () => {
  state.page = 1
}

watch(
  () => [state.keyword, state.category, state.sort, state.page, state.size],
  () => fetchWords(),
  { deep: true }
)

onMounted(() => {
  fetchWords()
})
</script>

<template>
  <div class="word-page">
    <section class="word-hero">
      <div class="word-hero__inner">
        <div>
          <p class="hero-kicker">Lexicon Insights</p>
          <h1>文辞脉络</h1>
          <p class="hero-desc">
            基于 48,900+ 首全唐诗及浙东地方诗文的词频统计与语义分析。
          </p>
        </div>
      </div>
    </section>

    <main class="word-main">
      <nav class="word-breadcrumb">
        <RouterLink to="/">首页</RouterLink>
        <span>/</span>
        <RouterLink to="/library">诗文数据库</RouterLink>
        <span>/</span>
        <span class="current">字词典藏</span>
      </nav>

      <div class="hero-tabs hero-tabs--inline">
        <button
          v-for="tab in tabs"
          :key="tab"
          :class="['hero-tab', { active: activeTab === tab }]"
          @click="activeTab = tab"
        >
          {{ tab }}
        </button>
      </div>

      <section class="word-hero-card">
        <RegionalWordCloud />
      </section>

      <section class="word-filters">
        <div class="search-box">
          <svg viewBox="0 0 24 24" width="18" height="18" aria-hidden="true">
            <path
              d="M21 21l-4.35-4.35M10.5 18a7.5 7.5 0 1 1 0-15 7.5 7.5 0 0 1 0 15Z"
              stroke="currentColor"
              stroke-width="1.6"
              stroke-linecap="round"
              stroke-linejoin="round"
            />
          </svg>
          <input
            v-model="state.keyword"
            type="text"
            placeholder="输入字、词、成语检索..."
            @input="handleFilterChange"
          />
        </div>
        <div class="filter-selects">
          <label>
            分类
            <select v-model="state.category" @change="handleFilterChange">
              <option v-for="c in categories" :key="c" :value="c">{{ c }}</option>
            </select>
          </label>
          <label>
            排序
            <select v-model="state.sort" @change="handleFilterChange">
              <option value="freq">出现频次 (高→低)</option>
              <option value="pinyin">拼音 (A-Z)</option>
            </select>
          </label>
        </div>
      </section>

      <section>
        <div v-if="loading" class="word-loading">加载中...</div>
        <div v-else class="word-grid">
          <RouterLink
            v-for="item in pagedWords"
            :key="item.word"
            class="word-card"
            :to="`/words/${encodeURIComponent(item.id || item.word)}`"
          >
            <div class="badge" v-if="item.badge">{{ item.badge }}</div>
            <h3>{{ item.word }}</h3>
            <div class="meta">
              <span class="tag">{{ item.category || '未分类' }}</span>
              <span class="count">{{ item.count }} 次出现</span>
            </div>
          </RouterLink>
          <div v-if="!pagedWords.length && !loading" class="word-empty">暂无数据</div>
        </div>
      </section>

      <PoemPagination
        :page="state.page"
        :size="state.size"
        :total="effectiveTotal"
        @update:page="handlePageChange"
        @change="handlePageChange"
      />
    </main>
  </div>
</template>

<style scoped>
.word-page {
  background: #f8fafc;
  min-height: 100vh;
}

.word-hero {
  background: linear-gradient(120deg, #8c1515, #2e2d29);
  color: white;
  padding: 2.5rem 1rem;
}

.word-hero__inner {
  max-width: 1380px;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: flex-end;
  gap: 1.5rem;
}

.hero-kicker {
  text-transform: uppercase;
  letter-spacing: 0.2em;
  font-size: 0.75rem;
  opacity: 0.8;
  margin-bottom: 0.6rem;
}

.word-hero h1 {
  font-size: clamp(2rem, 3vw, 2.8rem);
  font-weight: 900;
  letter-spacing: 0.01em;
}

.hero-desc {
  color: #e5e7eb;
  margin-top: 0.4rem;
  max-width: 720px;
}

.word-main {
  max-width: 1380px;
  margin: 0 auto;
  padding: 2.5rem 1rem 4rem;
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
}

.word-breadcrumb {
  display: flex;
  align-items: center;
  gap: 0.45rem;
  font-size: 0.9rem;
  color: #6b7280;
}
.word-breadcrumb a {
  color: #6b7280;
  text-decoration: none;
}
.word-breadcrumb a:hover {
  color: var(--stanford-red);
}
.word-breadcrumb .current {
  color: var(--stanford-black);
  font-weight: 800;
}

.hero-tabs {
  display: flex;
  gap: 0.6rem;
  flex-wrap: wrap;
}

.hero-tab {
  padding: 0.55rem 1rem;
  border-radius: 999px;
  border: 1px solid #e5e7eb;
  background: #f8fafc;
  color: #374151;
  font-weight: 700;
  font-size: 0.9rem;
  transition: all 0.16s ease;
}

.hero-tab:hover {
  border-color: #8c1515;
  color: #8c1515;
}

.hero-tab.active {
  background: #8c1515;
  color: #fff;
  border-color: #8c1515;
  box-shadow: 0 6px 18px -12px rgba(140, 21, 21, 0.6);
}

.word-hero-card {
  border: 1px solid #e5e7eb;
  border-radius: 10px;
  overflow: hidden;
  background: #fff;
  box-shadow: 0 10px 24px -16px rgba(0, 0, 0, 0.1);
}

.word-filters {
  display: grid;
  grid-template-columns: 1.3fr 1fr;
  gap: 1rem;
  align-items: center;
  margin-top: 0.6rem;
}

.search-box {
  display: flex;
  align-items: center;
  gap: 0.6rem;
  background: white;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  padding: 0.55rem 0.8rem;
  box-shadow: 0 10px 18px -18px rgba(0, 0, 0, 0.12);
}

.search-box input {
  flex: 1;
  border: none;
  outline: none;
  font-size: 1rem;
}

.filter-selects {
  display: flex;
  gap: 1rem;
  flex-wrap: wrap;
  justify-content: flex-end;
}

.filter-selects label {
  display: flex;
  align-items: center;
  gap: 0.35rem;
  font-weight: 700;
  color: #374151;
}

.filter-selects select {
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  padding: 0.45rem 0.75rem;
  background: #fff;
}

.word-loading {
  text-align: center;
  padding: 1.5rem;
  color: #6b7280;
}

.word-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
  gap: 1rem;
}

.word-card {
  position: relative;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  padding: 1rem;
  background: white;
  box-shadow: 0 8px 20px -18px rgba(0, 0, 0, 0.12);
  transition: border-color 0.18s ease, box-shadow 0.18s ease, transform 0.12s ease;
}

.word-card:hover {
  border-color: #8c1515;
  box-shadow: 0 10px 18px -14px rgba(140, 21, 21, 0.16);
  transform: translateY(-2px);
}

.badge {
  position: absolute;
  top: 0.5rem;
  right: 0.5rem;
  background: #fee2e2;
  color: #8c1515;
  font-weight: 800;
  font-size: 0.75rem;
  padding: 0.2rem 0.5rem;
  border-radius: 6px;
}

.word-card h3 {
  font-size: 1.4rem;
  font-weight: 900;
  font-family: var(--font-serif);
  margin-bottom: 0.4rem;
  color: var(--stanford-black);
}

.meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
  color: #6b7280;
  font-size: 0.9rem;
}

.tag {
  background: #f3f4f6;
  padding: 0.2rem 0.55rem;
  border-radius: 6px;
  font-weight: 700;
}

.count {
  font-family: var(--font-mono);
}

.word-empty {
  text-align: center;
  color: #9ca3af;
  grid-column: 1 / -1;
  padding: 1rem 0;
}

@media (max-width: 900px) {
  .word-filters {
    grid-template-columns: 1fr;
  }
  .filter-selects {
    justify-content: flex-start;
  }
}
</style>
