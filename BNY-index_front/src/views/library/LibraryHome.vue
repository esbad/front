<script setup>
import { computed, onMounted, ref } from 'vue'
import { RouterLink, useRouter } from 'vue-router'
import { getPortalDashboard } from '@/api/library/portal'

const router = useRouter()

const searchType = ref('all')
const searchKeyword = ref('')
const loading = ref(false)
const errorMsg = ref('')

const fallbackData = {
  stats: {
    poemCount: 48932,
    poetCount: 2540,
    locationCount: 182,
    wordCount: 12000
  },
  dailyRecommend: {
    poem: {
      id: 1001,
      title: '梦游天姥吟留别',
      author: '李白',
      dynasty: '唐',
      category: '七言古诗',
      contentSnippet: ['海客谈瀛洲，烟涛微茫信难求。', '越人语天姥，云霞明灭或可睹。', '天姥连天向天横，势拔五岳掩赤城。', '......'],
      background: '此诗作于李白出翰林之后，通过梦游天姥山的奇幻描写，抒写对现实的不满与自由理想。'
    },
    poet: {
      id: 5,
      name: '李白',
      dynasty: '唐',
      avatarUrl: 'https://oss.example.com/images/poet/libai.jpg',
      description: '字太白，号青莲居士，是唐代伟大的浪漫主义诗人，以想象瑰丽、语言奔放著称。',
      poemCount: 1105
    }
  },
  hotSearches: [
    { keyword: '明月', type: 'word', targetId: 502 },
    { keyword: '天姥山', type: 'location', targetId: 1 },
    { keyword: '谢灵运', type: 'poet', targetId: 12 }
  ],
  scenicSpots: [
    {
      id: 1,
      name: '天姥山',
      address: '绍兴·新昌',
      coverImage: 'https://oss.example.com/images/loc/tianmu.jpg',
      highlight: '李白《梦游天姥吟留别》所吟咏之地'
    },
    {
      id: 2,
      name: '剡溪',
      address: '绍兴·嵊州',
      coverImage: 'https://oss.example.com/images/loc/shanxi.jpg',
      highlight: '晋唐名士隐逸之地，山水清绝'
    },
    {
      id: 3,
      name: '会稽山',
      address: '绍兴·嵊州',
      coverImage: 'https://oss.example.com/images/loc/shanxi.jpg',
      highlight: '晋唐名士隐逸之地，山水清绝'
    }
  ],
  dailyWord: {
    id: 502,
    name: '明月',
    pinyin: 'míng yuè',
    category: '自然意象',
    summary: '指明亮的月亮。在古诗文中，常作为思乡、怀人、高洁志向的寄托。'
  },
  featuredQuotes: [
    {
      id: 101,
      quote: '湖月照我影，送我至剡溪。',
      author: '李白',
      sourceTitle: '梦游天姥吟留别',
      poemId: 1001
    },
    {
      id: 102,
      quote: '野旷天低树，江清月近人。',
      author: '孟浩然',
      sourceTitle: '宿建德江',
      poemId: 1012
    }
  ]
}

const dashboard = ref(JSON.parse(JSON.stringify(fallbackData)))

const formatNumber = (value) => {
  const num = Number(value)
  if (!Number.isFinite(num)) return value || '0'
  return new Intl.NumberFormat('zh-CN').format(num)
}

const mergeDashboard = (payload = {}) => {
  // 提取后端返回的 dailyWord，如果没有则为空对象
  const incomingWord = payload.dailyWord || {}

  return {
    stats: { ...fallbackData.stats, ...(payload.stats || {}) },
    dailyRecommend: {
      poem: { ...fallbackData.dailyRecommend.poem, ...(payload.dailyRecommend?.poem || {}) },
      poet: { ...fallbackData.dailyRecommend.poet, ...(payload.dailyRecommend?.poet || {}) }
    },
    hotSearches: payload.hotSearches?.length ? payload.hotSearches : fallbackData.hotSearches,
    scenicSpots: payload.scenicSpots?.length ? payload.scenicSpots : fallbackData.scenicSpots,
    
    // ✅ 修复重点在这里
    dailyWord: {
      ...fallbackData.dailyWord, // 1. 先铺底数据
      ...incomingWord,           // 2. 覆盖同名字段 (如 id, category, pinyin)
      
      // 3. 手动映射不同名的字段
      // 如果后端有 word，就用 word 作为 name；否则保持原有的 name
      name: incomingWord.word || fallbackData.dailyWord.name,
      
      // 如果后端有 definition，就用 definition 作为 summary
      summary: incomingWord.definition || fallbackData.dailyWord.summary
    },
    
    featuredQuotes: payload.featuredQuotes?.length ? payload.featuredQuotes : fallbackData.featuredQuotes
  }
}

