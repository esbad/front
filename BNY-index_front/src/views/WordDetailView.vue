<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { useRoute, RouterLink } from 'vue-router'
import { getWordDetail, getWordPoems } from '@/api/words'

const route = useRoute()
const wordId = computed(() => route.params.id)

const detail = reactive({
  word: '',
  pinyin: '',
  category: '',
  frequency: 0,
  sentiments: [],
  definition: '',
  trend: [],
  topPoets: [],
  related: [],
  note: ''
})

const poems = ref([])
const totalPoems = ref(0)
const poemPaging = reactive({ page: 1, size: 10, loading: false, finished: false })
const loadingDetail = ref(false)

const sentimentText = computed(() => (detail.sentiments || []).join(' · '))

const fetchDetail = async () => {
  if (!wordId.value) return
  loadingDetail.value = true
  try {
    const res = await getWordDetail(wordId.value)
    const data = res?.data?.data || {}
    const base = data.base_info || data
    detail.word = base.word || ''
    detail.pinyin = base.pinyin || ''
    detail.category = base.category || ''
    detail.frequency = base.frequency || base.freq || 0
    detail.sentiments = base.sentiment || base.sentiments || []
    detail.definition = base.definition || ''
    detail.trend = data.charts?.dynasty_trend?.data || []
    detail.topPoets = data.charts?.top_poets || base.top_poets || []
    detail.related = data.related || base.related || []
    detail.note = data.note || ''
  } catch (error) {
    console.error('获取词条详情失败', error)
  } finally {
    loadingDetail.value = false
  }
}

const fetchPoems = async (reset = false) => {
  if (!wordId.value || poemPaging.loading || poemPaging.finished) return
  if (reset) {
    poemPaging.page = 1
    poems.value = []
    poemPaging.finished = false
  }
  poemPaging.loading = true
  try {
    const res = await getWordPoems(wordId.value, { page: poemPaging.page, size: poemPaging.size })
    const payload = res?.data?.data || {}
    const list = payload.list || []
    const total = payload.total || 0
    totalPoems.value = total
    poems.value = reset ? list : [...poems.value, ...list]
    const reachedEnd = poems.value.length >= total
    poemPaging.finished = reachedEnd
    if (!reachedEnd) poemPaging.page += 1
  } catch (error) {
    console.error('获取收录诗文失败', error)
  } finally {
    poemPaging.loading = false
  }
}

onMounted(() => {
  fetchDetail()
  fetchPoems(true)
})
</script>

