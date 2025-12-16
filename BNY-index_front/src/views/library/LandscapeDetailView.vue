<script setup>
import { ref, onMounted, watch } from 'vue'
import { RouterLink, useRoute } from 'vue-router'
import { getLandscapeDetail } from '@/api/library/landscape'
import { toggleFavorite } from '@/api/user'
import { useAdaptiveSticky } from '@/utils/useAdaptiveSticky'

const route = useRoute()
const isHydrating = ref(false)
const { mainRef, sideRef, leftStickyStyle, rightStickyStyle } = useAdaptiveSticky(88)

const fallback = {
  id: 1,
  name: '兰亭',
  address: '绍兴·柯桥',
  grade: '国家AAAA级旅游景区',
  highlight: '王羲之《兰亭集序》诞生地',
  cover: 'https://images.unsplash.com/photo-1505567745926-ba89000d255a?q=80&w=2071&auto=format&fit=crop',
  photographer: '',
  geo: {
    elevation: '平均20m',
    coord: '29°36′N, 120°49′E',
    season: '春季、秋季',
    open: ''
  },
  overview:
    '兰亭位于浙江省绍兴市柯桥区兰亭镇，地处会稽山阴。山水相依、竹石掩映，是东晋书圣王羲之与名士雅集、流觞赋诗的所在。',
  culture:
    '《兰亭集序》是中国书法史上的里程碑，也让兰亭成为江南文脉的重要象征，历代文人墨客多有题咏。',
  history:
    '兰亭始建于东晋时期，后历代多次修葺，已成为集山水风光、书法艺术、文化传承于一体的著名景区。',
  poems: [],
  tags: ['书法圣地', '江南园林'],
  nearby: [
    {
      id: 201,
      name: '兰亭集序碑亭',
      description: '兰亭集序碑刻陈列所在的小亭，常设墨迹拓片与书法解读。',
      cover: 'https://images.unsplash.com/photo-1489515217757-5fd1be406fef?q=80&w=1200&auto=format&fit=crop',
      highlight: '书法地标',
      grade: '景区内',
      distance: '步行5分钟',
      link: '/landscapes/201'
    },
    {
      id: 202,
      name: '鹅池',
      description: '王羲之养鹅之处，池面环绕竹林，是兰亭的标志水景之一。',
      cover: 'https://images.unsplash.com/photo-1501785888041-af3ef285b470?q=80&w=1200&auto=format&fit=crop',
      highlight: '园林水景',
      grade: 'AAAA附属',
      distance: '步行8分钟',
      link: '/landscapes/202'
    },
    {
      id: 203,
      name: '曲水流觞古道',
      description: '沿溪设置的石渠与坐席，复刻“曲水流觞”雅集场景。',
      cover: 'https://images.unsplash.com/photo-1496317899792-9d7dbcd928a1?q=80&w=1200&auto=format&fit=crop',
      highlight: '体验动线',
      grade: '园区体验区',
      distance: '步行12分钟',
      link: '/landscapes/203'
    }
  ],
  stats: {
    poetCount: 0,
    poemCount: 124
  },
  viewCount: 1,
  likeCount: 1,
  collectCount: 1,
  isVerified: 0
}

const detail = ref(normalizeSpot(fallback, true))