const stats = computed(() => dashboard.value.stats || {})
const dailyPoem = computed(() => dashboard.value.dailyRecommend?.poem || {})
const dailyPoet = computed(() => dashboard.value.dailyRecommend?.poet || {})
const hotSearches = computed(() => dashboard.value.hotSearches || [])
const scenicSpots = computed(() => dashboard.value.scenicSpots || [])
const dailyWord = computed(() => dashboard.value.dailyWord || {})
const featuredQuotes = computed(() => dashboard.value.featuredQuotes || [])
const visibleQuotes = computed(() => featuredQuotes.value.slice(0, 2))

const buildQuoteLink = (quote) => {
  if (!quote?.poemId) return '/poems'
  return {
    path: `/poems/${quote.poemId}`,
    query: quote?.quote ? { highlight: quote.quote } : {}
  }
}

const poemLines = computed(() => {
  const snippet = dailyPoem.value.contentSnippet
  if (Array.isArray(snippet) && snippet.length) return snippet
  if (typeof snippet === 'string') {
    return snippet
      .split(/\r?\n/)
      .map((line) => line.trim())
      .filter(Boolean)
  }
  return []
})

const fetchDashboard = async () => {
  loading.value = true
  errorMsg.value = ''
  try {
    const res = await getPortalDashboard()
    const data = res?.data?.data || res?.data || res
    dashboard.value = mergeDashboard(data || {})
  } catch (error) {
    console.error('加载门户数据失败', error)
    dashboard.value = mergeDashboard({})
    errorMsg.value = '数据加载暂时不可用，已展示示例内容。'
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  const keyword = searchKeyword.value.trim()
  if (!keyword) return

  const pathMap = {
    all: '/poems',
    poem: '/poems',
    poet: '/poets',
    quote: '/quotes',
    word: '/words',
    location: '/landscapes'
  }

  router.push({ path: pathMap[searchType.value] || '/poems', query: { keyword } })
}

const handleHotSearch = (item) => {
  if (!item) return
  const { type, targetId, keyword } = item

  const detailMap = {
    poem: '/poems',
    poet: '/poets',
    word: '/words',
    location: '/landscapes'
  }

  if (targetId) {
    router.push({ path: `${detailMap[type] || '/poems'}/${targetId}` })
    return
  }

  const listMap = {
    poem: '/poems',
    poet: '/poets',
    word: '/words',
    location: '/landscapes'
  }

  router.push({ path: listMap[type] || '/poems', query: keyword ? { keyword } : {} })
}

onMounted(fetchDashboard)
</script>

<template>
  <div class="library-page" :aria-busy="loading">
    <header class="hero">
      <div class="hero-overlay"></div>
      <div class="hero-inner container">
        <div class="hero-brand">
          <h1>浙东唐诗之路 <span class="dot">·</span> 数字文献库</h1>
          <p>
            收录 <strong>{{ formatNumber(stats.poemCount) }}</strong> 篇诗文，关联
            <strong>{{ formatNumber(stats.poetCount) }}</strong> 位诗人，覆盖
            <strong>{{ formatNumber(stats.locationCount) }}</strong> 处风景足迹，词条
            <strong>{{ formatNumber(stats.wordCount) }}</strong> 条。
          </p>
          <form class="hero-actions" @submit.prevent="handleSearch">
            <select v-model="searchType" aria-label="搜索范围">
              <option value="all">全部内容</option>
              <option value="poem">诗文标题</option>
              <option value="poet">诗人姓名</option>
              <option value="quote">名句摘录</option>
              <option value="word">文辞词条</option>
              <option value="location">风景名胜</option>
            </select>
            <input v-model="searchKeyword" type="text" placeholder="请输入关键词，如：明月、李白、天姥山..." />
            <button class="btn-primary" type="submit">
              <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path stroke-linecap="round" stroke-linejoin="round" d="M21 21l-6-6m2-5a7 7 0 1 1-14 0 7 7 0 0 1 14 0z" />
              </svg>
              搜索
            </button>
          </form>
          <div v-if="hotSearches.length" class="hot-searches">
            <span class="label">热搜：</span>
            <button
              v-for="tag in hotSearches"
              :key="tag.keyword + (tag.targetId || '')"
              type="button"
              class="hot-tag"
              @click="handleHotSearch(tag)"
            >
              {{ tag.keyword }}
            </button>
          </div>
          <p v-if="loading" class="data-hint">数据更新中...</p>
          <p v-else-if="errorMsg" class="data-hint">{{ errorMsg }}</p>
        </div>
      </div>
    </header>

    <nav class="subnav">
      <div class="container subnav-inner">
        <span class="subnav-label">诗文数据库</span>
        <div class="subnav-links">
          <RouterLink to="/poems" class="subnav-link">诗文检索</RouterLink>
          <RouterLink to="/poets" class="subnav-link">诗人辞典</RouterLink>
          <RouterLink to="/quotes" class="subnav-link">名句摘录</RouterLink>
          <RouterLink to="/words" class="subnav-link">文辞解析</RouterLink>
          <RouterLink to="/landscapes" class="subnav-link">风景名胜</RouterLink>
          <RouterLink to="/classics" class="subnav-link">经典文献</RouterLink>
        </div>
      </div>
    </nav>

    <main class="content">
      <div class="container">
        <nav class="library-breadcrumb">
          <RouterLink to="/">首页</RouterLink>
          <span>/</span>
          <span class="current">诗文数据库</span>
        </nav>
      </div>

      <section class="section container">
        <div class="grid two-cols">
          <div class="card">
            <div class="section-head">
              <div class="marker"></div>
              <h2>每日一诗</h2>
              <RouterLink to="/poems" class="more">浏览全部 →</RouterLink>
            </div>
            <div class="card-body featured">
              <div class="poem-preview">
                <div class="vertical-text">
                  <p v-for="(line, idx) in poemLines" :key="idx">{{ line }}</p>
                </div>
              </div>
              <div class="poem-info">
                <span class="eyebrow">Featured Poem</span>
                <h3>{{ dailyPoem.title }}</h3>
                <p class="meta">{{ dailyPoem.dynasty }} · {{ dailyPoem.author }} · {{ dailyPoem.category }}</p>
                <p class="summary">{{ dailyPoem.background }}</p>
                <RouterLink v-if="dailyPoem.id" :to="`/poems/${dailyPoem.id}`" class="btn-dark">阅读全文</RouterLink>
              </div>
            </div>
          </div>

          <div class="card">
            <div class="section-head">
              <h2>诗人聚焦</h2>
              <RouterLink to="/poets" class="more">更多诗人 →</RouterLink>
            </div>
            <div class="poet-focus">
              <div class="poet-hero" :style="dailyPoet.avatarUrl ? { backgroundImage: `url(${dailyPoet.avatarUrl})` } : null">
                <div class="poet-hero-overlay"></div>
                <div class="poet-hero-text">
                  <h3>{{ dailyPoet.name }}</h3>
                  <p class="years">{{ dailyPoet.dynasty }}</p>
                </div>
              </div>
              <p class="poet-desc">{{ dailyPoet.description }}</p>
              <div class="poet-stats">
                <div>
                  <div class="stat-value">{{ formatNumber(dailyPoet.poemCount) }}</div>
                  <div class="stat-label">收录诗文</div>
                </div>
                <div>
                  <div class="stat-value">{{ dailyPoet.dynasty || '—' }}</div>
                  <div class="stat-label">所属朝代</div>
                </div>
              </div>
              <RouterLink v-if="dailyPoet.id" :to="`/poets/${dailyPoet.id}`" class="poet-link">查看诗人</RouterLink>
            </div>
          </div>
        </div>
      </section>

      <section class="section container">
        <div class="section-head">
          <div class="marker"></div>
          <h2>行迹 · 风景名胜</h2>
          <RouterLink to="/landscapes" class="more">查看地图 →</RouterLink>
        </div>
        <div class="grid three-cols">
          <div v-for="spot in scenicSpots" :key="spot.id || spot.name" class="spot-card">
            <div class="spot-bg" :style="{ backgroundImage: `url(${spot.coverImage})` }"></div>
            <div class="spot-info">
              <span class="pill">{{ spot.address }}</span>
              <h3>{{ spot.name }}</h3>
              <p>{{ spot.highlight }}</p>
              <RouterLink v-if="spot.id" :to="`/landscapes/${spot.id}`" class="spot-link">了解更多 →</RouterLink>
            </div>
          </div>
        </div>
      </section>

      <section class="section container">
        <div class="grid two-col-split">
          <div class="card">
            <div class="section-head">
              <h2>文辞推荐</h2>
              <RouterLink to="/words" class="more">词条大全 →</RouterLink>
            </div>

            <div class="word-feature">
              <div class="word-title-block">
                <div class="word-heading">
                  <h3>{{ dailyWord.name }}</h3>
                  <span class="pinyin">{{ dailyWord.pinyin }}</span>
                  <span v-if="dailyWord.category" class="word-tag">{{ dailyWord.category }}</span>
                </div>
              </div>

              <p class="word-desc">{{ dailyWord.summary }}</p>
              <RouterLink v-if="dailyWord.id" :to="`/words/${dailyWord.id}`" class="btn-dark">查看词条</RouterLink>
            </div>
          </div>

          <div class="card">
            <div class="section-head">
              <h2>名句摘录</h2>
              <RouterLink to="/quotes" class="more">更多名句 →</RouterLink>
            </div>

            <div class="quote-list">
              <div
                v-for="(quote, idx) in visibleQuotes"
                :key="quote.id || idx"
                class="quote-card"
                :class="{ primary: idx === 0 }"
              >
                <p class="quote-text">“{{ quote.quote || quote.content }}”</p>
                <div class="quote-meta">
                  <span>{{ quote.author || quote.poet || '佚名' }}</span>
                  <span>{{ quote.sourceTitle }}</span>
                </div>
                <RouterLink v-if="quote.poemId" :to="buildQuoteLink(quote)" class="quote-link">查看原文</RouterLink>
              </div>
            </div>
          </div>
        </div>
      </section>
    </main>

    <section class="stats">
      <div class="container">
        <div class="grid four-cols">
          <div class="stat-block">
            <div class="stat-number">{{ formatNumber(stats.poemCount) }}</div>
            <div class="stat-caption">收录诗文</div>
          </div>
          <div class="stat-block">
            <div class="stat-number">{{ formatNumber(stats.poetCount) }}</div>
            <div class="stat-caption">关联诗人</div>
          </div>
          <div class="stat-block">
            <div class="stat-number">{{ formatNumber(stats.locationCount) }}</div>
            <div class="stat-caption">风景足迹</div>
          </div>
          <div class="stat-block">
            <div class="stat-number">{{ formatNumber(stats.wordCount) }}</div>
            <div class="stat-caption">词条数量</div>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<style scoped>
:root {
  --stanford-red: #8c1515;
  --stanford-black: #2e2d29;
  --stanford-grey: #4d4f53;
  --paper-bg: #f9f9f7;
  --font-serif: 'Source Serif 4', 'Noto Serif SC', serif;
  --font-sans: 'Source Sans 3', 'Noto Sans SC', system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
}

.library-page {
  font-family: var(--font-sans);
  color: var(--stanford-black);
  background: #fff;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 1.25rem;
}

.hero {
  position: relative;
  background: #121212 url('https://images.unsplash.com/photo-1470246973918-29a93221c455?q=80&w=2070&auto=format&fit=crop')
    center/cover no-repeat;
  padding: 2.75rem 0;
  color: #fff;
  overflow: hidden;
}

.hero-overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, rgba(18, 18, 18, 0.85), rgba(18, 18, 18, 0.65));
}