<template>
  <div class="word-detail-page">
    <header class="word-hero">
      <div class="word-hero__inner">
        <div class="hero-text">
          <p class="hero-kicker">Lexicon Insight</p>
          <h1>{{ detail.word || '词条' }}</h1>
          <p class="hero-sub">字词解析 · 关联诗文 · 语义脉络</p>
        </div>
        <div class="hero-meta">
          <span class="pill" v-if="detail.category">{{ detail.category }}</span>
          <span class="pill ghost" v-if="sentimentText">{{ sentimentText }}</span>
        </div>
      </div>
    </header>

    <main class="word-main">
      <RouterLink to="/words" class="word-back">
        <span class="double-arrow">«</span>
        返回词典索引
      </RouterLink>

      <section class="word-card" :class="{ 'is-loading': loadingDetail }">
        <div class="word-top">
          <div class="word-title-block">
            <div class="word-heading">
              <h2>{{ detail.word || '—' }}</h2>
              <span class="pinyin" v-if="detail.pinyin">{{ detail.pinyin }}</span>
              <span class="pill tone" v-if="detail.category">{{ detail.category }}</span>
            </div>
            <div class="word-stats">
              <div class="stat">
                <span class="label">全库频次</span>
                <span class="value red">{{ detail.frequency }}</span>
                <span class="unit">次</span>
              </div>
              <div class="stat" v-if="sentimentText">
                <span class="label">主要情感</span>
                <span class="value">{{ sentimentText }}</span>
              </div>
            </div>
            <div class="word-desc">
              {{ detail.definition || '暂无释义' }}
            </div>
          </div>

          <div class="word-trend">
            <div class="trend-header">历史热度趋势 (Frequency by Era)</div>
            <div class="trend-placeholder" v-if="!(detail.trend || []).length">[ 折线图占位，待接后端数据 ]</div>
            <div class="trend-bars" v-else>
              <div class="bar-row" v-for="(v, idx) in detail.trend" :key="idx">
                <span class="era">阶段 {{ idx + 1 }}</span>
                <div class="bar">
                  <div class="bar-fill" :style="{ width: `${Math.min(100, v)}%` }" />
                </div>
                <span class="bar-val">{{ v }}</span>
              </div>
            </div>
          </div>
        </div>
      </section>

      <section class="word-body">
        <div class="word-list">
          <div class="list-header">
            <h3>收录诗文列表</h3>
            <div class="list-meta">{{ totalPoems }} 首</div>
          </div>

          <div class="list-items">
            <article v-for="poem in poems" :key="poem.id" class="poem-card">
              <div class="poem-head">
                <RouterLink :to="`/poems/${poem.id}`" class="poem-title">
                  {{ poem.title }}
                </RouterLink>
                <div class="poem-meta">
                  <span class="bold">{{ poem.author }}</span>
                  <span v-if="poem.dynasty"> · {{ poem.dynasty }}</span>
                  <span v-if="poem.form"> · {{ poem.form }}</span>
                </div>
              </div>
              <div class="poem-content">
                <template v-if="poem.snippetHtml">
                  <p v-html="poem.snippetHtml"></p>
                </template>
                <template v-else-if="poem.content">
                  <p v-for="(line, idx) in poem.content" :key="idx">{{ line }}</p>
                </template>
              </div>
            </article>
          </div>

          <div class="load-more" v-if="!poemPaging.finished">
            <button @click="fetchPoems()" :disabled="poemPaging.loading">
              {{ poemPaging.loading ? '加载中...' : `加载更多含“${detail.word || ''}”的诗句` }}
            </button>
          </div>
          <div class="load-more muted" v-else>
            已加载全部
          </div>
        </div>

        <aside class="word-aside">
          <div class="aside-card">
            <h4>谁最爱用这个词？</h4>
            <ul>
              <li v-for="(a, idx) in detail.topPoets" :key="a.poet || a.name || idx">
                <span class="rank" :class="{ primary: idx === 0 }">{{ idx + 1 }}</span>
                <span class="author">{{ a.poet || a.name }}</span>
                <span class="count">{{ a.count }} 次</span>
              </li>
            </ul>
          </div>

          <div class="aside-card">
            <h4>关联意象</h4>
            <div class="tags">
              <RouterLink
                v-for="tag in detail.related"
                :key="tag.id || tag"
                :to="`/words/${encodeURIComponent(tag.id || tag)}`"
                class="tag-link"
              >
                {{ tag.word || tag }}
              </RouterLink>
            </div>
          </div>

          <div class="aside-note" v-if="detail.note">
            <h4>学术笔记</h4>
            <p>{{ detail.note }}</p>
          </div>
        </aside>
      </section>
    </main>
  </div>
</template>

<style scoped>
.word-detail-page {
  background: #f8fafc;
  min-height: 100vh;
}

