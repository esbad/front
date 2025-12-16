<script setup>
import { ref, onMounted, watch } from 'vue'
import { RouterLink, useRoute } from 'vue-router'
import { getClassicsDetail } from '@/api/library/classics'
import DetailPage from '@/components/detail/DetailPage.vue'
import { useI18n } from '@/utils/i18n'

const { t } = useI18n()
const route = useRoute()
const isHydrating = ref(false)

const fallback = {
  id: 'Book-QTS-001',
  title: '全唐诗',
  badge: '总集 · 镇馆之宝',
  editors: '[清] 彭定求 等编',
  year: '康熙四十四年 (1705)',
  volumes: '九百卷',
  poetCount: '二千二百余人',
  poemCount: '四万八千九百余首',
  summary:
    '《全唐诗》是清康熙四十四年（1705年），彭定求、沈三曾、杨中讷等十人奉敕编校，“得诗四万八千九百余首，凡二千二百余人”，共计900卷。它是中国著名的文学总集之一，也是研究唐代诗歌最完备的资料。',
  coverLabelTop: '御定',
  coverLabelBottom: '扬州诗局刻本',
  coverColor: '#2c3e50',
  stats: {
    edition: '御制诗局本',
    institute: '故宫博物院',
    font: '宋体 (铜活字)',
    status: '已完全数字化'
  },
  featured: [
    { id: 1001, title: '静夜思', author: '李白', dynasty: '唐', category: '五言绝句', snippet: '“床前明月光，疑是地上霜...”', volume: '卷一六四' },
    { id: 1002, title: '春望', author: '杜甫', dynasty: '唐', category: '五言律诗', snippet: '“国破山河在，城春草木深...”', volume: '卷二一六' },
    { id: 1003, title: '登鹳雀楼', author: '王之涣', dynasty: '唐', category: '五言绝句', snippet: '“白日依山尽，黄河入海流...”', volume: '卷二零四' },
    { id: 1004, title: '鹿柴', author: '王维', dynasty: '唐', category: '五言绝句', snippet: '“空山不见人，但闻人语响...”', volume: '卷一二八' }
  ],
  contributors: [
    { id: 1, name: '李白', range: '卷161-185', avatar: 'https://images.unsplash.com/photo-1552083375-1447ce886485?q=80&w=2070&auto=format&fit=crop' },
    { id: 2, name: '杜甫', range: '卷216-234', avatar: 'https://images.unsplash.com/photo-1531219435439-4daf74095152?q=80&w=1974&auto=format&fit=crop' },
    { id: 3, name: '王维', range: '卷125-128', avatar: 'https://images.unsplash.com/photo-1478147427282-58a87a120781?q=80&w=1974&auto=format&fit=crop' }
  ]
}

const detail = ref(normalizeDetail(fallback, true))

