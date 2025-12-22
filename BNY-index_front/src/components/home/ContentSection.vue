<script setup>
import { computed, onMounted, ref } from 'vue'
import { RouterLink } from 'vue-router'
import { useLocaleStore } from '@/stores/locale'
import { getHomeLatestNews } from '@/api/news'

const { locale } = useLocaleStore()
const articles = ref([])

const fallbackArticles = [
  {
    id: 'poetry-road',
    image: '/img/研究1.jpg',
    category: '唐诗之路',
    title: '重走浙东唐诗之路：数字化地图发布',
    desc: '通过 GeoAI 复原 400 余位唐代诗人游历浙东的路线图，再现千年前的山水诗情。',
    date: '2025 年 11 月 20 日',
    link: '/news/poetry-road'
  },
  {
    id: 1,
    image: '/img/主页2.jpg',
    category: '文化保留',
    title: '石佛寺实地考察与文献整理',
    desc: '深入绍兴石佛寺，对石宕进行影像归档与园林结构数字化。',
    date: '2025 年 10 月 15 日',
    link: '/news/1'
  },
  {
    id: 2,
    image: '/img/研究3.avif',
    category: '地方诗文',
    title: '浙东千年：诗文的博物馆',
    desc: '建立开放声音数据库，收录流失在民间的珍贵越剧唱段录音。',
    date: '2025 年 11 月 08 日',
    link: '/news/2'
  }
]

const statsZh = [
  { id: 1, number: '2K+', label: '诗文数字化', colorClass: 'border-stanford-red' },
  { id: 2, number: '12', label: '在研项目', colorClass: 'border-palo-alto' },
  { id: 3, number: '20+', label: '合作学者', colorClass: 'border-palo-verde' },
  { id: 4, number: '2016', label: '工作室成立', colorClass: 'border-stanford-red' }
]

const statsEn = [
  { id: 1, number: '2K+', label: 'Digitized Poems', colorClass: 'border-stanford-red' },
  { id: 2, number: '12', label: 'Active Projects', colorClass: 'border-palo-alto' },
  { id: 3, number: '20+', label: 'Collaborators', colorClass: 'border-palo-verde' },
  { id: 4, number: '2016', label: 'Founded', colorClass: 'border-stanford-red' }
]

const formatDate = (value) => {
  if (!value) return ''
  const d = new Date(value)
  if (Number.isNaN(d.getTime())) return value
  return `${d.getFullYear()} 年 ${String(d.getMonth() + 1).padStart(2, '0')} 月 ${String(d.getDate()).padStart(2, '0')} 日`
}

const mapArticle = (item = {}) => ({
  id: item.id,
  image: item.cover_image || item.hero_image || item.image,
  category: item.badge || item.kicker || item.type,
  title: item.title,
  desc: item.summary || item.description,
  date: formatDate(item.publish_date || item.date),
  link: item.cta_link || `/news/${encodeURIComponent(item.id)}`
})

const fetchHomeNews = async () => {
  try {
    const res = await getHomeLatestNews()
    const list = res?.data?.items || res?.data?.data || res?.data?.rows
    articles.value = Array.isArray(list) && list.length ? list.map(mapArticle) : fallbackArticles
  } catch (error) {
    console.error('获取首页新闻失败', error)
    articles.value = fallbackArticles
  }
}

onMounted(fetchHomeNews)

const t = computed(() => {
  const zh = locale.value === 'zh'
  return zh
    ? {
        articles: articles.value,
        stats: statsZh,
        sectionTitle: '最新研究 & 动态',
        more: '查看更多项目 →',
        statsTitle: '为传统文化注入数字生命',
        statsDesc:
          '北宫南苑致力于通过现代技术手段，保护、整理并传播浙东地区丰富的文化遗产。从诗词到戏曲，从山水到建筑，我们用数字语言讲述东方故事。',
        statsCta: '成果项目库 →'
      }
    : {
        articles: articles.value,
        stats: statsEn,
        sectionTitle: 'Latest Research & News',
        more: 'View more projects →',
        statsTitle: 'Breathing Digital Life into Tradition',
        statsDesc:
          'We safeguard and share Eastern Zhejiang heritage with modern technology—from poetry to opera, landscapes to architecture—telling Eastern stories in a digital voice.',
        statsCta: 'Project Archive →'
      }
})
</script>

<template>
  <div>
    <section class="section-wrapper">
      <div class="container">
        <div class="section-header">
          <h2 class="section-title">{{ t.sectionTitle }}</h2>
          <RouterLink to="/news" class="view-more">{{ t.more }}</RouterLink>
        </div>

        <div class="cards-grid">
          <RouterLink
            v-for="item in t.articles"
            :key="item.id"
            class="card"
            :to="item.link"
          >
            <div class="card-image-box">
              <img :src="item.image" :alt="item.title" class="card-img" />
            </div>

            <div class="card-content">
              <div class="card-category">{{ item.category }}</div>
              <h3 class="card-title">{{ item.title }}</h3>
              <p class="card-excerpt">{{ item.desc }}</p>
              <span class="card-date">{{ item.date }}</span>
            </div>
          </RouterLink>
        </div>
      </div>
    </section>

    <section class="stats-section">
      <div class="container">
        <div class="stats-grid">
          <div class="stats-text">
            <h2 class="section-title">{{ t.statsTitle }}</h2>
            <p class="stats-desc">
              {{ t.statsDesc }}
            </p>
            <RouterLink to="/projects" class="stats-link">
              {{ t.statsCta }}
            </RouterLink>
          </div>

          <div class="stats-boxes">
            <div
              v-for="stat in t.stats"
              :key="stat.id"
              class="stat-box"
              :class="stat.colorClass"
            >
              <div class="stat-number">{{ stat.number }}</div>
              <div class="stat-label">{{ stat.label }}</div>
            </div>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<style scoped>
