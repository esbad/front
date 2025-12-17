<script setup>
import { computed, ref } from 'vue'
import NewsList from '@/components/news/NewsList.vue'

const categories = [
  { key: 'all', label: '全部内容' },
  { key: 'research', label: '项目研究' },
  { key: 'academic', label: '学术交流' },
  { key: 'service', label: '社会服务' },
  { key: 'competition', label: '竞赛回顾' },
  { key: 'field', label: '实地考察' }
]

const stories = [
  {
    id: 1,
    type: 'field',
    badge: '文化保留',
    status: '进行中',
    title: '石佛寺实地考察与文献整理',
    description:
      '北宫南苑团队深入绍兴石佛寺，对石岩进行影像归档与园林结构数字化，探索人工开采与自然景观的共生关系。',
    date: '2025年10月15日',
    year: '2025',
    image: '/img/主页3.jpg',
    tags: ['Python', 'NLP'],
    cta: '查看详情 →'
  },
  {
    id: 2,
    type: 'service',
    badge: '地方诗文 · 口述历史',
    status: '进行中',
    title: '浙东千年：声音博物馆计划启动',
    description:
      '我们正在建立一个开放的声音数据库，收录流失在民间的珍贵越剧唱段录音及地方方言吟诵的唐诗作品。',
    date: '2025年11月08日',
    year: '2025',
    image:
      'https://images.unsplash.com/photo-1516546453855-7d0904f36aa8?q=80&w=2070&auto=format&fit=crop',
    tags: ['声纹采集', '口述历史'],
    cta: '查看详情 →'
  },
  {
    id: 3,
    type: 'academic',
    badge: '学术会议',
    status: '进行中',
    title: '2025 数字人文与区域文化研讨会',
    description:
      '邀请来自斯坦福大学、浙江大学的学者，共同探讨 AI 技术在古籍修复与文化遗产传播中的应用前景。',
    date: '2025年09月20日',
    year: '2025',
    image:
      'https://images.unsplash.com/photo-1531403009284-440f080d1e12?q=80&w=2070&auto=format&fit=crop',
    tags: ['学术会议', 'AI'],
    cta: '查看详情 →'
  },
  {
    id: 4,
    type: 'research',
    badge: '建筑扫描',
    status: '进行中',
    title: '宁波天一阁藏书楼的三维点云重建',
    description:
      '运用 LiDAR 技术对亚洲最古老的藏书楼进行毫米级精度的三维存档，为古建修缮提供数据支持。',
    date: '2025年08月12日',
    year: '2025',
    image:
      'https://images.unsplash.com/photo-1542129524-77c84462945d?q=80&w=2070&auto=format&fit=crop',
    tags: ['LiDAR', '文化遗产'],
    cta: '查看详情 →'
  },
  {
    id: 5,
    type: 'research',
    badge: '学术发表',
    status: '已结题',
    title: '《浙东唐诗之路文化遗产图录》正式出版',
    description:
      '历时两年的编撰工作圆满完成，本书系统梳理了诗路沿线的 450 处文化遗存，由中华书局出版发行。',
    date: '2025年07月30日',
    year: '2025',
    image:
      'https://images.unsplash.com/photo-1544377193-33dcf4d68fb5?q=80&w=1932&auto=format&fit=crop',
    tags: ['园林史', '出版物'],
    cta: '阅读样章 →'
  },
  {
    id: 6,
    type: 'competition',
    badge: '学生作品',
    status: '筹备中',
    title: '暑期实践：寻找消失的古渡口',
    description:
      '2025 年暑期社会实践团队深入曹娥江流域，寻访了 12 个废弃的古渡口遗址，采集了大量口述史。',
    date: '2025年07月15日',
    year: '2025',
    image:
      'https://images.unsplash.com/photo-1516975080664-ed2fc6a32937?q=80&w=2070&auto=format&fit=crop',
    tags: ['学生实践', '口述史'],
    cta: '查看详情 →'
  }
]

const activeCategory = ref('all')

const filteredStories = computed(() => {
  if (activeCategory.value === 'all') return stories
  return stories.filter((item) => item.type === activeCategory.value)
})

const setCategory = (key) => {
  activeCategory.value = key
}

</script>

<template>
  <main class="news-page">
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

    <section class="stories">
      <div class="container">
        <NewsList :news-list="filteredStories" />
      </div>
    </section>
  </main>
</template>

<style scoped>
.container {
  max-width: 1080px;
  margin: 0 auto;
  padding: 0 0.75rem;
}

.news-page {
  background: #fff;
  color: var(--stanford-black);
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

.stories {
  background: #f8fafc;
  padding: clamp(2.4rem, 5vw, 3.6rem) 0 clamp(2.8rem, 6vw, 4rem);
}

@media (max-width: 960px) {
  .filter-inner {
    flex-direction: column;
    align-items: flex-start;
  }
}

@media (max-width: 640px) {
  .filter-buttons {
    width: 100%;
  }

  .filter-bar {
    top: 0;
  }
}
</style>