.hero-inner {
  position: relative;
  z-index: 1;
  padding-top: 1.25rem;
}

.hero-brand h1 {
  font-family: var(--font-serif);
  font-size: clamp(32px, 4vw, 46px);
  font-weight: 900;
  margin-bottom: 1rem;
}

.hero-brand .dot {
  color: var(--stanford-red);
  font-weight: 700;
}

.hero-brand p {
  color: #e5e7eb;
  font-size: 1rem;
  line-height: 1.6;
  margin-bottom: 1.5rem;
}

.hero-brand strong {
  color: #fff;
}

.hero-actions {
  display: flex;
  gap: 0.75rem;
  align-items: center;
  background: rgba(255, 255, 255, 0.05);
  padding: 0.75rem;
  border-radius: 6px;
  backdrop-filter: blur(6px);
}

.hero-actions select,
.hero-actions input {
  background: rgba(255, 255, 255, 0.1);
  color: #fff;
  border: 1px solid rgba(255, 255, 255, 0.2);
  padding: 0.65rem 0.85rem;
  border-radius: 4px;
  outline: none;
}

.hero-actions input {
  flex: 1;
  min-width: 280px;
}

.hero-actions input::placeholder {
  color: #cbd5e1;
}

.btn-primary {
  display: inline-flex;
  align-items: center;
  gap: 0.35rem;
  background: var(--stanford-red);
  color: #fff;
  border: none;
  border-radius: 4px;
  padding: 0.7rem 1.1rem;
  font-weight: 700;
  cursor: pointer;
  transition: background 0.2s ease;
}