function normalizeSpot(raw = {}, useFallback = false) {
  const base = Array.isArray(raw?.rows) ? raw.rows[0] : raw || {}
  const geo = base.geo || {}
  const timeTags = (base.time || '').split(/[、,，\s]+/).filter(Boolean)
  const fbGeo = fallback.geo

  const poems = base.poems || base.relatedPoems || []
  const mappedPoems = poems.length
    ? poems.map((p) => ({
        id: p.id || p.poemId,
        title: p.title || p.name,
        author: p.author || p.authorName,
        form: p.form || p.category || '',
        snippet: p.snippet || p.preview || p.contentPreview || ''
      }))
    : useFallback
      ? fallback.poems
      : []

  const rawRelated = base.related_spots || base.relatedSpots || base.nearby || base.nearbySites || []
  const mappedRelated = rawRelated.map((spot) => ({
    id: spot.id,
    name: spot.name || spot.title || '',
    description: spot.description || spot.desc || '',
    cover: spot.cover_image || spot.coverImage || spot.image || '',
    highlight: spot.highlight || '',
    grade: spot.grade || '',
    distance: spot.distance || '',
    link: spot.id ? `/landscapes/${spot.id}` : spot.link || '#'
  }))

  return {
    id: base.id ?? (useFallback ? fallback.id : null),
    name: base.name || (useFallback ? fallback.name : ''),
    location: base.address || base.location || (useFallback ? fallback.address : ''),
    grade: base.grade || (useFallback ? fallback.grade : ''),
    highlight: base.highlight || (useFallback ? fallback.highlight : ''),
    cover: base.coverImage || base.cover || base.image || (useFallback ? fallback.cover : ''),
    photographer: base.photographer || (useFallback ? fallback.photographer : ''),
    overview: base.description || base.overview || (useFallback ? fallback.overview : ''),
    culture: base.culture || base.background || (useFallback ? fallback.culture : ''),
    history: base.history || (useFallback ? fallback.history : ''),
    poems: mappedPoems,
    tags: base.tags || (timeTags.length ? timeTags : useFallback ? fallback.tags : []),
    relatedSpots: mappedRelated.length ? mappedRelated : (useFallback ? fallback.nearby : []),
    stats: {
      poetCount: base.stats?.poetCount ?? base.poetCount ?? (useFallback ? fallback.stats.poetCount : 0),
      poemCount: base.stats?.poemCount ?? base.poemCount ?? (useFallback ? fallback.stats.poemCount : 0)
    },
    viewCount: base.viewCount ?? (useFallback ? fallback.viewCount : 0),
    likeCount: base.likeCount ?? (useFallback ? fallback.likeCount : 0),
    collectCount: base.collectCount ?? (useFallback ? fallback.collectCount : 0),
    geo: {
      elevation: base.altitude || geo.elevation || (useFallback ? fbGeo.elevation : ''),
      coord: base.longitude || geo.coord || (useFallback ? fbGeo.coord : ''),
      season: base.time || geo.season || (useFallback ? fbGeo.season : ''),
      open: geo.open || geo.openTime || (useFallback ? fbGeo.open : '')
    },
    isVerified: base.isVerified ?? (useFallback ? fallback.isVerified : null)
  }
}

const fetchDetail = async (id) => {
  if (!id) return
  isHydrating.value = true
  try {
    const res = await getLandscapeDetail(id)
    const payload = res?.data?.data || res?.data || {}
    const record = payload?.rows?.[0] || payload
    const hasPayload = record && typeof record === 'object' && Object.keys(record).length
    detail.value = normalizeSpot(record, !hasPayload)
  } catch (error) {
    console.error('获取景点详情失败', error)
    detail.value = normalizeSpot(fallback, true)
  } finally {
    isHydrating.value = false
  }
}

onMounted(() => {
  fetchDetail(route.params.id)
})

watch(
  () => route.params.id,
  (val) => fetchDetail(val)
)
</script>