function normalizeDetail(data = {}, useFallback = false) {
  const fb = useFallback ? fallback : {}
  const payload = (data && typeof data === 'object') ? data : {}
  const baseRows = Array.isArray(payload.rows) ? payload.rows : []
  const base = baseRows[0] || payload.data || payload
  const core = base && typeof base === 'object' ? base : fb
  const fbStats = fb.stats || {}

  const featuredList = Array.isArray(core.featured) ? core.featured : []
  const mappedFeatured = featuredList.map((item) => ({
    id: item.id || item.poemId,
    title: item.title || item.name,
    author: item.author || item.authorName,
    dynasty: item.dynasty || '',
    category: item.category || item.genre || '',
    snippet: item.snippet || item.preview || '',
    volume: item.volume || item.volumeLabel || ''
  }))

  const contributors = Array.isArray(core.contributors) ? core.contributors : core.authors || []
  const mappedContributors = contributors.map((item, idx) => ({
    id: item.id || item.poetId || `P-${idx + 1}`,
    name: item.name || item.poetName,
    range: item.range || item.volumeRange || '',
    avatar:
      item.avatar ||
      item.avatarUrl ||
      'https://images.unsplash.com/photo-1552083375-1447ce886485?q=80&w=2070&auto=format&fit=crop'
  }))

  const stats = core.stats || {}

  return {
    id: core.id || fb.id,
    title: core.name || core.title || fb.title,
    badge: core.type || core.badge || fb.badge,
    editors: core.poet || core.editors || core.author || fb.editors,
    year: core.time || core.year || fb.year,
    volumes: core.volume || core.volumes || core.volumeCount || fb.volumes,
    poetCount: core.poetNumber || core.poetCount || fb.poetCount,
    poemCount: core.poemNumber || core.poemCount || fb.poemCount,
    summary: core.introduce || core.summary || core.desc || fb.summary,
    coverLabelTop: core.dynasty || core.coverLabelTop || fb.coverLabelTop,
    coverLabelBottom: core.organ || core.version || core.coverLabelBottom || fb.coverLabelBottom,
    coverColor: core.coverColor || fb.coverColor,
    stats: {
      edition: core.version || stats.edition || fbStats.edition,
      institute: core.organ || stats.institute || fbStats.institute,
      font: core.font || stats.font || fbStats.font,
      status: core.status || stats.status || fbStats.status,
      views: core.viewCount ?? stats.views,
      likes: core.likeCount ?? stats.likes,
      collects: core.collectCount ?? stats.collects
    },
    featured: mappedFeatured.length ? mappedFeatured : fb.featured,
    contributors: mappedContributors.length ? mappedContributors : fb.contributors,
    imageUrl: core.imageUrl || fb.imageUrl,
    bookUrl: core.book_url || core.bookUrl || fb.bookUrl,
    isVerified: core.is_verified ?? core.isVerified ?? fb.is_verified
  }
}

