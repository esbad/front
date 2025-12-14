<script setup>
import { ref, onMounted, watch, computed } from 'vue'
import { useRoute, RouterLink } from 'vue-router'
import { getPoemDetail } from '@/api/poem'
import DetailPage from '@/components/detail/DetailPage.vue'
import { useI18n } from '@/utils/i18n'

const fallback = {
  id: 20001,
  title: '梦游天姥吟留别',
  dynasty: '唐代',
  content:
    '海客谈瀛洲，烟涛微茫信难求。\n越人语天姥，云霞明灭或可睹。\n天姥连天向天横，势拔五岳掩赤城。\n天台四万八千丈，对此欲倒东南倾。\n我欲因之梦吴越，一夜飞度镜湖月。\n湖月照我影，送我至剡溪。\n谢公宿处今尚在，渌水荡漾清猿啼。\n脚著谢公屐，身登青云梯。\n半壁见海日，空中闻天鸡。\n千岩万转路不定，迷花倚石忽已暝。\n熊咆龙吟殷岩泉，栗深林兮惊层巅。\n云青青兮欲雨，水澹澹兮生烟。\n列缺霹雳，丘峦崩摧。\n洞天石扉，訇然中开。\n青冥浩荡不见底，日月照耀金银台。\n霓为衣兮风为马，云之君兮纷纷而来下。\n虎鼓瑟兮鸾回车，仙之人兮列如麻。\n忽魂悸以魄动，恍惊起而长嗟。\n惟觉时之枕席，失向来之烟霞。\n世间行乐亦如此，古来万事东流水。\n别君去兮何时还？且放白鹿青崖间，须行即骑访名山。\n安能摧眉折腰事权贵，使我不得开心颜！',
  notes:
    '天姥：山名，传有仙人。镜湖：在今浙江绍兴。谢公屐：谢灵运所穿木屐，登山便利。青云梯：形容山势高峻。列缺：闪电。金银台：神话中仙人所居。',
  background: '本诗作于天宝元年（742），李白游会稽时所作，借梦游天姥山，抒发对自由的追求与对权贵的不屑。',
  specificLocation: '会稽·天姥山',
  adminDistrict: '浙江绍兴',
  viewCount: 12403,
  isLiked: false,
  isCollected: false,
  author: {
    id: 1,
    name: '李白',
    dynasty: '唐代',
    bio: '字太白，号青莲居士。唐代伟大的浪漫主义诗人，被誉为“诗仙”。'
  },
  spots: [],
  tags: ['浪漫主义', '山水', '行旅'],
  keywords: []
}

const defaultContentLines = fallback.content
  .split('\n')
  .map((line) => line.trim())
  .filter(Boolean)
const defaultNotesList = fallback.notes
  .split('\n')
  .map((line) => line.trim())
  .filter(Boolean)
const defaultLocationLabel = [fallback.adminDistrict, fallback.specificLocation].filter(Boolean).join(' - ')

const route = useRoute()
const isHydrating = ref(false)
const detail = ref(normalizePoemDetail(fallback, true))
const highlightText = ref(route.query?.highlight || '')
const { t } = useI18n()

const contentStanzas = computed(() => {
  const lines = detail.value?.contentLines || []
  const groups = []
  let buffer = []

  lines.forEach((line) => {
    const normalized = typeof line === 'string' ? line : String(line ?? '')
    if (!normalized.trim()) {
      if (buffer.length) {
        groups.push(buffer)
        buffer = []
      }
      return
    }
    buffer.push(normalized)
  })

  if (buffer.length) groups.push(buffer)

  return groups.length ? groups : lines.length ? [lines] : []
})