<template>
  <div class="landscape-page">
    <main class="landscape-main">
      <nav class="breadcrumb">
        <RouterLink to="/">首页</RouterLink>
        <span>/</span>
        <RouterLink to="/library">诗文数据库</RouterLink>
        <span>/</span>
        <RouterLink to="/landscapes">浙东胜景</RouterLink>
        <span>/</span>
        <span class="current">{{ detail?.name || '景点详情' }}</span>
      </nav>

      <div class="grid-layout">
        <section class="card main-card" :class="{ 'is-hydrating': isHydrating }" :style="leftStickyStyle" ref="mainRef">
          <div class="hero">
            <div class="hero-cover">
              <img :src="detail.cover" :alt="detail.name" />
              <div class="image-overlay"></div>
              <div class="cover-meta">
                <span v-if="detail.photographer">摄影：{{ detail.photographer }}</span>
              </div>
            </div>

            <h1>{{ detail.name }}</h1>
            <div class="meta-line">
              <span class="loc">
                <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657 13.414 20.9a1.998 1.998 0 0 1-2.827 0l-4.244-4.243a8 8 0 1 1 11.314 0z" />
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 1 1-6 0 3 3 0 0 1 6 0z" />
                </svg>
                {{ detail.location }}
              </span>
              <span class="dot"></span>
              <span>{{ detail.grade }}</span>
              <span class="dot" v-if="detail.highlight"></span>
              <span class="badge" v-if="detail.highlight">{{ detail.highlight }}</span>
            </div>
          </div>

          <div class="section" v-if="detail.overview">
            <h3><span class="marker">I.</span> 景观概况</h3>
            <p class="paragraph">{{ detail.overview }}</p>
            <p v-if="detail.culture" class="paragraph">{{ detail.culture }}</p>
          </div>

          <div class="section" v-if="detail.history">
            <h3><span class="marker">II.</span> 历史文脉</h3>
            <div class="style-card">
              <div class="accent green"></div>
              <p class="paragraph tight">{{ detail.history }}</p>
            </div>
          </div>

          <div class="section" v-if="detail.relatedSpots?.length">
            <h3><span class="marker">III.</span> 相关景点</h3>
            <div class="related-spots-window no-scrollbar">
              <div class="related-spots">
                <RouterLink
                  v-for="spot in detail.relatedSpots"
                  :key="spot.id || spot.name"
                  :to="spot.link || '#'"
                  class="spot-card"
                >
                  <div class="spot-text">
                    <h4>{{ spot.name }}</h4>
                    <p>{{ spot.description }}</p>
                    <div class="muted small">
                      <span v-if="spot.grade">{{ spot.grade }}</span>
                      <span v-if="spot.highlight"> · {{ spot.highlight }}</span>
                      <span v-if="spot.distance"> · {{ spot.distance }}</span>
                    </div>
                  </div>
                  <img v-if="spot.cover" :src="spot.cover" :alt="spot.name" />
                </RouterLink>
              </div>
            </div>
          </div>

          <div class="section" v-if="detail.poems?.length">
            <h3><span class="marker">IV.</span> 关联诗文</h3>
            <div class="works-grid">
              <RouterLink
                v-for="poem in detail.poems"
                :key="poem.id || poem.title"
                :to="poem.id ? `/poems/${poem.id}` : '/poems'"
                class="work-card"
              >
                <div class="work-avatar">{{ poem.author?.[0] || '诗' }}</div>
                <div class="work-body">
                  <div class="work-head">
                    <h4>{{ poem.title }}</h4>
                    <span class="muted">{{ poem.author }} · {{ poem.form }}</span>
                  </div>
                  <p class="snippet">{{ poem.snippet }}</p>
                </div>
              </RouterLink>
            </div>
            <div class="text-center more-link" v-if="detail.stats?.poemCount">
              <RouterLink :to="`/poems?location=${detail.name}`">查看收录的全部 {{ detail.stats.poemCount }} 首相关作品 →</RouterLink>
            </div>
          </div>

          <div class="tags-row" v-if="detail.tags?.length">
            <span class="muted small">标签：</span>
            <RouterLink v-for="tag in detail.tags" :key="tag" to="#" class="chip link">#{{ tag }}</RouterLink>
          </div>

          <div class="footer-bar">
            <div class="muted small">Loc ID: #{{ detail.id }} · 关联诗人 {{ detail.stats?.poetCount || 0 }}</div>
            <div class="action-row">
              <button class="pill-btn">想去</button>
              <button class="pill-btn ghost">收藏地点</button>
            </div>
          </div>
        </section>

        <aside class="side" :style="rightStickyStyle" ref="sideRef">
          <div class="card side-card map-card">
            <div class="map-thumb">
              <div class="map-overlay"></div>
              <div class="map-label">查看地图位置</div>
            </div>
          </div>

          <div class="card side-card bordered geo-card" v-if="detail.geo">
            <h4 class="side-title">地理档案</h4>
            <div class="stat-row">
              <span>平均海拔</span>
              <span class="strong">{{ detail.geo.elevation }}</span>
            </div>
            <div class="stat-row">
              <span>地理坐标</span>
              <span class="strong">{{ detail.geo.coord }}</span>
            </div>
            <div class="stat-row">
              <span>推荐季节</span>
              <span class="strong">{{ detail.geo.season }}</span>
            </div>
            <div class="stat-row" v-if="detail.geo.open">
              <span>开放时间</span>
              <span class="strong">{{ detail.geo.open }}</span>
            </div>
          </div>

          <div class="card side-card bordered">
            <h4 class="side-title">互动数据</h4>
            <div class="stat-row">
              <span>点赞</span>
              <span class="strong">{{ detail.likeCount ?? 0 }}</span>
            </div>
            <div class="stat-row">
              <span>收藏</span>
              <span class="strong">{{ detail.collectCount ?? 0 }}</span>
            </div>
            <div class="stat-row">
              <span>浏览</span>
              <span class="strong">{{ detail.viewCount ?? 0 }}</span>
            </div>
          </div>

          <div class="card side-card transparent" v-if="detail.nearby?.length">
            <h4 class="side-title">相关景点</h4>
            <ul class="nearby-list">
              <li v-for="item in detail.nearby" :key="item.name">
                <RouterLink to="#" class="nearby-link">
                  <span>{{ item.name }}</span>
                  <span class="muted small">{{ item.distance }}</span>
                </RouterLink>
              </li>
            </ul>
          </div>

          <div class="card side-card callout">
            <div class="callout-icon">
              <svg viewBox="0 0 24 24" stroke="currentColor" fill="none">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="m10 14 2-2m0 0 2-2m-2 2-2-2m2 2 2 2m7-2a9 9 0 1 1-18 0 9 9 0 0 1 18 0z" />
              </svg>
            </div>
            <div class="callout-title">待考证</div>
            <p class="muted small">此景点的关键字与标签尚未考证，欢迎补充。</p>
          </div>
        </aside>
      </div>
    </main>
  </div>