.word-hero {
  background: linear-gradient(120deg, #8c1515, #2e2d29);
  color: white;
  padding: 2.8rem 1rem;
}

.word-hero__inner {
  max-width: 1380px;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 1rem;
}

.hero-text h1 {
  font-size: clamp(2.2rem, 3vw, 2.8rem);
  font-weight: 900;
  margin: 0.2rem 0;
}

.hero-kicker {
  text-transform: uppercase;
  letter-spacing: 0.18em;
  font-size: 0.8rem;
  opacity: 0.8;
}

.hero-sub {
  opacity: 0.9;
  margin-top: 0.3rem;
}

.hero-meta {
  display: flex;
  gap: 0.5rem;
  flex-wrap: wrap;
  justify-content: flex-end;
}

.pill {
  padding: 0.45rem 0.8rem;
  border-radius: 999px;
  font-weight: 800;
  background: rgba(255, 255, 255, 0.15);
  color: white;
  border: 1px solid rgba(255, 255, 255, 0.35);
}

.pill.ghost {
  background: rgba(255, 255, 255, 0.08);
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

.word-card {
  background: white;
  border: 1px solid #e5e7eb;
  border-radius: 10px;
  padding: 1.4rem;
  box-shadow: 0 8px 20px -12px rgba(0, 0, 0, 0.12);
}

.word-card.is-loading {
  opacity: 0.75;
}

.word-top {
  display: grid;
  grid-template-columns: 1fr;
  gap: 1.2rem;
}

.word-heading {
  display: flex;
  align-items: baseline;
  gap: 0.6rem;
  flex-wrap: wrap;
  border-bottom: 1px solid #f3f4f6;
  padding-bottom: 0.75rem;
}

.word-heading h2 {
  font-size: clamp(2.6rem, 3vw, 3.2rem);
  font-weight: 900;
  color: var(--stanford-black);
  margin: 0;
}

.pinyin {
  font-size: 1.05rem;
  color: #6b7280;
  font-family: var(--font-sans);
}

.pill.tone {
  background: #fef2f2;
  color: #8c1515;
  border-color: #fca5a5;
}

.word-stats {
  display: flex;
  gap: 1rem;
  flex-wrap: wrap;
  margin-top: 0.8rem;
}

.stat {
  background: #f9fafb;
  border: 1px solid #e5e7eb;
  padding: 0.8rem 1rem;
  border-radius: 8px;
  min-width: 200px;
}

.label {
  display: block;
  color: #9ca3af;
  font-size: 0.8rem;
  margin-bottom: 0.2rem;
}

.value {
  font-size: 1.4rem;
  font-weight: 800;
  color: var(--stanford-black);
}

.value.red {
  color: #8c1515;
  font-family: var(--font-mono);
}

.unit {
  color: #6b7280;
  margin-left: 0.2rem;
}

.word-desc {
  margin-top: 0.8rem;
  color: #4b5563;
  line-height: 1.7;
  font-family: var(--font-serif);
}

.word-trend {
  position: relative;
  border: 1px dashed #d1d5db;
  border-radius: 10px;
  padding: 1rem;
  background: #f9fafb;
}

.trend-header {
  font-size: 0.85rem;
  color: #6b7280;
  font-weight: 700;
  margin-bottom: 0.8rem;
}

.trend-placeholder {
  text-align: center;
  color: #9ca3af;
  padding: 1.2rem 0;
  border: 1px dashed #e5e7eb;
  border-radius: 8px;
  margin-bottom: 0.8rem;
}

.trend-bars {
  display: flex;
  flex-direction: column;
  gap: 0.4rem;
}

.bar-row {
  display: grid;
  grid-template-columns: 70px 1fr 50px;
  align-items: center;
  gap: 0.6rem;
  font-size: 0.9rem;
}

.bar {
  background: #e5e7eb;
  border-radius: 999px;
  height: 10px;
  overflow: hidden;
}

.bar-fill {
  background: #8c1515;
  height: 100%;
  border-radius: 999px;
}

.bar-val {
  font-weight: 700;
  color: #4b5563;
}

.word-body {
  display: grid;
  grid-template-columns: 1fr;
  gap: 1.5rem;
}

.word-list {
  background: white;
  border: 1px solid #e5e7eb;
  border-radius: 10px;
  padding: 1.4rem;
  box-shadow: 0 10px 24px -14px rgba(0, 0, 0, 0.1);
}

.list-header {
  display: flex;
  justify-content: space-between;
  gap: 1rem;
  align-items: center;
  padding-bottom: 0.8rem;
  border-bottom: 1px solid #f3f4f6;
}

.list-header h3 {
  font-size: 1.4rem;
  font-weight: 800;
  color: var(--stanford-black);
}

.list-meta {
  color: #6b7280;
  font-weight: 700;
}

.list-items {
  display: flex;
  flex-direction: column;
  gap: 1rem;
  margin-top: 1rem;
}

.poem-card {
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  padding: 1rem;
  background: #fff;
  box-shadow: 0 6px 14px -12px rgba(0, 0, 0, 0.08);
  transition: border-color 0.18s ease, box-shadow 0.18s ease;
}

.poem-card:hover {
  border-color: #8c1515;
  box-shadow: 0 10px 18px -12px rgba(140, 21, 21, 0.16);
}

.poem-head {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 1rem;
  margin-bottom: 0.6rem;
}

.poem-title {
  font-size: 1.1rem;
  font-weight: 800;
  color: var(--stanford-black);
  text-decoration: none;
}

.poem-title:hover {
  color: #8c1515;
}

.poem-meta {
  font-size: 0.85rem;
  color: #6b7280;
}

.poem-content {
  color: #4b5563;
  line-height: 1.7;
  border-left: 2px solid #f3f4f6;
  padding-left: 0.8rem;
  font-family: var(--font-serif);
}

.load-more {
  margin-top: 1.4rem;
  display: flex;
  justify-content: center;
}

.load-more button {
  background: transparent;
  border: none;
  color: #6b7280;
  font-weight: 700;
  border-bottom: 1px solid transparent;
  padding: 0.2rem 0;
  cursor: pointer;
}

.load-more button:hover {
  color: #8c1515;
  border-color: #8c1515;
}

.load-more.muted {
  color: #9ca3af;
}

.word-aside {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.aside-card {
  background: white;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  padding: 1rem;
  box-shadow: 0 8px 18px -14px rgba(0, 0, 0, 0.08);
}

.aside-card h4 {
  font-size: 0.9rem;
  text-transform: uppercase;
  letter-spacing: 0.08em;
  color: #6b7280;
  margin-bottom: 0.8rem;
}

.aside-card ul {
  display: flex;
  flex-direction: column;
  gap: 0.6rem;
}

.aside-card li {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  font-weight: 700;
  color: #374151;
}

.rank {
  width: 22px;
  height: 22px;
  border-radius: 999px;
  background: #f3f4f6;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  font-size: 0.7rem;
  color: #6b7280;
}

.rank.primary {
  background: #fee2e2;
  color: #8c1515;
}

.author {
  flex: 1;
}

.count {
  color: #9ca3af;
  font-family: var(--font-mono);
}

.tags {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
}

.tag-link {
  padding: 0.35rem 0.75rem;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  background: #f9fafb;
  color: #374151;
  text-decoration: none;
  font-weight: 700;
  transition: all 0.15s ease;
}

.tag-link:hover {
  background: #8c1515;
  color: white;
  border-color: #8c1515;
}

.aside-note {
  background: rgba(140, 21, 21, 0.08);
  border: 1px solid rgba(140, 21, 21, 0.2);
  border-radius: 8px;
  padding: 1rem;
}

.aside-note h4 {
  color: #8c1515;
  font-size: 0.9rem;
  margin-bottom: 0.4rem;
  display: flex;
  align-items: center;
  gap: 0.3rem;
}

.aside-note p {
  color: #374151;
  font-size: 0.95rem;
  line-height: 1.6;
}

@media (min-width: 1024px) {
  .word-top {
    grid-template-columns: 1.05fr 0.95fr;
  }

  .word-body {
    grid-template-columns: 3fr 1.1fr;
  }
}
</style>