const addLinkClass = (html) => {
  if (!html) return ''
  // 为没有 class 的 <a> 添加 word-link
  let output = html.replace(/<a(?![^>]*class=)/gi, '<a class="word-link" ')
  // 已有 class 的追加 word-link
  output = output.replace(/<a([^>]*class=[\"'])([^\"']*)([\"'])/gi, '<a$1$2 word-link$3')
  return output
}

const contentHtmlWithHighlight = computed(() => {
  if (!detail.value?.contentHtml) return ''
  const html = addLinkClass(detail.value.contentHtml)
  return wrapHighlight(html)
})

// 若 content_html 中找不到整段名句（可能被 <a> 等标签拆开），退回纯文本高亮
const shouldUsePlainHighlight = computed(() => {
  if (!highlightText.value) return false
  const html = detail.value?.contentHtml || ''
  return !!html && !html.includes(highlightText.value)
})

const escapeRegExp = (str) => str.replace(/[.*+?^${}()|[\]\\]/g, '\\$&')
const wrapHighlight = (text) => {
  if (!highlightText.value) return text
  const target = highlightText.value
  if (!target) return text

  // 先尝试整段高亮
  const wholeRegex = new RegExp(escapeRegExp(target), 'g')
  if (wholeRegex.test(text)) {
    return text.replace(wholeRegex, `<mark class="quote-highlight">${target}</mark>`)
  }

  // 若整段未匹配，按标点/空白拆分为片段逐一高亮（兼容后端仅用 \\n 换行的情况）
  const segments = target
    .split(/[，。,．、\\s]+/)
    .map((s) => s.trim())
    .filter(Boolean)

  if (!segments.length) return text

  const segRegex = new RegExp(segments.map(escapeRegExp).join('|'), 'g')
  return text.replace(segRegex, (m) => `<mark class="quote-highlight">${m}</mark>`)
}

const highlightLine = (line) => wrapHighlight(line)

function normalizePoemDetail(data = {}, useFallbackDefaults = false) {
  const base = data || {}

  const contentHtml = base.content_html || base.contentHtml || ''
  const rawContentLines = Array.isArray(base.content)
    ? base.content.map((line) => (typeof line === 'string' ? line.trimEnd() : line))
    : typeof base.content === 'string'
      ? base.content.split('\n').map((line) => line.trimEnd())
      : []

  const contentLines = (() => {
    const lines = rawContentLines.slice()
    while (lines.length && !String(lines[0] ?? '').trim()) lines.shift()
    while (lines.length && !String(lines[lines.length - 1] ?? '').trim()) lines.pop()

    // 若仍为单行内容，尝试按句号等标点自动分行
    if (lines.length <= 1) {
      const sourceText = Array.isArray(base.content)
        ? base.content.filter(Boolean).join('')
        : typeof base.content === 'string'
          ? base.content
          : ''
      const autoLines = sourceText
        .split(/(?<=[。！？；!?；])/)
        .map((item) => item.trim())
        .filter(Boolean)
      if (autoLines.length > 1) return autoLines
    }

    return lines
  })()

  const notesList = Array.isArray(base.notes)
    ? base.notes.filter(Boolean)
    : typeof base.notes === 'string'
      ? base.notes
          .split('\n')
          .map((line) => line.trim())
          .filter(Boolean)
      : []

  const author = base.author || {}
  const locationLabel = [base.adminDistrict, base.specificLocation].filter(Boolean).join(' · ')

  return {
    id: base.id ?? (useFallbackDefaults ? fallback.id : null),
    title: base.title ?? (useFallbackDefaults ? fallback.title : ''),
    dynasty: base.dynasty ?? (useFallbackDefaults ? fallback.dynasty : ''),
    contentHtml,
    contentLines: contentLines.length ? contentLines : useFallbackDefaults ? defaultContentLines : [],
    notesList: notesList.length ? notesList : useFallbackDefaults ? defaultNotesList : [],
    background: base.background || (useFallbackDefaults ? fallback.background : ''),
    specificLocation: base.specificLocation || '',
    adminDistrict: base.adminDistrict || '',
    locationLabel: locationLabel || (useFallbackDefaults ? defaultLocationLabel : ''),
    viewCount: base.viewCount ?? (useFallbackDefaults ? fallback.viewCount : 0),
    isLiked: typeof base.isLiked === 'boolean' ? base.isLiked : useFallbackDefaults ? fallback.isLiked : false,
    isCollected:
      typeof base.isCollected === 'boolean' ? base.isCollected : useFallbackDefaults ? fallback.isCollected : false,
    author: {
      id: author.id ?? (useFallbackDefaults ? fallback.author.id : null),
      name: author.name || (useFallbackDefaults ? fallback.author.name : '\u4f77\u540d'),
      dynasty: author.dynasty || (useFallbackDefaults ? fallback.author.dynasty : ''),
      bio: author.bio || (useFallbackDefaults ? fallback.author.bio : '')
    },
    spots: (base.spots || base.relatedSpots || (useFallbackDefaults ? fallback.spots : [])).map((spot) => ({
      id: spot.id,
      title: spot.title || spot.name || '',
      desc: spot.desc || spot.description || '',
      image: spot.image || spot.cover_image || '',
      link: spot.id ? `/landscapes/${spot.id}` : spot.link || '#'
    })),
    tags: base.tags || (useFallbackDefaults ? fallback.tags : []),
    keywords: base.keywords || (useFallbackDefaults ? fallback.keywords : [])
  }
}

const fetchDetail = async (id) => {
  if (!id) return

  isHydrating.value = true
  try {
    const res = await getPoemDetail(id)
    const payload = res?.data?.data
    const hasPayload = payload && typeof payload === 'object'
    detail.value = normalizePoemDetail(payload || {}, !hasPayload)
  } catch (error) {
    console.error('\u83b7\u53d6\u8bd7\u6587\u8be6\u60c5\u5931\u8d25', error)
    detail.value = normalizePoemDetail(fallback, true)
  } finally {
    setTimeout(() => {
      isHydrating.value = false
    }, 150)
  }
}

const handleCopy = async () => {
  const text = (detail.value?.contentLines || []).join('\\n')
  try {
    await navigator.clipboard.writeText(text)
    alert(t('common.copySuccess', '\u5df2\u590d\u5236\u8bd7\u6587'))
  } catch (e) {
    alert(t('common.copyFail', '\u590d\u5236\u5931\u8d25\uff0c\u8bf7\u624b\u52a8\u590d\u5236'))
  }
}

onMounted(() => {
  fetchDetail(route.params.id)
  highlightText.value = route.query?.highlight || ''
})

watch(
  () => route.params.id,
  (val) => fetchDetail(val)
)

watch(
  () => route.query?.highlight,
  (val) => {
    highlightText.value = val || ''
  }
)
</script>

<template>
  <DetailPage
    :breadcrumb="[
      { label: '首页', to: '/' },
      { label: route.query?.highlight ? t('common.quotesArchive', '名句典藏') : t('common.poemArchive', '诗文典藏'), to: route.query?.highlight ? '/quotes' : '/poems' },
      { label: detail?.title || t('common.poems', '诗文详情') }
    ]"
  >
    <template #main>
      <section class="detail-card" :class="{ 'is-hydrating': isHydrating }">
        <div class="detail-header fade-in">
          <div class="top-line">
            <RouterLink v-if="detail?.locationLabel" to="#" class="location">
              <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657 13.414 20.9a1.998 1.998 0 0 1-2.827 0l-4.244-4.243a8 8 0 1 1 11.314 0z" />
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 1 1-6 0 3 3 0 0 1 6 0z" />
              </svg>
              {{ t('poem.createdAtLabel', '\u521b\u4f5c\u4e8e\uff1a') }}{{ detail.locationLabel }}
            </RouterLink>
            <span class="view-count" v-if="detail?.viewCount !== null && detail?.viewCount !== undefined">
              <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 1 1-6 0 3 3 0 0 1 6 0z" />
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.477 0 8.268 2.943 9.542 7-1.274 4.057-5.065 7-9.542 7-4.477 0-8.268-2.943-9.542-7z" />
              </svg>
              {{ detail.viewCount }} {{ t('common.viewCountUnit', '\u6b21\u6d4f\u89c8') }}
            </span>
          </div>

          <h1>{{ detail?.title }}</h1>

          <div class="meta">
            <RouterLink
              class="pill"
              :to="detail?.dynasty
                ? `/poems?dynasty=${encodeURIComponent(detail.dynasty)}${detail?.author?.id ? `&poetId=${detail.author.id}` : ''}`
                : '/poems'"
            >
              [{{ detail?.dynasty || 'Dynasty' }}]
            </RouterLink>
            <span class="dot"></span>
            <RouterLink :to="detail?.author?.id ? `/poets/${detail.author.id}` : '/poets'" class="author">
              {{ detail?.author?.name || '\u4f77\u540d' }}
            </RouterLink>
          </div>
        </div>

        <div class="poem-text fade-in">
          <div v-if="detail?.contentHtml && !shouldUsePlainHighlight" class="poem-html" v-html="contentHtmlWithHighlight"></div>
          <div v-else class="poem-columns">
            <div class="poem-stanza" v-for="(stanza, stanzaIdx) in contentStanzas" :key="stanzaIdx">
              <p
                class="poem-line"
                v-for="(line, idx) in stanza"
                :key="idx"
                v-html="highlightLine(line)"
              ></p>
            </div>
          </div>
        </div>

        <div class="section fade-in" v-if="(detail?.notesList || []).length">
          <h3><span class="marker">I.</span> {{ t('poem.notes', '\u6ce8\u91ca\u7b3b\u6ce8') }}</h3>
          <ul class="notes-grid">
            <li v-for="(item, idx) in detail?.notesList" :key="idx">
              {{ item }}
            </li>
          </ul>
        </div>

        <div class="section fade-in" v-if="detail?.background">
            <h3><span class="marker">II.</span> {{ t('poem.background', '\u5199\u4f5c\u80cc\u666f') }}</h3>
          <p class="paragraph">
            {{ detail?.background }}
          </p>
        </div>

        <div class="section fade-in" v-if="detail?.spots?.length">
            <h3><span class="marker">III.</span> {{ t('poem.relatedSpots', '\u76f8\u5173\u666f\u70b9') }}</h3>
          <div class="spots-window no-scrollbar">
            <div class="spots">
              <div v-for="spot in detail.spots" :key="spot.title" class="spot-card">
                <div class="spot-text">
                  <h4>{{ spot.title }}</h4>
                  <p>{{ spot.desc }}</p>
                  <RouterLink :to="spot.link || '#'" class="spot-link">{{ '\u63a2\u7d22\u6b64\u5730\u5730\u56fe & \u66f4\u591a\u8bd7\u6587 \u2192' }}</RouterLink>
                </div>
                <img v-if="spot.image" :src="spot.image" :alt="spot.title" />
              </div>
            </div>
          </div>
        </div>

        <div class="actions">
          <button class="action-btn" :class="{ active: detail?.isLiked }">
            <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 0 0 0 6.364L12 20.364l7.682-7.682a4.5 4.5 0 0 0-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 0 0-6.364 0z" />
            </svg>
              {{ detail?.isLiked ? t('common.liked', '\u5df2\u70b9\u8d5e') : t('common.like', '\u70b9\u8d5e') }}
          </button>
          <button class="action-btn" :class="{ active: detail?.isCollected }">
            <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 5a2 2 0 0 1 2-2h10a2 2 0 0 1 2 2v16l-7-3.5L5 21V5z" />
            </svg>
              {{ detail?.isCollected ? t('common.collected', '\u5df2\u6536\u85cf') : t('common.collect', '\u6536\u85cf') }}
          </button>
          <button class="action-btn" @click="handleCopy">
            <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 5H6a2 2 0 0 0-2 2v12a2 2 0 0 0 2 2h10a2 2 0 0 0 2-2v-1M8 5a2 2 0 0 0 2 2h2a2 2 0 0 0 2-2M8 5a2 2 0 0 1 2-2h2a2 2 0 0 1 2 2m0 0h2a2 2 0 0 1 2 2v3m2 4H10m0 0 3-3m-3 3 3 3" />
            </svg>
              {{ t('common.copy', '\u590d\u5236') }}
          </button>
          <button class="icon-btn" :title="'\u7ea0\u9519\u53cd\u9988'">
            <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z" />
            </svg>
          </button>
        </div>
      </section>
    </template>

    <template #side>
      <div class="side">
        <div class="side-card image-card">
          <img src="https://images.unsplash.com/photo-1532598187460-98fe8826d1e2?q=80&w=1964&auto=format&fit=crop" alt="illustration" />
          <div class="caption">{{ t('common.viewMore', '\u6708\u4e0b\u72ec\u914c\u56fe\u610f') }}</div>
        </div>

        <div class="side-card author-card">
          <div class="author-info">
            <img src="https://images.unsplash.com/photo-1552083375-1447ce886485?q=80&w=2070&auto=format&fit=crop" alt="author" />
            <div>
              <h3>
                <RouterLink :to="detail?.author?.id ? `/poets/${detail.author.id}` : '/poets'">
                  {{ detail?.author?.name || '\u4f77\u540d' }}
                </RouterLink>
              </h3>
              <p class="author-meta">{{ detail?.author?.dynasty || '\u8bd7\u4eba' }}</p>
            </div>
          </div>
          <p class="author-desc">{{ detail?.author?.bio }}</p>
          <RouterLink
            :to="detail?.author?.id ? `/poets/${detail.author.id}` : '/poets'"
            class="author-link"
          >
            {{ '\u67e5\u770b\u5b8c\u6574\u751f\u5e73' }}
          </RouterLink>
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

        <div class="card side-card callout">
          <div class="callout-icon">
            <svg viewBox="0 0 24 24" stroke="currentColor" fill="none">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="m10 14 2-2m0 0 2-2m-2 2-2-2m2 2 2 2m7-2a9 9 0 1 1-18 0 9 9 0 0 1 18 0z" />
            </svg>
          </div>
          <div class="callout-title">{{ t('poet.unverified', '\u5f85\u8003\u8bc1') }}</div>
          <p class="muted small">{{ t('poet.unverifiedDesc', '\u672c\u8bd7\u6587\u5173\u952e\u8bcd\u548c\u5206\u7c7b\u6807\u7b7e\u9879\u76ee\u5c1a\u672a\u8003\u8bc1\uff0c\u6b22\u8fce\u8865\u5145\u3002') }}</p>
        </div>
      </div>
    </template>
  </DetailPage>
</template>

<style scoped>
.detail-card {
  background: white;
  border: 1px solid #e5e7eb;
  padding: 2rem;
  border-radius: 6px;
  box-shadow: 0 10px 18px -16px rgba(0, 0, 0, 0.25);
}
.detail-card.is-hydrating {
  opacity: 0.75;
  transition: opacity 0.28s ease;
}

.fade-in {
  transition: opacity 0.25s ease, transform 0.25s ease;
}
.detail-card.is-hydrating .fade-in {
  opacity: 0.85;
  transform: translateY(2px);
}

.detail-header {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 0.5rem;
}
.top-line {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 0.6rem;
  font-size: 0.9rem;
  color: #6b7280;
}
.detail-header h1 {
  width: 100%;
  font-family: var(--font-serif);
  font-size: 1.8rem;
  font-weight: 800;
  color: var(--stanford-black);
  margin: 0.25rem 0 0.4rem;
  text-align: center;
}
.detail-header .meta {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  align-items: center;
  gap: 0.75rem;
  font-size: 1rem;
  font-weight: 700;
  color: #6b7280;
}
.pill { color: var(--stanford-red); }
.author { font-weight: 800; color: var(--stanford-black); font-size: 1.05rem; }
.location { display: inline-flex; align-items: center; gap: 0.35rem; color: #6b7280; }
.view-count { display: inline-flex; align-items: center; gap: 0.3rem; color: #9ca3af; }
.icon {
  width: 14px;
  height: 14px;
}
.dot {
  width: 4px;
  height: 4px;
  border-radius: 999px;
  background: #d1d5db;
}

.poem-text {
  max-width: 760px;
  margin: 1.5rem auto 2rem;
  padding: 1.2rem 1.5rem;
  background: linear-gradient(180deg, #fdfcf7 0%, #fff 100%);
  border: 1px solid #f3f4f6;
  border-radius: 10px;
  box-shadow: inset 0 1px 0 rgba(255, 255, 255, 0.8), 0 8px 20px -18px rgba(0, 0, 0, 0.35);
  text-align: center;
}
.poem-columns {
  column-count: 1;
  column-gap: 0;
}
.poem-stanza {
  break-inside: avoid;
  padding: 0.2rem 0;
}
.poem-stanza + .poem-stanza {
  margin-top: 0.85rem;
  padding-top: 0.7rem;
  border-top: 1px dashed #e5e7eb;
}
.poem-line {
  margin: 0.15rem 0;
  font-family: var(--font-serif);
  font-size: 1.05rem;
  line-height: 1.95;
  letter-spacing: 0.04em;
  color: var(--stanford-black);
  text-align: center;
  text-indent: 0;
}
:deep(.word-link) {
  color: var(--stanford-red);
  font-weight: 800;
  text-decoration: none;
  padding: 0 0.05em;
}
:deep(.word-link:hover) {
  text-decoration: underline;
}
:deep(.word-link.is-highlight) {
  background: rgba(140, 21, 21, 0.08);
  border-radius: 2px;
}
:deep(.poem-html a.word-link) {
  color: var(--stanford-red);
  font-weight: 800;
  text-decoration: none;
}
:deep(.poem-html a.word-link:hover) {
  text-decoration: underline;
}
:deep(.quote-highlight) {
  position: relative;
  display: inline-block;
  background: transparent !important;
  color: var(--stanford-red) !important;
  font-weight: 800;
  text-decoration: none;
}
:deep(.quote-highlight)::before {
  content: '';
}
:deep(.quote-highlight)::after {
  content: '';
  position: absolute;
  left: 50%;
  bottom: -0.15em;
  width: 0;
  height: 2px;
  background: var(--stanford-red);
  transition: width 0.2s ease, left 0.2s ease;
}
:deep(.quote-highlight):hover::after {
  width: 100%;
  left: 0;
}

.section {
  margin-bottom: 1.75rem;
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
.marker { color: var(--stanford-red); }
.section ul {
  margin-top: 0.75rem;
  padding-left: 1.1rem;
  color: #4b5563;
  line-height: 1.7;
  font-size: 0.95rem;
  list-style: disc;
}
.section li + li { margin-top: 0.4rem; }
.notes-grid {
  column-count: 2;
  column-gap: 1.4rem;
  padding-left: 1.4rem;
}
.notes-grid li {
  break-inside: avoid;
  margin-bottom: 0.4rem;
}

@media (max-width: 768px) {
  .notes-grid {
    column-count: 1;
    padding-left: 1.1rem;
  }
}
.paragraph {
  color: #4b5563;
  line-height: 1.8;
  font-size: 0.95rem;
  text-align: justify;
}

.spots {
  display: grid;
  grid-template-columns: 1fr;
  gap: 1rem;
  margin-top: 0.75rem;
}
.spots-window {
  max-height: 360px;
  overflow-y: auto;
  padding-right: 0.25rem;
}
.spot-card {
  display: grid;
  grid-template-columns: 1fr;
  gap: 0.75rem;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  padding: 1rem;
  background: #fdfdfb;
}
.spot-text h4 { font-weight: 800; color: var(--stanford-black); margin-bottom: 0.4rem; }
.spot-text p { color: #4b5563; line-height: 1.6; font-size: 0.95rem; margin-bottom: 0.5rem; }
.spot-link { color: var(--stanford-red); font-weight: 700; font-size: 0.85rem; }
.spot-card img {
  width: 100%;
  height: 160px;
  object-fit: cover;
  border-radius: 4px;
}

.actions {
  display: flex;
  flex-wrap: wrap;
  gap: 0.6rem;
  border-top: 1px solid #f1f5f9;
  padding-top: 0.9rem;
}
.action-btn, .icon-btn {
  display: inline-flex;
  align-items: center;
  gap: 0.4rem;
  padding: 0.55rem 0.9rem;
  border-radius: 999px;
  background: #f8fafc;
  border: 1px solid #e5e7eb;
  color: #4b5563;
  font-weight: 700;
  font-size: 0.85rem;
  transition: all 0.15s ease;
}
.action-btn:hover, .icon-btn:hover {
  background: #fef2f2;
  border-color: var(--stanford-red);
  color: var(--stanford-red);
}
.action-btn.active {
  background: #fff1f2;
  border-color: var(--stanford-red);
  color: var(--stanford-red);
}
.icon-btn { padding: 0.55rem; }

.side {
  display: grid;
  grid-template-columns: 1fr;
  gap: 1rem;
}
.side-card {
  background: white;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  padding: 1rem;
}
.side-card.bordered {
  border-top: 4px solid var(--stanford-black);
}
.image-card img {
  width: 100%;
  aspect-ratio: 3 / 2;
  height: auto;
  border-radius: 4px;
  object-fit: cover;
}
.image-card .caption {
  text-align: center;
  padding-top: 0.6rem;
  border-top: 1px solid #f1f5f9;
  margin-top: 0.6rem;
  color: #6b7280;
  font-family: "Ma Shan Zheng", cursive;
}
.author-card {
  border-top: 4px solid var(--stanford-black);
}
.author-info {
  display: flex;
  align-items: center;
  gap: 0.6rem;
  margin-bottom: 0.75rem;
}
.author-info img {
  width: 48px;
  height: 48px;
  border-radius: 999px;
  object-fit: cover;
  border: 1px solid #e5e7eb;
}
.author-card h3 { font-weight: 800; color: var(--stanford-black); }
.author-meta { font-size: 0.75rem; letter-spacing: 0.08em; color: #9ca3af; text-transform: uppercase; }
.author-desc {
  color: #6b7280;
  font-size: 0.85rem;
  line-height: 1.6;
  margin-bottom: 0.75rem;
}
.author-link {
  display: block;
  text-align: center;
  padding: 0.5rem;
  border: 1px solid #e5e7eb;
  border-radius: 4px;
  font-weight: 700;
  font-size: 0.85rem;
  color: #4b5563;
  transition: all 0.15s ease;
}
.author-link:hover {
  background: var(--stanford-black);
  color: white;
  border-color: var(--stanford-black);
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

.tags-card h4 {
  font-weight: 800;
  color: #4b5563;
  font-size: 0.9rem;
  margin-bottom: 0.6rem;
}
.tag-wrap {
  display: flex;
  flex-wrap: wrap;
  gap: 0.4rem;
}
.tag-chip {
  display: inline-flex;
  align-items: center;
  gap: 0.3rem;
  padding: 0.4rem 0.6rem;
  border: 1px solid #e5e7eb;
  border-radius: 4px;
  font-size: 0.8rem;
  color: #4b5563;
  background: #fff;
  transition: all 0.15s ease;
}
.tag-chip span { color: #9ca3af; font-size: 0.75rem; }
.tag-chip:hover {
  border-color: var(--stanford-red);
  color: var(--stanford-red);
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
</style>