</template>

<style scoped>
.landscape-page {
  background: #f9f9f7;
  min-height: 100vh;
}
.landscape-main {
  max-width: 1280px;
  margin: 0 auto;
  padding: 3rem 1rem 4rem;
}
.breadcrumb {
  display: flex;
  gap: 0.5rem;
  font-size: 0.8rem;
  color: #6b7280;
  margin-bottom: 1.5rem;
}
.breadcrumb a { color: #6b7280; }
.breadcrumb a:hover { color: var(--stanford-red); }
.breadcrumb .current { color: var(--stanford-black); font-weight: 700; }

.grid-layout {
  display: grid;
  grid-template-columns: 1fr;
  gap: 1.5rem;
}
.card {
  background: #fff;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  box-shadow: 0 10px 18px -16px rgba(0, 0, 0, 0.25);
}
.main-card {
  padding: 2rem;
}
.main-card.is-hydrating { opacity: 0.82; transition: opacity 0.25s ease; }

.hero h1 {
  font-family: var(--font-serif);
  font-size: 2.1rem;
  font-weight: 800;
  text-align: center;
  color: var(--stanford-black);
  margin: 1rem 0 0.4rem;
}
.hero-cover {
  position: relative;
  width: 100%;
  height: 320px;
  border-radius: 6px;
  overflow: hidden;
  margin-bottom: 1rem;
  box-shadow: 0 12px 24px -18px rgba(0, 0, 0, 0.3);
}
.hero-cover img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}
.image-overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(to top, rgba(0,0,0,0.6) 0%, transparent 100%);
}
.cover-meta {
  position: absolute;
  bottom: 0.75rem;
  left: 0.75rem;
  color: white;
  font-size: 0.8rem;
  font-weight: 700;
  text-shadow: 0 2px 6px rgba(0,0,0,0.4);
}
.meta-line {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  align-items: center;
  gap: 0.6rem;
  color: #6b7280;
  font-size: 0.95rem;
  font-family: var(--font-serif);
}
.loc { color: #279989; font-weight: 800; display: inline-flex; align-items: center; gap: 0.35rem; }
.badge { color: var(--stanford-red); font-weight: 800; }
.dot {
  width: 4px;
  height: 4px;
  border-radius: 999px;
  background: #d1d5db;
}
.icon { width: 14px; height: 14px; }

.section { margin-top: 1.5rem; }
.section h3 {
  font-family: var(--font-serif);
  font-weight: 800;
  font-size: 1rem;
  color: var(--stanford-black);
  display: flex;
  align-items: center;
  gap: 0.5rem;
  border-bottom: 1px solid #f1f5f9;
  padding-bottom: 0.6rem;
}
.marker { color: var(--stanford-red); }
.paragraph {
  margin-top: 0.9rem;
  color: #4b5563;
  line-height: 1.8;
  font-size: 0.95rem;
  text-align: justify;
}
.paragraph.tight { margin-top: 0.4rem; }

.style-card {
  position: relative;
  padding: 1rem 1.25rem;
  background: #fdfdfb;
  border: 1px solid #f1f5f9;
  border-radius: 4px;
  overflow: hidden;
}
.style-card .accent {
  position: absolute;
  top: 0; left: 0;
  width: 4px; height: 100%;
  opacity: 0.08;
  transition: opacity 0.2s ease;
}
.style-card .accent.green { background: #279989; }
.style-card:hover .accent { opacity: 0.4; }

.works-grid {
  display: grid;
  grid-template-columns: 1fr;
  gap: 0.75rem;
  margin-top: 0.75rem;
}
.related-spots-window {
  max-height: 320px;
  overflow-y: auto;
  padding-right: 0.25rem;
}
.related-spots {
  display: grid;
  grid-template-columns: 1fr;
  gap: 0.75rem;
  margin-top: 0.75rem;
}
.spot-card {
  display: grid;
  grid-template-columns: 1fr;
  gap: 0.75rem;
  border: 1px solid #f1f5f9;
  border-radius: 6px;
  background: #fff;
  padding: 0.9rem;
  text-decoration: none;
  color: inherit;
  transition: all 0.2s ease;
}
.spot-card:hover { border-color: rgba(39, 153, 137, 0.4); background: #f3fdfb; }
.spot-card img {
  width: 100%;
  height: 140px;
  object-fit: cover;
  border-radius: 4px;
}
.work-card {
  display: flex;
  gap: 0.75rem;
  padding: 0.9rem 1rem;
  border: 1px solid #f1f5f9;
  border-radius: 6px;
  background: #fff;
  transition: all 0.2s ease;
  text-decoration: none;
  color: inherit;
}
.work-card:hover { border-color: rgba(140, 21, 21, 0.3); background: #fff5f5; }
.work-avatar {
  width: 48px;
  height: 48px;
  border-radius: 6px;
  background: rgba(140, 21, 21, 0.08);
  color: var(--stanford-red);
  display: inline-flex;
  align-items: center;
  justify-content: center;
  font-family: var(--font-serif);
  font-weight: 800;
}
.work-body { flex: 1; }
.work-head {
  display: flex;
  justify-content: space-between;
  align-items: baseline;
  gap: 0.5rem;
  margin-bottom: 0.35rem;
}
.work-head h4 { font-weight: 800; color: var(--stanford-black); }
.muted { color: #9ca3af; }
.muted.small { font-size: 0.8rem; }
.snippet {
  color: #6b7280;
  font-size: 0.9rem;
  font-family: var(--font-serif);
  line-height: 1.5;
}
.more-link { margin-top: 0.7rem; }
.more-link a { color: #6b7280; border-bottom: 1px solid transparent; }
.more-link a:hover { color: var(--stanford-red); border-color: var(--stanford-red); }

.tags-row {
  display: flex;
  gap: 0.4rem;
  align-items: center;
  margin-top: 1rem;
}
.chip {
  display: inline-flex;
  align-items: center;
  gap: 0.35rem;
  padding: 0.35rem 0.55rem;
  border-radius: 4px;
  font-size: 0.8rem;
  border: 1px solid #e5e7eb;
}
.chip.link { color: #4b5563; background: #fff; transition: all 0.15s ease; }
.chip.link:hover { color: var(--stanford-red); border-color: var(--stanford-red); }

.footer-bar {
  margin-top: 1.4rem;
  padding-top: 1rem;
  border-top: 1px solid #f1f5f9;
  display: flex;
  flex-wrap: wrap;
  justify-content: space-between;
  align-items: center;
  gap: 0.75rem;
}
.action-row { display: flex; gap: 0.5rem; flex-wrap: wrap; }
.pill-btn {
  padding: 0.55rem 0.9rem;
  border-radius: 999px;
  border: 1px solid #e5e7eb;
  background: #f8fafc;
  color: #4b5563;
  font-weight: 700;
  font-size: 0.85rem;
  transition: all 0.15s ease;
}
.pill-btn:hover { background: #fff1f2; color: var(--stanford-red); border-color: var(--stanford-red); }
.pill-btn.ghost:hover { background: #fef9c3; color: #c05621; border-color: #fde68a; }

.side {
  display: grid;
  grid-template-columns: 1fr;
  gap: 0;
}
.side-card { padding: 1rem; }
.side-card + .side-card { margin-top: 0.75rem; }
.side-card.bordered { border-top: 4px solid var(--stanford-black); }
.side-card.transparent {
  background: transparent;
  border-style: dashed;
}
.geo-card {
  border-top: 4px solid #279989 !important;
}
.map-card .map-thumb {
  position: relative;
  height: 180px;
  background: linear-gradient(120deg, #e2e8f0, #cbd5e1);
  overflow: hidden;
  border-radius: 6px;
}
.map-overlay {
  position: absolute;
  inset: 0;
  background: url('https://api.mapbox.com/styles/v1/mapbox/light-v10/static/120.9,29.5,9,0/400x260?access_token=placeholder') center/cover no-repeat;
  opacity: 0.8;
}
.map-label {
  position: absolute;
  inset: 0;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #279989;
  font-weight: 800;
  font-size: 0.9rem;
  background: rgba(255,255,255,0.6);
}

.side-title {
  font-size: 0.8rem;
  text-transform: uppercase;
  color: #9ca3af;
  letter-spacing: 0.08em;
  margin-bottom: 0.8rem;
}
.stat-row {
  display: flex;
  justify-content: space-between;
  border-bottom: 1px solid #f1f5f9;
  padding: 0.55rem 0;
  color: #4b5563;
  font-family: var(--font-serif);
}
.strong { font-weight: 800; color: var(--stanford-black); }

.nearby-list { display: flex; flex-direction: column; gap: 0.45rem; }
.nearby-link {
  display: flex;
  justify-content: space-between;
  color: #4b5563;
  text-decoration: none;
  transition: all 0.15s ease;
}
.nearby-link:hover { color: #279989; transform: translateX(4px); }

.callout {
  border: 1px solid rgba(140, 21, 21, 0.2);
  background: rgba(140, 21, 21, 0.04);
  text-align: center;
}
.callout-icon svg {
  width: 36px;
  height: 36px;
  margin: 0 auto 0.35rem;
  color: var(--stanford-red);
}
.callout-title {
  color: var(--stanford-red);
  font-size: 0.95rem;
  font-weight: 800;
  margin-bottom: 0.25rem;
}

@media (min-width: 1024px) {
  .grid-layout { grid-template-columns: 3fr 1.2fr; }
  .main-card { padding: 2.5rem; }
}
</style>