.btn-primary:hover {
  background: #741111;
}

.hot-searches {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  flex-wrap: wrap;
  margin-top: 0.75rem;
}

.hot-searches .label {
  color: #cbd5e1;
  font-size: 0.9rem;
}

.hot-tag {
  background: rgba(255, 255, 255, 0.08);
  border: 1px solid rgba(255, 255, 255, 0.25);
  color: #fff;
  border-radius: 999px;
  padding: 0.25rem 0.75rem;
  font-size: 0.9rem;
  cursor: pointer;
  transition: all 0.2s ease;
}

.hot-tag:hover {
  background: rgba(255, 255, 255, 0.18);
  border-color: #fff;
}

.data-hint {
  color: #f59e0b;
  margin-top: 0.5rem;
  font-size: 0.9rem;
}

.subnav {
  border-bottom: 1px solid #e5e7eb;
  background: #fff;
  position: sticky;
  top: 0;
  z-index: 10;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04);
}

.library-breadcrumb {
  display: flex;
  align-items: center;
  gap: 0.45rem;
  font-size: 0.9rem;
  color: #6b7280;
  padding: 1.2rem 0 0.4rem;
}
.library-breadcrumb a {
  color: #6b7280;
  text-decoration: none;
}
.library-breadcrumb a:hover {
  color: var(--stanford-red);
}
.library-breadcrumb .current {
  color: var(--stanford-black);
  font-weight: 800;
}

