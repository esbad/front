<script setup>
import { ref, onMounted, onUnmounted } from 'vue'

// 1. 轮播图数据 (模拟数据)
// 注意：图片路径使用了 public 下的 /img/ 路径
const slides = ref([
  {
    id: 1,
    image: '/img/主页1.jpg', 
    category: '文化与数字化',
    title: '浙东山水：流动的诗路',
    desc: '探索唐诗之路上的自然纹理与历史回响。'
  },
  {
    id: 2,
    image: '/img/主页2.jpg',
    category: '建筑与人文',
    title: '古建寻踪：石宕下的历史',
    desc: '数字化留存绍兴石宕的精妙结构。'
  },
  {
    id: 3,
    image: '/img/主页3.jpg',
    category: '典籍与传承',
    title: '数字化诗文库',
    desc: '以数字化的视角构建文化典籍与今日风光的桥梁。'
  }
])

// 2. 轮播逻辑
const currentSlide = ref(0)
let slideInterval = null

const nextSlide = () => {
  currentSlide.value = (currentSlide.value + 1) % slides.value.length
}

const prevSlide = () => {
  currentSlide.value = (currentSlide.value - 1 + slides.value.length) % slides.value.length
}

const goToSlide = (index) => {
  currentSlide.value = index
  resetInterval()
}

// 自动播放定时器
const startInterval = () => {
  slideInterval = setInterval(nextSlide, 5000)
}

const resetInterval = () => {
  clearInterval(slideInterval)
  startInterval()
}

// 3. 生命周期：组件挂载时启动，卸载时清除
onMounted(() => {
  startInterval()
})

onUnmounted(() => {
  if (slideInterval) clearInterval(slideInterval)
})
</script>

<template>
  <section class="hero-section group">
    
    <!-- 轮播图容器 -->
    <div class="slider-container bg-stanford-black">
      <div 
        v-for="(slide, index) in slides" 
        :key="slide.id"
        class="slide"
        :class="{ active: currentSlide === index }"
      >
        <img :src="slide.image" :alt="slide.title">
        <div class="overlay-gradient"></div>
        
        <!-- 文字内容 -->
        <div class="slide-content">
          <div class="content-wrapper">
            <p class="slide-category">{{ slide.category }}</p>
            <h1 class="slide-title">{{ slide.title }}</h1>
            <p class="slide-desc">{{ slide.desc }}</p>
          </div>
        </div>
      </div>
    </div>

    <!-- 左右控制按钮 -->
    <button @click="prevSlide" class="slider-btn prev-btn opacity-0 group-hover:opacity-100 transition-opacity">
      <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 19l-7-7 7-7"></path></svg>
    </button>
    <button @click="nextSlide" class="slider-btn next-btn opacity-0 group-hover:opacity-100 transition-opacity">
      <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"></path></svg>
    </button>

    <!-- 底部圆点 -->
    <div class="dots-container">
      <button 
        v-for="(_, index) in slides" 
        :key="index"
        @click="goToSlide(index)"
        class="transition-all duration-300 rounded-full"
        :class="[
          currentSlide === index ? 'w-6 bg-white' : 'w-2 bg-white/50 hover:bg-white/80',
          'h-2'
        ]"
      ></button>
    </div>
  </section>
</template>

<style scoped>
/* scoped 表示这里的样式只影响当前组件 
   这里补全了原来 HTML 里通过 Tailwind 或 style 标签定义的轮播图专属样式
*/

/* 1. 外层容器：定高、相对定位 */
.hero-section {
    position: relative;
    height: 80vh;      /* 占据屏幕 80% 高度 */
    min-height: 550px; /* 最小高度 */
    display: flex;
    align-items: flex-end; /* 内容底部对齐 */
    padding-bottom: 4rem;  /* 底部留白给圆点 */
    overflow: hidden;
}

/* 2. 轮播核心：绝对定位叠在一起 */
.slider-container {
    position: absolute;
    top: 0; left: 0;
    width: 100%; height: 100%;
    background-color: var(--stanford-black);
    z-index: 0;
}

