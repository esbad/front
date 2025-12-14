<script setup>
import { computed, reactive, ref, watch, onMounted } from 'vue'
import PoemPagination from '@/components/poem/PoemPagination.vue'
import RegionalWordCloud from '@/components/words/RegionalWordCloud.vue'
import { getWordList } from '@/api/words'

const tabs = ['全库高频词', '绍兴·意象分布', '唐代·情感色谱']
const activeTab = ref(tabs[0])

const state = reactive({
  keyword: '',
  category: '全部',
  sort: 'freq', // freq | pinyin -> 后端 freq_desc / pinyin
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
  { word: '江南', pinyin: 'jiāng nán', count: 450, category: '地名' },
  { word: '梅花', pinyin: 'méi huā', count: 180, category: '自然' },
  { word: '流水', pinyin: 'liú shuǐ', count: 500, category: '自然' },
  { word: '青山', pinyin: 'qīng shān', count: 420, category: '自然' },
  { word: '白云', pinyin: 'bái yún', count: 310, category: '自然' },
  { word: '春色', pinyin: 'chūn sè', count: 220, category: '时令' },
  { word: '归去', pinyin: 'guī qù', count: 160, category: '情感' },
  { word: '寂寞', pinyin: 'jì mò', count: 140, category: '情感' },
  { word: '何处', pinyin: 'hé chù', count: 300, category: '情感' },
  { word: '当年', pinyin: 'dāng nián', count: 110, category: '时间' },
  { word: '万里', pinyin: 'wàn lǐ', count: 290, category: '地名' }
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
      // 默认按频次高到低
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
    // 保持 fallback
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
      <RouterLink to="/" class="word-back">
        <span class="double-arrow">«</span>
        返回首页
      </RouterLink>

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
  font-weight: 800;
  letter-spacing: 0.02em;
}

.hero-desc {
  margin-top: 0.6rem;
  max-width: 620px;
  color: rgba(255, 255, 255, 0.88);
  line-height: 1.6;
}

.hero-tabs {
  display: flex;
  gap: 0.8rem;
  flex-wrap: wrap;
  justify-content: flex-end;
}

.hero-tab {
  padding: 0.65rem 1rem;
  border-radius: 8px;
  border: 1px solid rgba(255, 255, 255, 0.25);
  background: rgba(255, 255, 255, 0.1);
  color: white;
  font-weight: 700;
  transition: all 0.18s ease;
}

.hero-tab:hover {
  border-color: white;
  background: rgba(255, 255, 255, 0.16);
}

.hero-tab.active {
  background: white;
  color: #8c1515;
  border-color: white;
}

.hero-tabs--inline {
  justify-content: flex-start;
  margin: 0.4rem 0 0.6rem;
}

.word-main {
  max-width: 1380px;
  margin: 0 auto;
  padding: 3rem 1rem 4rem;
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
}

.word-back {
  display: inline-flex;
  align-items: center;
  gap: 0.4rem;
  width: 100%;
  box-sizing: border-box;
  justify-content: flex-start;
  margin-bottom: 0.3rem;
  padding: 0.55rem 0.9rem;
  border-radius: 8px;
  color: #9ca3af;
  background: #f3f4f6;
  border: 1px solid #e5e7eb;
  font-weight: 700;
  transition: all 0.18s ease;
}

.word-back:hover {
  color: var(--stanford-black);
  border-color: #d1d5db;
  background: #e5e7eb;
}

.double-arrow {
  font-size: 0.9rem;
  line-height: 1;
}

.word-hero-card {
  background: white;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  padding: 1.4rem;
  box-shadow: 0 8px 20px -12px rgba(0, 0, 0, 0.12);
}

.word-top5 h3 {
  font-weight: 800;
  color: var(--stanford-black);
  margin-bottom: 0.9rem;
}

.word-top5 ul {
  display: flex;
  flex-direction: column;
  gap: 0.8rem;
}

.top5-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 700;
  color: #374151;
}

.bar {
  background: #f3f4f6;
  height: 8px;
  border-radius: 999px;
  overflow: hidden;
}

.bar-fill {
  background: #8c1515;
  height: 100%;
  border-radius: 999px;
  opacity: 0.85;
}

.insight {
  margin-top: 0.8rem;
  background: #fef2f2;
  border: 1px solid #fee2e2;
  padding: 0.75rem;
  border-radius: 6px;
  color: #7f1d1d;
  font-size: 0.9rem;
}

.word-filters {
  display: flex;
  flex-wrap: wrap;
  gap: 1rem;
  justify-content: space-between;
  align-items: center;
  background: white;
  border: 1px solid #e5e7eb;
  padding: 1rem 1.2rem;
  border-radius: 8px;
  box-shadow: 0 8px 20px -12px rgba(0, 0, 0, 0.06);
  position: sticky;
  top: 1rem;
  z-index: 10;
}

.search-box {
  display: inline-flex;
  align-items: center;
  gap: 0.6rem;
  padding: 0.55rem 0.75rem;
  background: #f9fafb;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  flex: 1 1 280px;
}

.search-box input {
  border: none;
  background: transparent;
  width: 100%;
  font-size: 0.95rem;
  outline: none;
}

.filter-selects {
  display: flex;
  align-items: center;
  gap: 0.8rem;
  flex-wrap: wrap;
}

.filter-selects label {
  display: flex;
  align-items: center;
  gap: 0.4rem;
  font-size: 0.95rem;
  color: #4b5563;
  font-weight: 700;
}

.filter-selects select {
  border: 1px solid #d1d5db;
  background: white;
  padding: 0.45rem 0.75rem;
  border-radius: 6px;
  font-weight: 600;
  color: #374151;
}

.word-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
  gap: 1rem;
  margin-top: 0.5rem;
}

.word-card {
  position: relative;
  background: white;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  padding: 1rem;
  box-shadow: 0 10px 20px -12px rgba(0, 0, 0, 0.12);
  transition: all 0.2s ease;
}

.word-card:hover {
  transform: translateY(-4px);
  border-color: #8c1515;
  box-shadow: 0 14px 24px -14px rgba(140, 21, 21, 0.2);
}
.word-loading,
.word-empty {
  text-align: center;
  padding: 1.5rem 0;
  color: #9ca3af;
}

.badge {
  position: absolute;
  top: 10px;
  right: 10px;
  background: #fef2f2;
  color: #8c1515;
  padding: 0.2rem 0.5rem;
  font-size: 0.7rem;
  font-weight: 800;
  border-radius: 4px;
  border: 1px solid #fca5a5;
}

.word-card h3 {
  font-size: 1.6rem;
  font-weight: 800;
  color: var(--stanford-black);
  margin-bottom: 0.2rem;
}

.pinyin {
  color: #9ca3af;
  font-size: 0.85rem;
  margin-bottom: 0.8rem;
}

.meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 0.85rem;
  color: #4b5563;
}

.tag {
  background: #f3f4f6;
  border: 1px solid #e5e7eb;
  padding: 0.25rem 0.6rem;
  border-radius: 999px;
  font-weight: 700;
}

.count {
  font-weight: 800;
  color: #8c1515;
}

@media (max-width: 1023px) {
  .word-hero__inner {
    flex-direction: column;
    align-items: flex-start;
  }

  .word-filters {
    position: static;
  }
}

@media (min-width: 1024px) {
  .word-hero-grid {
    grid-template-columns: 2fr 1fr;
    align-items: start;
  }
}
</style>