.section-wrapper {
  padding: 4rem 0;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: baseline;
  border-bottom: 1px solid #f3f4f6;
  padding-bottom: 1rem;
  margin-bottom: 2rem;
}

.section-title {
  font-family: var(--font-serif);
  font-size: 1.5rem;
  font-weight: 700;
  color: var(--stanford-black);
}

.view-more {
  color: var(--stanford-red);
  font-size: 0.875rem;
  font-weight: 600;
  display: none;
}

@media (min-width: 768px) {
  .section-title { font-size: 1.875rem; }
  .view-more { display: inline-block; }
}

.cards-grid {
  display: grid;
  grid-template-columns: 1fr;
  gap: 2rem;
}

@media (min-width: 768px) {
  .cards-grid {
    grid-template-columns: repeat(2, 1fr);
    column-gap: 2rem;
    row-gap: 3rem;
  }
}

@media (min-width: 1024px) {
  .cards-grid {
    grid-template-columns: repeat(3, 1fr);
  }
}

.card {
  display: flex;
  flex-direction: column;
  height: 100%;
  cursor: pointer;
  text-decoration: none;
  color: inherit;
  transition: transform 0.2s ease, box-shadow 0.25s ease;
}

.card-image-box {
  position: relative;
  overflow: hidden;
  margin-bottom: 1.25rem;
  border-radius: 0.125rem;
  box-shadow: 0 1px 2px rgba(0, 0, 0, 0.05);
}

.card-img {
  width: 100%;
  height: 14rem;
  object-fit: cover;
  transition: transform 0.5s ease-out;
}

.card:hover {
  transform: translateY(-4px);
  box-shadow: 0 14px 30px -20px rgba(0, 0, 0, 0.25);
}

.card:hover .card-img {
  transform: scale(1.04);
}

.card-content {
  flex: 1;
  display: flex;
  flex-direction: column;
}

.card-category {
  color: var(--stanford-red);
  font-weight: 700;
  font-size: 0.75rem;
  text-transform: uppercase;
  margin-bottom: 0.5rem;
}

.card-title {
  font-family: var(--font-serif);
  font-size: 1.25rem;
  font-weight: 700;
  line-height: 1.3;
  margin-bottom: 0.75rem;
  transition: color 0.2s ease, transform 0.2s ease;
}

.card:hover .card-title {
  color: var(--stanford-red);
  transform: translateY(-1px);
}

.card-excerpt {
  color: var(--stanford-grey);
  font-size: 0.875rem;
  line-height: 1.6;
  margin-bottom: 1rem;
  flex: 1;
}

.card-date {
  font-size: 0.75rem;
  color: #9ca3af;
  font-weight: 500;
  margin-top: auto;
}

.stats-section {
  background-color: #f5f7fa;
  border-top: 1px solid #e5e7eb;
  padding: 4rem 0 4.5rem;
}

.stats-grid {
  display: grid;
  grid-template-columns: 1fr;
  gap: 3rem;
  align-items: center;
}

@media (min-width: 1024px) {
  .stats-grid {
    grid-template-columns: 1.1fr 1fr;
    gap: 3.5rem;
  }
}

.stats-text .section-title {
  font-size: 2rem;
  margin-bottom: 1rem;
}

.stats-desc {
  margin: 1.2rem 0;
  color: var(--stanford-grey);
  line-height: 1.7;
}

.stats-link {
  color: var(--stanford-red);
  font-weight: 700;
  display: inline-flex;
  align-items: center;
  gap: 0.5rem;
  text-decoration: none;
}

.stats-link:hover { text-decoration: underline; }

.stats-boxes {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 1.25rem;
}

.stat-box {
  background: #fff;
  padding: 1.6rem 1.8rem;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  display: flex;
  flex-direction: column;
  gap: 0.35rem;
  position: relative;
}

.stat-box::before {
  content: '';
  position: absolute;
  left: 0;
  top: 0;
  bottom: 0;
  width: 4px;
  border-radius: 6px 0 0 6px;
  background: currentColor;
  opacity: 0.9;
}

.border-stanford-red { color: var(--stanford-red); }
.border-palo-alto { color: var(--palo-alto); }
.border-palo-verde { color: var(--palo-verde); }

.stat-number {
  font-size: 1.8rem;
  font-weight: 800;
  color: var(--stanford-black);
}

.stat-label {
  font-size: 0.95rem;
  color: #6b7280;
}
</style>