.subnav-inner {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 64px;
}

.subnav-label {
  font-weight: 800;
  color: var(--stanford-red);
  letter-spacing: 0.08em;
}

.subnav-links {
  display: flex;
  gap: 1rem;
}

.subnav-link {
  color: var(--stanford-black);
  font-weight: 600;
  text-decoration: none;
  padding-bottom: 4px;
  border-bottom: 2px solid transparent;
  transition: color 0.2s ease, border-color 0.2s ease;
}

.subnav-link:hover {
  color: var(--stanford-red);
  border-color: var(--stanford-red);
}

.content {
  background: #fff;
}

.section {
  padding: 2rem 0;
}

.grid {
  display: grid;
  gap: 1.5rem;
}

.two-cols {
  grid-template-columns: repeat(2, minmax(0, 1fr));
}

.three-cols {
  grid-template-columns: repeat(3, minmax(0, 1fr));
}

.four-cols {
  grid-template-columns: repeat(4, minmax(0, 1fr));
}

.two-col-split {
  grid-template-columns: repeat(2, minmax(0, 1fr));
}

.card {
  background: #fff;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  padding: 1rem 1rem 1.1rem;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.section-head {
  display: flex;
  align-items: center;
  gap: 0.75rem;
  margin-bottom: 1rem;
  padding-bottom: 0.5rem;
  border-bottom: 1px solid #e5e7eb;
}

