<script setup>
import { ref, onMounted, watch } from 'vue'
import { RouterLink, useRoute } from 'vue-router'
import { getPoetDetail, getPoetPoems } from '@/api/library/poet'
import { toggleFavorite } from '@/api/user'
import DetailPage from '@/components/library/detail/DetailPage.vue'
import { useI18n } from '@/utils/i18n'

const fallback = {
  id: 1,
  name: '李白',
  dynasty: '唐',
  lifespan: '701-762',
  styleTitle: '字太白',
  alias: '号青莲居士',
  epithet: '诗仙',
  bioParagraphs: [
    '李白（701年－762年），字太白，号青莲居士，又号“谪仙人”。唐代伟大的浪漫主义诗人，与杜甫并称为“李杜”，被后人誉为“诗仙”。',
    '李白为人爽朗豪迈，乐于交友，嗜酒成癖，名列“酒中八仙”。一生足迹遍布大江南北，喜游名山大川，留下了大量名篇。'
  ],
  style: {
    desc: '诗风豪放飘逸，想象瑰丽大胆，语言清新自然，代表着盛唐气象中的浪漫主义高峰。',
    tags: ['浪漫主义', '豪放飘逸', '想象奇特']
  },
  works: [
    { id: 10086, title: '静夜思', category: '五言绝句', snippet: '床前明月光，疑是地上霜。' },
    { id: 10087, title: '将进酒', category: '乐府', snippet: '君不见黄河之水天上来，奔流到海不复回。' },
    { id: 10088, title: '蜀道难', category: '乐府', snippet: '噫吁嚱，危乎高哉！蜀道之难，难于上青天。' }
  ],
  workCount: 124,
  tags: ['唐', '浪漫主义', '道家'],
  viewCount: 102403,
  likeCount: 3200,
  collectCount: 580,
  stats: {
    poems: '124 首',
    tours: '4 次',
    places: '82 处'
  },
  portrait: 'https://images.unsplash.com/photo-1552083375-1447ce886485?q=80&w=1200&auto=format&fit=crop'
}

const route = useRoute()
const isHydrating = ref(false)
const detail = ref(normalizePoetDetail(fallback, true))
const worksLoading = ref(false)
const { t } = useI18n()

function splitLines(value) {
  if (Array.isArray(value)) return value.filter(Boolean)
  if (typeof value === 'string') {
    return value
      .split('\n')
      .map((v) => v.trim())
      .filter(Boolean)
  }
  return []
}

function mapPoemToWork(item = {}) {
  const contentText = Array.isArray(item.content)
    ? item.content.join('')
    : typeof item.content === 'string'
      ? item.content
      : ''
  const rawSnippet =
    item.snippet ||
    item.preview ||
    item.excerpt ||
    item.contentPreview ||
    item.firstLine ||
    contentText

  return {
    id: item.id || item.poemId || null,
    title: item.title || item.name || '',
    dynasty: item.dynasty || item.dynastyName || '',
    category: item.category || item.genre || item.form || '',
    snippet: rawSnippet ? String(rawSnippet).slice(0, 120) : ''
  }
}

function normalizePoetDetail(data = {}, useFallbackDefaults = false) {
  const base = data || {}
  const fallbackDetail = useFallbackDefaults ? fallback : {}
  const bioParagraphs = splitLines(base.bio || base.bioParagraphs)
  const worksSource = base.representativeWorks || base.works || base.poems || []
  const style = base.style || {}
  const stats = base.stats || {}

  const lifespanFromYears = [base.birthYear, base.deathYear].filter(Boolean).join(' - ')
  const resolvedWorkCount = base.poemCount ?? base.workCount ?? worksSource.length

  const mappedWorks = worksSource.map(mapPoemToWork).filter((w) => w.title)

  return {
    id: base.id ?? fallbackDetail.id ?? null,
    name: base.name || fallbackDetail.name || '',
    dynasty: base.dynasty || fallbackDetail.dynasty || '',
    lifespan: base.lifespan || base.birthDeath || lifespanFromYears || fallbackDetail.lifespan || '',
    styleTitle: base.zi || base.styleTitle || base.courtesyName || fallbackDetail.styleTitle || '',
    alias: base.hao || base.alias || fallbackDetail.alias || '',
    epithet: base.highlight || base.epithet || base.nickname || fallbackDetail.epithet || '',
    bioParagraphs: bioParagraphs.length ? bioParagraphs : fallbackDetail.bioParagraphs || [],
    style: {
      desc: style.desc || style.description || base.literaryStyle || (fallbackDetail.style || {}).desc || '',
      tags: style.tags || (fallbackDetail.style || {}).tags || []
    },
    works: mappedWorks.length ? mappedWorks : fallbackDetail.works || [],
    workCount: resolvedWorkCount || fallbackDetail.workCount || 0,
    tags: base.tags || fallbackDetail.tags || [],
    viewCount: base.viewCount ?? fallbackDetail.viewCount ?? 0,
    likeCount: base.likeCount ?? fallbackDetail.likeCount ?? 0,
    collectCount: base.collectCount ?? fallbackDetail.collectCount ?? 0,
    isVerified: base.is_verified ?? base.isVerified ?? 0,
    stats: {
      poems: stats.poems ?? resolvedWorkCount ?? (fallbackDetail.stats || {}).poems ?? '',
      tours: stats.tours ?? (fallbackDetail.stats || {}).tours ?? '',
      places: stats.places ?? (fallbackDetail.stats || {}).places ?? ''
    },
    portrait: base.portrait || base.avatarUrl || base.avatar || base.image || fallbackDetail.portrait || ''
  }
}

