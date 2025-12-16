<script setup>
import { computed, ref } from 'vue'
import NewsFeatured from '@/components/news/NewsFeatured.vue'
import NewsGrid from '@/components/news/NewsGrid.vue'

const categories = [
  { key: 'all', label: '全部内容' },
  { key: 'research', label: '项目研究' },
  { key: 'academic', label: '学术交流' },
  { key: 'service', label: '社会服务' },
  { key: 'competition', label: '竞赛回顾' },
  { key: 'field', label: '实地考察' }
]

const featured = {
  type: 'research',
  kicker: '唐诗之路 · GIS',
  title: '重走浙东唐诗之路：\n数字化时空地图正式发布',
  description:
    '经过三年的数据采集与算法模型构建，工作室成功复原了 400 余位唐代诗人游历浙东的路线图。该项目结合了 GeoAI 技术与历史文献考据，首次以动态可视化的形式再现了千年前的山水诗情。',
  date: '2025年 11月 20日',
  image: '/img/研究1.jpg',
  cta: '阅读完整报告 →'
}

const stories = [
  {
    id: 1,
    type: 'field',
    badge: '文化保留',
    title: '石佛寺实地考察与文献整理',
    description:
      '北宫南苑团队深入绍兴石佛寺，对石宕进行影像归档与园林结构数字化，探究人工开采与自然景观的共生关系。',
    date: '2025年 10月 15日',
    image: '/img/主页3.jpg'
  },
  {
    id: 2,
    type: 'service',
    badge: '地方诗文 · 口述历史',
    title: '浙东千年：声音博物馆计划启动',
    description:
      '我们正在建立一个开放的声音数据库，收录流失在民间的珍贵越剧唱段录音及地方方言吟诵的唐诗作品。',
    date: '2025年 11月 08日',
    image:
      'https://images.unsplash.com/photo-1516546453855-7d0904f36aa8?q=80&w=2070&auto=format&fit=crop'
  },
  {
    id: 3,
    type: 'academic',
    badge: '学术会议',
    title: '2025 数字人文与区域文化研讨会',
    description:
      '邀请来自斯坦福大学、浙江大学的学者，共同探讨 AI 技术在古籍修复与文化遗产传播中的应用前景。',
    date: '2025年 09月 20日',
    image:
      'https://images.unsplash.com/photo-1531403009284-440f080d1e12?q=80&w=2070&auto=format&fit=crop'
  },
  {
    id: 4,
    type: 'research',
    badge: '建筑扫描',
    title: '宁波天一阁藏书楼的三维点云重建',
    description:
      '运用 LiDAR 技术对亚洲最古老的藏书楼进行毫米级精度的三维存档，为古建修缮提供数据支持。',
    date: '2025年 08月 12日',
    image:
      'https://images.unsplash.com/photo-1599571234909-29ed5d1321d6?q=80&w=2070&auto=format&fit=crop'
  },
  {
    id: 5,
    type: 'research',
    badge: '学术发表',
    title: '《浙东唐诗之路文化遗产图录》正式出版',
    description:
      '历时两年的编纂工作圆满完成，本书系统梳理了诗路沿线的 450 处文化遗存点，由中华书局出版发行。',
    date: '2025年 07月 30日',
    image:
      'https://images.unsplash.com/photo-1544377193-33dcf4d68fb5?q=80&w=1932&auto=format&fit=crop'
  },
  {
    id: 6,
    type: 'competition',
    badge: '学生作品',
    title: '暑期实践：寻找消失的古渡口',
    description:
      '2025 年暑期社会实践团队深入曹娥江流域，寻访了 12 个已废弃的古渡口遗址，采集了大量口述史料。',
    date: '2025年 07月 15日',
    image:
      'https://images.unsplash.com/photo-1516975080664-ed2fc6a32937?q=80&w=2070&auto=format&fit=crop'
  }
]

const heroImage = '/img/主页2.jpg'
const activeCategory = ref('all')

const filteredStories = computed(() => {
  if (activeCategory.value === 'all') return stories
  return stories.filter((item) => item.type === activeCategory.value)
})

const setCategory = (key) => {
  activeCategory.value = key
}

const heroBackground = computed(() => ({
  backgroundImage:
    'linear-gradient(180deg, rgba(0,0,0,0.65) 0%, rgba(0,0,0,0.35) 55%, rgba(0,0,0,0.6) 100%), ' +
    `url(${heroImage})`
}))
</script>