.section-head .marker {
  width: 6px;
  height: 24px;
  background: var(--stanford-red);
}

.section-head h2 {
  font-family: var(--font-serif);
  font-size: 1.2rem;
  font-weight: 800;
  margin: 0;
}

.more {
  margin-left: auto;
  color: var(--stanford-red);
  font-weight: 700;
  font-size: 0.9rem;
  text-decoration: none;
}

.more:hover {
  text-decoration: underline;
}

.card-body.featured {
  display: grid;
  grid-template-columns: 1fr 1.1fr;
  gap: 1.2rem;
}

.poem-preview {
  background: var(--paper-bg);
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  padding: 1rem;
}

.vertical-text {
  writing-mode: vertical-rl;
  text-orientation: mixed;
  letter-spacing: 0.18em;
  font-family: var(--font-serif);
  line-height: 1.6;
}

.poem-info .eyebrow {
  color: var(--stanford-red);
  font-size: 0.75rem;
  letter-spacing: 0.08em;
  text-transform: uppercase;
}

.poem-info h3 {
  margin: 0.3rem 0;
  font-family: var(--font-serif);
  font-size: 1.6rem;
}

.poem-info .meta {
  color: #6b7280;
  margin-bottom: 0.75rem;
}

.summary {
  color: #4b5563;
  line-height: 1.6;
  margin-bottom: 1rem;
}

.btn-dark {
  display: inline-flex;
  padding: 0.55rem 0.95rem;
  background: var(--stanford-black);
  color: #fff;
  text-decoration: none;
  font-weight: 700;
  border-radius: 4px;
}

.poet-focus {
  background: #0f172a;
  color: #fff;
  border-radius: 6px;
  overflow: hidden;
  position: relative;
}

.poet-hero {
  position: relative;
  height: 150px;
  background: url('https://images.unsplash.com/photo-1526487222108-7a56133df716?q=80&w=1887&auto=format&fit=crop')
    center/cover no-repeat;
}

.poet-hero-overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, rgba(0, 0, 0, 0.1), rgba(0, 0, 0, 0.65));
}

.poet-hero-text {
  position: absolute;
  bottom: 12px;
  left: 14px;
}

.poet-hero-text h3 {
  margin: 0;
  font-family: var(--font-serif);
  font-size: 1.4rem;
  color: #fff;
}

.poet-hero-text .years {
  margin: 0;
  color: #e5e7eb;
}

.poet-desc {
  margin: 0.65rem 0.85rem 0.4rem;
  color: #e5e7eb;
}

.poet-stats {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 0.85rem;
  padding: 0.6rem 0.85rem 0.85rem;
}

.stat-value {
  font-size: 1.3rem;
  font-weight: 800;
}

.stat-label {
  color: #9ca3af;
  font-size: 0.85rem;
}

.poet-link {
  display: inline-flex;
  align-items: center;
  gap: 0.25rem;
  background: var(--stanford-red);
  color: #fff;
  text-decoration: none;
  font-weight: 700;
  border-radius: 4px;
  padding: 0.45rem 0.9rem;
  margin: 0 1rem 1rem;
}

.poet-link:hover {
  background: #741111;
}

.spot-card {
  position: relative;
  border-radius: 6px;
  overflow: hidden;
  min-height: 240px;
  color: #fff;
}

.spot-bg {
  position: absolute;
  inset: 0;
  background-size: cover;
  background-position: center;
  transition: transform 0.4s ease;
}

.spot-card:hover .spot-bg {
  transform: scale(1.05);
}

.spot-info {
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, rgba(0, 0, 0, 0.68), transparent 40%, rgba(0, 0, 0, 0.85));
  padding: 1rem;
  display: flex;
  flex-direction: column;
  justify-content: flex-end;
  gap: 0.3rem;
}