const fetchDetail = async (id) => {
  if (!id) return
  isHydrating.value = true
  try {
    const res = await getPoetDetail(id)
    const payload = res?.data?.data || res?.data || {}
    // 兼容 data.rows[0]
    const rowsPayload = Array.isArray(payload?.rows) ? payload.rows[0] : null
    const normalized = normalizePoetDetail(rowsPayload || payload, !rowsPayload && !Object.keys(payload || {}).length)
    detail.value = normalized
    maybeFetchWorks(normalized)
  } catch (error) {
    console.error('获取诗人详情失败', error)
    const normalized = normalizePoetDetail(fallback, true)
    detail.value = normalized
    maybeFetchWorks(normalized)
  } finally {
    setTimeout(() => {
      isHydrating.value = false
    }, 150)
  }
}

const maybeFetchWorks = async (payload) => {
  const poetId = payload?.id
  if (!poetId) return

  worksLoading.value = true
  try {
    const res = await getPoetPoems(poetId, { page: 1, size: 4 })
    const data = res?.data?.data || res?.data || {}
    const rows = Array.isArray(data?.rows) ? data.rows : data?.list || []
    const mapped = rows.map(mapPoemToWork).filter((w) => w.title)

    if (mapped.length) {
      detail.value = {
        ...payload,
        works: mapped,
        workCount: data.total ?? payload.workCount ?? mapped.length
      }
    }
  } catch (error) {
    console.error('获取代表作失败', error)
  } finally {
    worksLoading.value = false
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
      { label: t('common.poetsArchive', '诗人索引'), to: '/poets' },
      { label: detail?.name || t('common.poetsArchive', '诗人详情') }
    ]"
  >
    <template #main>
      <section class="card main-card" :class="{ 'is-hydrating': isHydrating }">
        <div class="hero">
          <h1>{{ detail?.name }}</h1>
          <div class="meta-line">
            <RouterLink
              v-if="detail?.dynasty"
              class="pill"
              :to="`/poems?dynasty=${encodeURIComponent(detail.dynasty)}&authorId=${detail.id}`"
            >
              {{ detail.dynasty }}
            </RouterLink>
            <span class="dot" v-if="detail?.lifespan"></span>
            <span v-if="detail?.lifespan">{{ detail.lifespan }}</span>
            <span class="dot" v-if="detail?.styleTitle"></span>
            <span v-if="detail?.styleTitle">{{ detail.styleTitle }}</span>
            <span class="dot" v-if="detail?.alias"></span>
            <span v-if="detail?.alias">{{ detail.alias }}</span>
            <span class="dot" v-if="detail?.epithet"></span>
            <span v-if="detail?.epithet" class="highlight">“{{ detail.epithet }}”</span>
          </div>
        </div>

        <div class="section" v-if="detail?.bioParagraphs?.length">
          <h3><span class="marker">I.</span> {{ t('poet.bio', '生平事迹') }}</h3>
          <p v-for="(p, idx) in detail.bioParagraphs" :key="idx" class="paragraph">
            {{ p }}
          </p>
        </div>

        <div class="section" v-if="detail?.style?.desc">
          <h3><span class="marker">II.</span> {{ t('poet.style', '文学风格') }}</h3>
          <div class="style-card">
            <div class="accent"></div>
            <p class="paragraph tight">{{ detail.style.desc }}</p>
            <div class="tag-row" v-if="detail.style.tags?.length">
              <span v-for="tag in detail.style.tags" :key="tag" class="chip muted">{{ tag }}</span>
            </div>
          </div>
        </div>

        <div class="section" v-if="detail?.works?.length || worksLoading">
          <h3><span class="marker">III.</span> {{ t('poet.works', '代表作品') }}</h3>
          <div class="works-window no-scrollbar" v-if="detail?.works?.length">
            <div class="works-list">
              <RouterLink
                v-for="work in detail.works"
                :key="work.id || work.title"
                :to="work.id ? `/poems/${work.id}` : '#'"
                class="work-card"
              >
                <div class="work-text">
                  <div class="work-meta" v-if="work.dynasty || work.category">
                    <span v-if="work.category" class="pill ghost">{{ work.category }}</span>
                    <span v-if="work.dynasty" class="pill pill-right">{{ work.dynasty }}</span>
                  </div>
                  <h4>{{ work.title }}</h4>
                  <p class="snippet" v-if="work.snippet">{{ work.snippet }}</p>
                  <div class="muted small" v-else>{{ t('common.noData', '暂无节选') }}</div>
                </div>
                <div class="work-arrow"></div>
              </RouterLink>
            </div>
          </div>
          <div v-else-if="worksLoading" class="muted small">{{ t('common.loading', '正在加载代表作') }}</div>
          <div v-else class="muted small">{{ t('common.noData', '暂未收录代表作') }}</div>
          <div class="text-center more-link" v-if="detail?.workCount || detail?.works?.length">
            <RouterLink :to="`/poems?authorId=${detail.id}`">
              {{
                t('poet.viewAllWorks', '查看收录的全部 {count} 首作品').replace(
                  '{count}',
                  detail.workCount || detail.works?.length || 0
                )
              }}
              >>
            </RouterLink>
          </div>
        </div>

        <div class="tags-row" v-if="detail?.tags?.length">
          <span class="muted small">{{ t('poet.tags', '标签') }}：</span>
          <RouterLink v-for="tag in detail.tags" :key="tag" to="#" class="chip link">#{{ tag }}</RouterLink>
        </div>

        <div class="footer-bar">
          <div class="muted small">
            Poet ID: #{{ detail?.id }} · {{ t('common.viewCountUnit', '访问') }} {{ detail?.viewCount?.toLocaleString?.() || detail?.viewCount || 0 }}
          </div>
          <div class="action-row">
            <button class="pill-btn">{{ t('common.like', '关注诗人') }}</button>
            <button class="pill-btn ghost">{{ t('common.collect', '分享生平') }}</button>
          </div>
        </div>
      </section>
    </template>

    <template #side>
      <div class="side">
        <div class="card side-card" v-if="detail?.portrait">
          <div class="portrait">
            <img :src="detail.portrait" :alt="detail.name" />
          </div>
          <div class="caption">{{ detail?.name }}（{{ detail?.lifespan }}）画像</div>
        </div>

        <div class="card side-card bordered">
          <h4 class="side-title">{{ t('poet.stats', '互动数据') }}</h4>
          <div class="stat-row">
            <span>{{ t('common.like', '点赞') }}</span>
            <span class="strong">{{ detail.likeCount ?? 0 }}</span>
          </div>
          <div class="stat-row">
            <span>{{ t('common.collect', '收藏') }}</span>
            <span class="strong">{{ detail.collectCount ?? 0 }}</span>
          </div>
          <div class="stat-row">
            <span>{{ t('poet.viewCount', '浏览数') }}</span>
            <span class="strong">{{ detail.viewCount ?? 0 }}</span>
          </div>
        </div>

        <div class="card side-card callout" v-if="detail?.isVerified === 0">
          <div class="callout-icon">
            <svg viewBox="0 0 24 24" stroke="currentColor" fill="none">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="m10 14 2-2m0 0 2-2m-2 2-2-2m2 2 2 2m7-2a9 9 0 1 1-18 0 9 9 0 0 1 18 0z" />
            </svg>
          </div>
          <div class="callout-title">{{ t('poet.unverified', '待考证') }}</div>
          <p class="muted small">{{ t('poet.unverifiedDesc', '此诗人条目尚未完成考证，欢迎补充。') }}</p>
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
.main-card.is-hydrating {
  opacity: 0.82;
  transition: opacity 0.25s ease;
}
.hero h1 {
  font-family: var(--font-serif);
  font-size: 2.1rem;
  font-weight: 800;
  text-align: center;
  color: var(--stanford-black);
  margin-bottom: 0.6rem;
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
.pill {
  background: #f3f4f6;
  padding: 0.25rem 0.5rem;
  border-radius: 4px;
  font-size: 0.85rem;
}
.dot {
  width: 4px;
  height: 4px;
  border-radius: 999px;
  background: #d1d5db;
}
.highlight {
  color: var(--stanford-red);
  font-weight: 800;
}
.section {
  margin-top: 1.5rem;
}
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
.marker {
  color: var(--stanford-red);
}
.paragraph {
  margin-top: 0.9rem;
  color: #4b5563;
  line-height: 1.8;
  font-size: 0.95rem;
  text-align: justify;
}
.paragraph.tight {
  margin-top: 0.4rem;
}

.stats-row {
  display: flex;
  flex-wrap: wrap;
  gap: 0.6rem;
}
.stat-chip {
  padding: 0.6rem 0.9rem;
  border-radius: 6px;
  border: 1px solid #f1f5f9;
  background: #fdfdfb;
  min-width: 120px;
}
.stat-chip .label {
  display: block;
  color: #9ca3af;
  font-size: 0.75rem;
}
.stat-chip .value {
  display: block;
  color: var(--stanford-black);
  font-weight: 800;
  font-size: 1rem;
}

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
  top: 0;
  left: 0;
  width: 4px;
  height: 100%;
  background: var(--stanford-red);
  opacity: 0.08;
  transition: opacity 0.2s ease;
}
.style-card:hover .accent {
  opacity: 0.4;
}
.tag-row {
  display: flex;
  flex-wrap: wrap;
  gap: 0.4rem;
  margin-top: 0.75rem;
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
.chip.muted {
  color: #6b7280;
  background: #fff;
}
.chip.link {
  color: #4b5563;
  background: #fff;
  transition: all 0.15s ease;
}
.chip.link:hover {
  color: var(--stanford-red);
  border-color: var(--stanford-red);
}

.works-window {
  max-height: 320px;
  overflow-y: auto;
  padding-right: 0.25rem;
}
.works-list {
  display: grid;
  grid-template-columns: 1fr;
  gap: 0.75rem;
  margin-top: 0.75rem;
}
.work-card {
  display: grid;
  grid-template-columns: 1fr auto;
  align-items: center;
  gap: 0.75rem;
  padding: 0.95rem 1rem;
  border: 1px solid #f1f5f9;
  border-radius: 6px;
  background: #fff;
  transition: all 0.2s ease;
  text-decoration: none;
  color: inherit;
}
.work-card:hover {
  border-color: rgba(140, 21, 21, 0.3);
  background: #fff5f5;
}
.work-text h4 {
  margin: 0 0 0.35rem;
  font-weight: 800;
  color: var(--stanford-black);
}
.work-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 0.35rem;
  margin-bottom: 0.25rem;
}
.work-meta .pill {
  background: #f3f4f6;
  border: 1px solid #e5e7eb;
  color: #4b5563;
  font-size: 0.75rem;
  padding: 0.2rem 0.5rem;
}
.work-meta .pill.ghost {
  background: #fff;
}
.work-meta .pill-right {
  margin-left: auto;
}
.muted {
  color: #9ca3af;
}
.muted.small {
  font-size: 0.8rem;
}
.snippet {
  color: #6b7280;
  font-size: 0.9rem;
  font-family: var(--font-serif);
  line-height: 1.5;
}
.more-link {
  margin-top: 0.7rem;
}
.more-link a {
  color: #6b7280;
  border-bottom: 1px solid transparent;
}
.more-link a:hover {
  color: var(--stanford-red);
  border-color: var(--stanford-red);
}
.work-arrow {
  color: var(--stanford-red);
  font-weight: 800;
  font-size: 1.25rem;
  padding-left: 0.35rem;
}

.tags-row {
  display: flex;
  gap: 0.4rem;
  align-items: center;
  margin-top: 1rem;
}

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
.action-row {
  display: flex;
  gap: 0.5rem;
  flex-wrap: wrap;
}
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
.side-card {
  padding: 1rem;
}
.side-card.bordered {
  border-top: 4px solid var(--stanford-black);
}
.portrait img {
  width: 100%;
  border-radius: 6px;
  object-fit: cover;
  filter: grayscale(0.2);
  transition: filter 0.3s ease;
}
.portrait img:hover {
  filter: grayscale(0);
}
.caption {
  margin-top: 0.5rem;
  text-align: center;
  color: #6b7280;
  font-size: 0.8rem;
  font-family: var(--font-serif);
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
.strong {
  font-weight: 800;
  color: var(--stanford-black);
}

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
.callout-link {
  display: inline-block;
  margin-top: 0.4rem;
  color: var(--stanford-red);
  font-weight: 800;
  border-bottom: 1px solid var(--stanford-red);
  padding-bottom: 2px;
}

@media (min-width: 1024px) {
  .grid-layout {
    grid-template-columns: 3fr 1.2fr;
  }
  .main-card {
    padding: 2.5rem;
  }
}
</style>