.slide {
    position: absolute;
    inset: 0; /* 铺满 */
    opacity: 0; /* 默认隐藏 */
    transition: opacity 1s ease-in-out; /* 淡入淡出动画 */
    z-index: 0;
}

.slide.active {
    opacity: 1; /* 激活时显示 */
    z-index: 1;
}

.slide img {
    width: 100%;
    height: 100%;
    object-fit: cover; /* 保持比例裁切 */
}

/* 3. 渐变遮罩 */
.overlay-gradient {
    position: absolute;
    inset: 0;
    background: linear-gradient(to top, rgba(0,0,0,0.8), rgba(0,0,0,0.3), transparent);
}

/* 4. 文字内容布局 */
.slide-content {
    position: absolute;
    bottom: 0;
    left: 0;
    width: 100%;
    z-index: 10;
    padding-left: clamp(1.5rem, 4vw, 3rem);
    padding-right: clamp(1.5rem, 4vw, 3rem);
    padding-bottom: 6rem; /* ?? .hero-section ? padding-bottom */
}



/* 手机端 padding */
@media (min-width: 768px) {
    .hero-section { padding-bottom: 6rem; }
    .slide-content {
        padding-bottom: 6rem;
        padding-left: clamp(1.5rem, 4vw, 3rem);
        padding-right: clamp(1.5rem, 4vw, 3rem);
    }
}

.content-wrapper {
    max-width: var(--container-width);
    margin: 0 auto;
}

.text-wrapper {
    max-width: 50rem; /* 限制文字宽度，不让它太长 */
}

/* 5. 字体样式 */
.slide-category {
    color: var(--sand);
    font-size: 1.15rem;
    font-weight: 700;
    text-transform: uppercase;
    letter-spacing: 0.1em;
    margin-bottom: 0.75rem;
}

.slide-title {
    font-family: var(--font-serif);
    font-size: 2.25rem; /* 手机端字体 */
    font-weight: 700;
    color: white;
    line-height: 1.2;
    margin-bottom: 1rem;
    text-shadow: 0 2px 4px rgba(0,0,0,0.6);
    transition: transform 0.3s ease, color 0.3s ease;
}

.slide-desc {
    font-size: 1rem;
    color: #f3f4f6;
    font-weight: 300;
    text-shadow: 0 1px 2px rgba(0,0,0,0.5);
    transition: transform 0.2s ease, color 0.3s ease;
}

.slide-content {
    cursor: pointer; /* ??????? */
}

.slide-content:hover .slide-title {
    color: var(wihite);
    transform: scale(1.01); /* 中心向外轻微放大 */
}

.slide-content:hover .slide-desc {
    transform: scale(1.005); /* ???? */
}

@media (min-width: 768px) {
    .slide-title { font-size: 3.75rem; } /* 电脑端字体变大 */
    .slide-desc { font-size: 1.25rem; }
    .slide-category { font-size: 1.3rem; }
}

/* 6. 按钮样式 */
.slider-btn {
    position: absolute;
    top: 50%;
    transform: translateY(-50%);
    background: rgba(0,0,0,0.2);
    color: white;
    border-radius: 50%;
    width: 2.5rem; height: 2.5rem;
    z-index: 20;
    display: flex; align-items: center; justify-content: center;
    transition: background 0.1s, opacity 0.3s;
}
.slider-btn:hover { background: var(--stanford-red); }
.prev-btn { left: 1rem; }
.next-btn { right: 1rem; }

/* 7. 圆点样式 */
.dots-container {
    position: absolute;
    bottom: 1.5rem;
    left: 50%;
    transform: translateX(-50%);
    display: flex;
    gap: 0.5rem;
    z-index: 20;
}

.dot {
    height: 0.5rem;
    border-radius: 9999px;
    background-color: rgba(255, 255, 255, 0.5);
    width: 0.5rem;
    transition: all 0.3s;
}

.dot:hover { background-color: rgba(255, 255, 255, 0.8); }

.dot.active {
    background-color: white;
    width: 1.5rem; /* 激活时变宽 */
}
</style>