.pill {
  align-self: flex-start;
  background: rgba(255, 255, 255, 0.12);
  border: 1px solid rgba(255, 255, 255, 0.2);
  border-radius: 999px;
  padding: 0.25rem 0.65rem;
  font-weight: 700;
  font-size: 0.8rem;
}

.spot-info h3 {
  font-family: var(--font-serif);
  margin: 0;
  font-size: 1.4rem;
}

.spot-info p {
  margin: 0;
  color: #e5e7eb;
  line-height: 1.5;
}

.spot-link {
  display: inline-flex;
  align-items: center;
  gap: 0.25rem;
  color: #e5e7eb;
  font-weight: 700;
  text-decoration: none;
  margin-top: 0.4rem;
}

.spot-link:hover {
  color: #fff;
}

.word-feature {
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  padding: 0.9rem 1rem;
  background: #fff;
}

.word-title-block {
  display: flex;
  flex-direction: column;
  gap: 0.45rem;
  margin-bottom: 0.35rem;
}

.word-heading {
  display: flex;
  align-items: center;
  gap: 0.65rem;
}

.word-heading h3 {
  font-family: var(--font-serif);
  font-size: 2rem;
  margin: 0;
}

.pinyin {
  color: #9ca3af;
  font-size: 1rem;
}

.word-tag {
  margin-left: auto;
  background: #fef2f2;
  color: var(--stanford-red);
  border: 1px solid #fecaca;
  padding: 0.2rem 0.55rem;
  border-radius: 999px;
  font-size: 0.82rem;
  font-weight: 700;
}

.word-desc {
  color: #4b5563;
  line-height: 1.6;
  font-size: 0.95rem;
}

.word-feature .btn-dark {
  margin-top: 0.65rem;
}

.quote-list {
  display: flex;
  flex-direction: column;
  gap: 0.65rem;
}

.quote-card {
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  padding: 0.75rem 0.85rem;
  background: #fff;
  transition: box-shadow 0.2s ease, border-color 0.2s ease;
}
.quote-card.primary {
  border-left: 4px solid var(--stanford-red);
}
.quote-card:hover {
  border-color: var(--stanford-red);
  box-shadow: 0 10px 18px -14px rgba(0, 0, 0, 0.18);
}

.quote-text {
  font-family: var(--font-serif);
  font-size: 1rem;
  color: var(--stanford-black);
  margin-bottom: 0.35rem;
}

.quote-meta {
  display: flex;
  justify-content: space-between;
  color: #6b7280;
  font-size: 0.82rem;
}

.quote-link {
  margin-top: 0.35rem;
  display: inline-flex;
  color: var(--stanford-red);
  font-weight: 700;
  text-decoration: none;
  font-size: 0.85rem;
}

.quote-link:hover {
  text-decoration: underline;
}

.stats {
  background: #f9fafb;
  border-top: 1px solid #e5e7eb;
  border-bottom: 1px solid #e5e7eb;
  padding: 2.5rem 0;
}

.stat-block {
  text-align: center;
}

.stat-number {
  font-family: var(--font-serif);
  font-size: 2.2rem;
  font-weight: 900;
  color: var(--stanford-black);
  margin-bottom: 0.25rem;
}

.stat-caption {
  font-size: 0.75rem;
  letter-spacing: 0.08em;
  color: #9ca3af;
  text-transform: uppercase;
}

@media (max-width: 1024px) {
  .two-cols {
    grid-template-columns: 1fr;
  }
  .three-cols {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
  .featured {
    grid-template-columns: 1fr;
  }
  .two-col-split {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .hero-inner {
    padding-top: 0.9rem;
  }
  .three-cols {
    grid-template-columns: 1fr;
  }
  .four-cols {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
  .hero-actions {
    flex-direction: column;
    align-items: stretch;
  }
  .hero {
    padding: 2.2rem 0;
  }
  .hero-actions input {
    width: 100%;
  }
  .subnav-inner {
    flex-direction: column;
    align-items: flex-start;
    height: auto;
    padding: 0.75rem 0;
  }
  .subnav-links {
    width: 100%;
    gap: 0.75rem;
    flex-wrap: wrap;
  }
}
</style>