<template>
  <main class="news-page">
    <section class="hero" :style="heroBackground">
      <div class="hero-inner container">
        <p class="eyebrow">Projects &amp; News</p>
        <h1>项目归档 &amp; 新闻动态</h1>
        <p class="lead">
          记录北宫南苑在浙东文化数字化保护领域的探索足迹，分享最新的学术成果与实地考察纪实。
        </p>
      </div>
    </section>

    <nav class="filter-bar">
      <div class="container filter-inner">
        <div class="filter-label">新闻资讯集</div>
        <div class="filter-buttons" role="tablist" aria-label="news categories">
          <button
            v-for="category in categories"
            :key="category.key"
            type="button"
            class="filter-btn"
            :class="{ active: activeCategory === category.key }"
            @click="setCategory(category.key)"
          >
            {{ category.label }}
          </button>
        </div>
      </div>
    </nav>

    <section class="featured">
      <div class="container">
        <NewsFeatured
          :title="featured.title"
          :description="featured.description"
          :date="featured.date"
          :category="featured.kicker"
          :image-url="featured.image"
          :cta="featured.cta"
        />
      </div>
    </section>

    <section class="stories">
      <div class="container">
        <NewsGrid :news-list="filteredStories" />
        <div class="load-more-row">
          <button class="load-more" type="button">
            加载更多项目
          </button>
        </div>
      </div>
    </section>
  </main>
</template>

<style scoped>
.news-page {
  background: #fff;
  color: var(--stanford-black);
}

.hero {
  position: relative;
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 320px;
  padding: clamp(3rem, 6vw, 5rem) 0;
  color: #fff;
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;
  text-align: center;
}

.hero-inner {
  position: relative;
  z-index: 1;
  max-width: 960px;
}

.eyebrow {
  color: var(--sand);
  font-weight: 800;
  letter-spacing: 0.18em;
  text-transform: uppercase;
  font-size: 0.8rem;
  margin-bottom: 0.75rem;
}

.hero h1 {
  font-family: var(--font-serif);
  font-weight: 800;
  font-size: clamp(32px, 5vw, 54px);
  letter-spacing: -0.01em;
  margin-bottom: 1rem;
  text-shadow: 0 10px 30px rgba(0, 0, 0, 0.35);
}

.lead {
  color: rgba(255, 255, 255, 0.85);
  font-size: 1.05rem;
  line-height: 1.7;
  max-width: 720px;
  margin: 0 auto;
}

.filter-bar {
  position: sticky;
  top: 0;
  z-index: 30;
  background-color: rgba(255, 255, 255, 0.96);
  border-bottom: 1px solid #e5e7eb;
  backdrop-filter: blur(10px);
}

.filter-inner {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 1rem;
  min-height: 64px;
}

.filter-label {
  color: var(--stanford-red);
  font-weight: 800;
  letter-spacing: 0.08em;
  text-transform: uppercase;
  font-size: 0.9rem;
}

.filter-buttons {
  display: flex;
  align-items: center;
  gap: 1.25rem;
  overflow-x: auto;
  padding: 0.75rem 0;
}

.filter-buttons::-webkit-scrollbar {
  display: none;
}

.filter-btn {
  position: relative;
  font-weight: 700;
  font-size: 0.98rem;
  color: var(--stanford-black);
  padding: 0.35rem 0;
  white-space: nowrap;
  transition: color 0.2s ease;
}

.filter-btn::after {
  content: '';
  position: absolute;
  left: 0;
  bottom: -6px;
  width: 100%;
  height: 2px;
  background: var(--stanford-red);
  transform: scaleX(0);
  transform-origin: bottom right;
  transition: transform 0.25s ease;
}

.filter-btn:hover {
  color: var(--stanford-red);
}

.filter-btn:hover::after {
  transform: scaleX(1);
  transform-origin: bottom left;
}

.filter-btn.active {
  color: var(--stanford-red);
}

.filter-btn.active::after {
  transform: scaleX(1);
  transform-origin: bottom left;
}

.featured {
  padding: clamp(2.75rem, 6vw, 4rem) 0 clamp(2.75rem, 6vw, 4.5rem);
  border-bottom: 1px solid #f1f5f9;
}

.stories {
  background: #f8fafc;
  padding: clamp(2.5rem, 5vw, 4rem) 0 clamp(3rem, 6vw, 4.5rem);
}

.load-more-row {
  display: flex;
  justify-content: center;
  margin-top: clamp(2rem, 5vw, 3rem);
}

.load-more {
  border: 1px solid #d1d5db;
  padding: 0.9rem 2.5rem;
  background: #fff;
  color: var(--stanford-black);
  font-weight: 800;
  letter-spacing: 0.08em;
  text-transform: uppercase;
  transition: background-color 0.25s ease, color 0.25s ease, border-color 0.25s ease;
}

.load-more:hover {
  background: var(--stanford-black);
  color: #fff;
  border-color: var(--stanford-black);
}

@media (max-width: 960px) {
  .filter-inner {
    flex-direction: column;
    align-items: flex-start;
  }
}

@media (max-width: 640px) {
  .hero {
    padding: 2.5rem 0;
  }

  .hero h1 {
    font-size: clamp(28px, 8vw, 40px);
  }

  .lead {
    font-size: 1rem;
  }

  .filter-buttons {
    width: 100%;
  }

  .filter-bar {
    top: 0;
  }
}
</style>