const fetchDetail = async (id) => {
  if (!id) return
  isHydrating.value = true
  try {
    const res = await getClassicsDetail(id)
    const payload = res?.data?.data || res?.data || {}
    const record = Array.isArray(payload?.rows) ? payload.rows[0] : payload?.data || payload
    const hasRecord = record && typeof record === 'object' && Object.keys(record).length > 0
    detail.value = normalizeDetail(hasRecord ? { rows: [record] } : payload, !hasRecord)
  } catch (error) {
    console.error('获取典籍详情失败', error)
    detail.value = normalizeDetail(fallback, true)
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
  <DetailPage
    :breadcrumb="[
      { label: t('common.home', '首页'), to: '/' },
      { label: '诗文数据库', to: '/library' },
      { label: t('common.classicsArchive', '古今典籍'), to: '/classics' },
      { label: detail?.title || '典籍详情' }
    ]"
  >
    <template #main>
      <section class="card main-card" :class="{ 'is-hydrating': isHydrating }">
        <div class="hero">
          <div class="cover-wrap">
            <div class="book-cover-container" :style="{ backgroundColor: detail.coverColor }">
              <div class="book-cover-inner">
                <span class="cover-label-top">{{ detail.coverLabelTop }}</span>
                <h3 class="cover-title">{{ detail.title }}</h3>
                <span class="cover-label-bottom">{{ detail.coverLabelBottom }}</span>
              </div>
            </div>
          </div>

          <div class="hero-text">
            <span class="badge" v-if="detail?.badge">{{ detail.badge }}</span>
            <h1>{{ detail?.title }}</h1>
            <p class="meta">{{ detail?.editors }}</p>

            <div class="meta-grid">
              <div class="meta-row">
                <span class="label">{{ t('classics.meta.year', '成书年代') }}</span>
                <span>{{ detail.year }}</span>
              </div>
              <div class="meta-row">
                <span class="label">{{ t('classics.meta.volumes', '卷数') }}</span>
                <span>{{ detail.volumes }}</span>
              </div>
              <div class="meta-row">
                <span class="label">{{ t('classics.meta.poetCount', '收录诗人') }}</span>
                <span>{{ detail.poetCount }}</span>
              </div>
              <div class="meta-row">
                <span class="label">{{ t('classics.meta.poemCount', '收录诗作') }}</span>
                <span>{{ detail.poemCount }}</span>
              </div>
            </div>

            <div class="hero-actions">
              <button class="btn primary">
                <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.747 0 3.332.477 4.5 1.253v13C19.832 18.477 18.247 18 16.5 18c-1.746 0-3.332.477-4.5 1.253" />
                </svg>
                {{ t('classics.searchFull', '全文检索') }}
              </button>
              <button class="btn ghost">
                <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4-4 4m0 0-4-4m4 4V4" />
                </svg>
                {{ t('classics.downloadCatalog', '目录下载') }}
              </button>
            </div>
          </div>
        </div>

        <div class="section">
          <h3><span class="marker">I.</span> {{ t('classics.summary', '典籍提要') }}</h3>
          <p class="paragraph">{{ detail.summary }}</p>
        </div>

        <div class="section">
          <div class="section-head">
            <h3><span class="marker">II.</span> {{ t('classics.featured', '收录名篇') }}</h3>
            <span class="muted small">{{ t('classics.featuredNote', '精选展示') }}</span>
          </div>
          <div class="featured-list">
            <RouterLink
              v-for="poem in detail.featured"
              :key="poem.id || poem.title"
              :to="poem.id ? `/poems/${poem.id}` : '/poems'"
              class="featured-card"
            >
              <div class="accent"></div>
              <div class="card-head">
                <h4>{{ poem.title }}</h4>
                <span class="pill subtle">{{ poem.volume }}</span>
              </div>
              <div class="card-meta">
                <span>{{ poem.author }}</span>
                <span class="dot"></span>
                <span>{{ poem.dynasty }}</span>
                <span class="dot"></span>
                <span>{{ poem.category }}</span>
              </div>
              <p class="snippet">{{ poem.snippet }}</p>
              <span class="read-more">{{ t('common.viewMore', '阅读全文 →') }}</span>
            </RouterLink>
          </div>
          <div class="text-center more-link">
            <RouterLink :to="`/poems?keyword=${encodeURIComponent(detail.title)}`">{{ t('classics.morePoems', '加载更多诗文...') }}</RouterLink>
          </div>
        </div>

        <div class="footer-bar">
          <div class="muted small">ID: #{{ detail.id }}</div>
          <div class="action-row">
            <button class="pill-btn">{{ t('common.collect', '收藏典籍') }}</button>
            <button class="pill-btn ghost">{{ t('common.copy', '引用格式') }}</button>
          </div>
        </div>
      </section>
    </template>

    <template #side>
      <div class="side">
        <div class="card side-card bordered">
          <h4 class="side-title">{{ t('classics.edition', '版本档案') }}</h4>
          <div class="stat-row">
            <span>{{ t('classics.meta.versionType', '版本类型') }}</span>
            <span class="strong">{{ detail.stats.edition }}</span>
          </div>
          <div class="stat-row">
            <span>{{ t('classics.meta.institute', '收藏机构') }}</span>
            <span class="strong">{{ detail.stats.institute }}</span>
          </div>
          <div class="stat-row">
            <span>{{ t('classics.meta.font', '字体') }}</span>
            <span class="strong">{{ detail.stats.font }}</span>
          </div>
          <div class="stat-row">
            <span>{{ t('classics.meta.status', '状态') }}</span>
            <span class="strong success">{{ detail.stats.status }}</span>
          </div>
        </div>

        <div class="card side-card">
          <h4 class="side-title">{{ t('classics.contributors', '本集收录名家') }}</h4>
          <ul class="contributors">
            <li v-for="poet in detail.contributors" :key="poet.id">
              <RouterLink :to="`/poets/${poet.id}`" class="contributor">
                <img :src="poet.avatar" :alt="poet.name" />
                <span class="name">{{ poet.name }}</span>
                <span class="range">{{ poet.range }}</span>
              </RouterLink>
            </li>
          </ul>
        </div>

        <div class="card side-card bordered">
          <h4 class="side-title">{{ t('poet.stats', '互动数据') }}</h4>
          <div class="stat-row">
            <span>{{ t('common.like', '点赞') }}</span>
            <span class="strong">{{ detail?.stats?.likes ?? detail?.likeCount ?? 0 }}</span>
          </div>
          <div class="stat-row">
            <span>{{ t('common.collect', '收藏') }}</span>
            <span class="strong">{{ detail?.stats?.collects ?? detail?.collectCount ?? 0 }}</span>
          </div>
          <div class="stat-row">
            <span>{{ t('poet.viewCount', '浏览数') }}</span>
            <span class="strong">{{ detail?.stats?.views ?? detail?.viewCount ?? 0 }}</span>
          </div>
        </div>

        <div class="card side-card callout">
          <div class="callout-icon">
            <svg viewBox="0 0 24 24" stroke="currentColor" fill="none">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="m10 14 2-2m0 0 2-2m-2 2-2-2m2 2 2 2m7-2a9 9 0 1 1-18 0 9 9 0 0 1 18 0z" />
            </svg>
          </div>
          <div class="callout-title">{{ t('poet.unverified', '待考证') }}</div>
          <p class="muted small">{{ t('poet.unverifiedDesc', '此条目关键词与标签尚未考证，欢迎补充。') }}</p>
        </div>
      </div>
    </template>
  </DetailPage>
</template>

<style scoped>
.card {
  background: #fff;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  box-shadow: 0 10px 18px -16px rgba(0, 0, 0, 0.25);
}
.main-card {
  padding: 2rem;
}
.main-card.is-hydrating { opacity: 0.85; }

.hero {
  display: grid;
  grid-template-columns: 1fr;
  gap: 1.5rem;
  border-bottom: 1px solid #f1f5f9;
  padding-bottom: 1.5rem;
}
.cover-wrap {
  display: flex;
  justify-content: center;
}
.book-cover-container {
  width: 160px;
  height: 220px;
  box-shadow:
    -1px 0 2px rgba(255,255,255,0.3),
    -3px 0 5px rgba(0,0,0,0.1),
    8px 8px 20px rgba(0,0,0,0.25);
  background-image: url('https://www.transparenttextures.com/patterns/paper.png');
  position: relative;
  display: flex;
  align-items: center;
  justify-content: center;
  border-left: 4px solid rgba(255, 255, 255, 0.1);
}
.book-cover-inner {
  background: rgba(255, 255, 255, 0.9);
  width: 70%;
  height: 85%;
  box-shadow: inset 0 1px 4px rgba(0,0,0,0.1);
  padding: 1rem 0.5rem;
  display: flex;
  flex-direction: column;
  align-items: center;
}
.cover-title {
  font-family: var(--font-serif);
  font-size: 1.2rem;
  font-weight: 800;
  writing-mode: vertical-rl;
  text-orientation: upright;
  letter-spacing: 0.2em;
  margin: 0.4rem 0;
  color: var(--stanford-black);
}
.cover-label-top,
.cover-label-bottom {
  font-size: 0.65rem;
  color: #6b7280;
}

.hero-text h1 {
  font-family: var(--font-serif);
  font-size: 2rem;
  font-weight: 800;
  color: var(--stanford-black);
  margin: 0.25rem 0 0.35rem;
}
.hero-text .meta {
  color: #6b7280;
  font-size: 0.95rem;
  margin-bottom: 0.75rem;
}
.badge {
  display: inline-block;
  padding: 0.25rem 0.6rem;
  background: rgba(140, 21, 21, 0.1);
  color: var(--stanford-red);
  font-weight: 800;
  border-radius: 4px;
  font-size: 0.75rem;
}
.meta-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(160px, 1fr));
  gap: 0.65rem 1rem;
  margin-bottom: 1rem;
}
.meta-row {
  display: flex;
  justify-content: space-between;
  border-bottom: 1px solid #f1f5f9;
  padding-bottom: 0.4rem;
  color: #4b5563;
  font-size: 0.95rem;
}
.meta-row .label { color: #9ca3af; }

.hero-actions {
  display: flex;
  flex-wrap: wrap;
  gap: 0.6rem;
}
.btn {
  display: inline-flex;
  align-items: center;
  gap: 0.4rem;
  padding: 0.55rem 0.95rem;
  border-radius: 6px;
  font-weight: 800;
  font-size: 0.9rem;
  border: 1px solid transparent;
  cursor: pointer;
}
.btn .icon { width: 16px; height: 16px; }
.btn.primary {
  background: var(--stanford-red);
  color: white;
  border-color: var(--stanford-red);
}
.btn.primary:hover { background: #820000; }
.btn.ghost {
  background: white;
  border-color: #e5e7eb;
  color: #4b5563;
}
.btn.ghost:hover { border-color: var(--stanford-red); color: var(--stanford-red); }

.section { margin-top: 1.6rem; }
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
  margin-top: 0.8rem;
  color: #4b5563;
  line-height: 1.8;
  font-size: 0.95rem;
  text-align: justify;
}
.section-head {
  display: flex;
  align-items: baseline;
  justify-content: space-between;
  gap: 0.75rem;
  border-bottom: 1px solid #f1f5f9;
  padding-bottom: 0.6rem;
}
.muted { color: #9ca3af; }
.muted.small { font-size: 0.8rem; }

.featured-list {
  display: grid;
  grid-template-columns: 1fr;
  gap: 0.9rem;
  margin-top: 0.8rem;
}
.featured-card {
  display: block;
  position: relative;
  padding: 0.9rem 1rem 0.9rem 1.2rem;
  border: 1px solid #f1f5f9;
  border-radius: 6px;
  background: #fdfdfb;
  transition: all 0.2s ease;
  color: inherit;
  text-decoration: none;
}
.featured-card .accent {
  position: absolute;
  left: 0;
  top: 0;
  width: 4px;
  height: 100%;
  background: #e5e7eb;
  transition: background-color 0.2s ease;
}
.featured-card:hover {
  border-color: rgba(140, 21, 21, 0.3);
  background: #fff5f5;
}
.featured-card:hover .accent { background: var(--stanford-red); }
.card-head {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 0.75rem;
}
.card-head h4 {
  font-weight: 800;
  color: var(--stanford-black);
}
.pill.subtle {
  background: #f1f5f9;
  border-radius: 12px;
  padding: 0.2rem 0.55rem;
  font-size: 0.75rem;
  color: #6b7280;
}
.card-meta {
  display: flex;
  align-items: center;
  gap: 0.35rem;
  color: #6b7280;
  font-size: 0.85rem;
  margin-top: 0.3rem;
}
.dot {
  width: 4px;
  height: 4px;
  border-radius: 999px;
  background: #d1d5db;
}
.snippet {
  color: #4b5563;
  font-size: 0.95rem;
  font-family: var(--font-serif);
  margin-top: 0.45rem;
}
.read-more {
  display: inline-block;
  margin-top: 0.35rem;
  color: var(--stanford-red);
  font-weight: 800;
  font-size: 0.85rem;
  opacity: 0;
  transition: opacity 0.2s ease;
}
.featured-card:hover .read-more { opacity: 1; }
.more-link { margin-top: 0.8rem; }
.more-link a { color: #6b7280; border-bottom: 1px solid transparent; }
.more-link a:hover { color: var(--stanford-red); border-color: var(--stanford-red); }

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
.pill-btn:hover {
  background: #fff1f2;
  color: var(--stanford-red);
  border-color: var(--stanford-red);
}
.pill-btn.ghost:hover {
  background: #eff6ff;
  color: #2563eb;
  border-color: #bfdbfe;
}

.side {
  display: grid;
  grid-template-columns: 1fr;
  gap: 1rem;
}
.side-card { padding: 1rem; }
.side-card.bordered { border-top: 4px solid var(--stanford-black); }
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
.strong.success { color: #15803d; }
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

.contributors { display: grid; gap: 0.65rem; }
.contributor {
  display: grid;
  grid-template-columns: auto 1fr;
  grid-template-rows: auto auto;
  column-gap: 0.6rem;
  row-gap: 0.15rem;
  align-items: center;
  text-decoration: none;
  color: inherit;
}
.contributor img {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  object-fit: cover;
  grid-row: 1 / span 2;
  border: 1px solid #e5e7eb;
}
.contributor .name { font-weight: 800; color: var(--stanford-black); }
.contributor .range { font-size: 0.8rem; color: #9ca3af; }
.contributor:hover .name { color: var(--stanford-red); }

@media (min-width: 992px) {
  .hero { grid-template-columns: auto 1fr; align-items: center; }
  .cover-wrap { justify-content: flex-start; }
}
</style>
