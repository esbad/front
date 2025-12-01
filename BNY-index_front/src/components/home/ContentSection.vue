<script setup>
import { ref } from 'vue'

// 1. 文章列表数据
const articles = ref([
  {
    id: 1,
    image: '/img/研究1.jpg',
    category: '唐诗之路',
    title: '重走浙东唐诗之路：数字化地图发布',
    desc: '工作室通过GeoAi技术复原了400余位唐代诗人游历浙东的路线图，再现千年前的山水诗情。',
    date: '2025年 11月 20日',
    isFeatured: true // 标记为"Featured"
  },
  {
    id: 2,
    image: '/img/主页2.jpg',
    category: '文化保留',
    title: '石佛寺实地考察与文献整理',
    desc: '北宫南苑团队深入绍兴石佛寺，对石宕进行影像归档与园林结构数字化。',
    date: '2025年 10月 15日',
    isFeatured: false
  },
  {
    id: 3,
    image: '/img/研究3.avif',
    category: '地方诗文',
    title: '浙东千年：诗文的博物馆',
    desc: '我们正在建立一个开放的声音数据库，收录流失在民间的珍贵越剧唱段录音。',
    date: '2025年 11月 08日',
    isFeatured: false
  }
])

// 2. 统计数据
const stats = ref([
  { id: 1, number: '4K+', label: '诗文数字化', colorClass: 'border-stanford-red' }, // 红
  { id: 2, number: '12', label: '在研项目', colorClass: 'border-palo-alto' },    // 绿
  { id: 3, number: '20+', label: '历届学者', colorClass: 'border-palo-verde' },   // 浅绿
  { id: 4, number: '2016', label: '工作室成立', colorClass: 'border-stanford-red' } // 红
])
</script>

<template>
  <div>
    <!-- 第一部分：最新研究 (Top Stories) -->
    <section class="section-wrapper">
      <div class="container"> <!-- 使用全局 container -->
        
        <!-- 标题栏 -->
        <div class="section-header">
          <h2 class="section-title">最新研究 & 动态</h2>
          <a href="#" class="view-more">查看更多项目 &rarr;</a>
        </div>

        <!-- 卡片网格 -->
        <div class="cards-grid">
          <article 
            v-for="item in articles" 
            :key="item.id" 
            class="card group"
          >
            <!-- 图片区域 -->
            <div class="card-image-box">
              <img :src="item.image" :alt="item.title" class="card-img">
              <!-- 条件渲染：只有 isFeatured 为 true 才显示标签 -->
              <div v-if="item.isFeatured" class="featured-tag">Featured</div>
            </div>
            
            <!-- 文字区域 -->
            <div class="card-content">
              <div class="card-category">{{ item.category }}</div>
              <h3 class="card-title">{{ item.title }}</h3>
              <p class="card-excerpt">{{ item.desc }}</p>
              <span class="card-date">{{ item.date }}</span>
            </div>
          </article>
        </div>

      </div>
    </section>

    <!-- 第二部分：数据统计 (Stats) -->
    <section class="stats-section">
      <div class="container">
        <div class="stats-grid">
          
          <!-- 左侧文字 -->
          <div class="stats-text">
            <h2 class="section-title">为传统文化注入数字生命</h2>
            <p class="stats-desc">
              北宫南苑致力于通过现代技术手段，保护、整理并传播浙东地区丰富的文化遗产。从诗词到戏曲，从山水到建筑，我们用数字语言讲述东方故事。
            </p>
            <a href="#" class="stats-link">
              探索我们的愿景 &rarr;
            </a>
          </div>

          <!-- 右侧数字方块 -->
          <div class="stats-boxes">
            <div 
              v-for="stat in stats" 
              :key="stat.id" 
              class="stat-box"
              :class="stat.colorClass" 
            >
              <!-- 注意：:class 绑定了动态的边框颜色 -->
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
/* --- 1. 通用布局 --- */
.section-wrapper {
    padding: 4rem 0; /* 上下留白 */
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

/* --- 2. 卡片网格系统 --- */
.cards-grid {
    display: grid;
    grid-template-columns: 1fr;
    gap: 2rem; /* 垂直间距 */
}

@media (min-width: 768px) {
    .cards-grid { 
        grid-template-columns: repeat(2, 1fr); /* 平板双列 */
        column-gap: 2rem;
        row-gap: 3rem;
    }
}

@media (min-width: 1024px) {
    .cards-grid { 
        grid-template-columns: repeat(3, 1fr); /* 电脑三列 */
    }
}

/* --- 3. 卡片样式 --- */
.card {
    display: flex;
    flex-direction: column;
    height: 100%;
    cursor: pointer;
}

.card-image-box {
    position: relative;
    overflow: hidden;
    margin-bottom: 1.25rem;
    border-radius: 0.125rem;
    box-shadow: 0 1px 2px rgba(0,0,0,0.05);
}

.card-img {
    width: 100%;
    height: 14rem;
    object-fit: cover;
    transition: transform 0.5s ease-out;
}

.card:hover .card-img {
    transform: scale(1.05); /* 悬停放大图片 */
}

.featured-tag {
    position: absolute;
    top: 0; right: 0;
    background-color: var(--stanford-red);
    color: white;
    font-size: 0.625rem;
    font-weight: 700;
    padding: 0.25rem 0.5rem;
    text-transform: uppercase;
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
    transition: color 0.2s, transform 0.2s;
}

.card:hover .card-title {
    color: var(--stanford-red);
    font-weight: 800;
    transform: scale(1.02);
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

/* --- 4. 统计区域样式 --- */
.stats-section {
    background-color: var(--light-grey);
    border-top: 1px solid #e5e7eb;
    padding: 5rem 0;
}

.stats-grid {
    display: grid;
    grid-template-columns: 1fr;
    gap: 3rem;
    align-items: center;
}

@media (min-width: 768px) {
    .stats-grid { 
        grid-template-columns: repeat(2, 1fr); /* 左右布局 */
        gap: 4rem;
    }
}

.stats-desc {
    margin: 1.5rem 0;
    color: var(--stanford-grey);
    line-height: 1.6;
}

.stats-link {
    color: var(--stanford-red);
    font-weight: 700;
    display: inline-flex;
    align-items: center;
    gap: 0.5rem;
}

.stats-boxes {
    display: grid;
    grid-template-columns: repeat(2, 1fr);
    gap: 1.25rem;
}

.stat-box {
    background: white;
    padding: 1.5rem;
    box-shadow: 0 1px 2px rgba(0,0,0,0.05);
    border-left-width: 4px; /* 左边框宽度 */
    border-left-style: solid;
    transition: transform 0.3s;
}

.stat-box:hover {
    transform: translateY(-0.25rem); /* 上浮动画 */
}

/* 动态边框颜色类 */
.border-stanford-red { border-left-color: var(--stanford-red); }
.border-palo-alto { border-left-color: var(--palo-alto); }
.border-palo-verde { border-left-color: var(--palo-verde); }

.stat-number {
    font-size: 1.875rem;
    font-weight: 700;
    margin-bottom: 0.25rem;
    color: var(--stanford-black);
}

.stat-label {
    font-size: 0.75rem;
    text-transform: uppercase;
    color: #6b7280;
    letter-spacing: 0.05em;
}
</style>
