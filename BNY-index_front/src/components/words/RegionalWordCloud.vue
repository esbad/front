<script setup>
import { ref, onMounted, onUnmounted, nextTick, computed } from 'vue'
import * as echarts from 'echarts/core'
import { TooltipComponent } from 'echarts/components'
import { CanvasRenderer } from 'echarts/renderers'
import 'echarts-wordcloud'
import cloudData from '@/assets/words/city_wordclouds.json'

echarts.use([TooltipComponent, CanvasRenderer])

const chartRef = ref(null)
const cities = Object.keys(cloudData)
const defaultCity = cities.find(city => city === '全部') || cities[0] || ''
const currentCity = ref(defaultCity)
let myChart = null
let resizeHandler = null
const maskCache = {}

const buildMaskSvg = (type) => {
  const ellipse = `<ellipse cx="450" cy="310" rx="430" ry="260" fill="black"/>`
  const mountain = `
    ${ellipse}
    <path d="M140 380 L340 170 L520 380 Z" fill="black" opacity="0.92"/>
    <path d="M320 320 L470 180 L640 360 Z" fill="black" opacity="0.9"/>
  `
  const river = `
    ${ellipse}
    <path d="M80 140 C200 240 260 260 360 310 C470 360 560 410 720 510" stroke="black" stroke-width="110" fill="none" stroke-linecap="round" stroke-linejoin="round" opacity="0.9"/>
  `
  const body =
    type === 'mountain' ? mountain : type === 'river' ? river : ellipse
  return `
    <svg xmlns="http://www.w3.org/2000/svg" width="900" height="620" viewBox="0 0 900 620">
      <rect width="900" height="620" fill="white"/>
      ${body}
    </svg>
  `
}

const getMaskImage = (type) => {
  if (maskCache[type]) return Promise.resolve(maskCache[type])
  return new Promise((resolve) => {
    const svg = buildMaskSvg(type)
    const img = new Image()
    img.src = 'data:image/svg+xml;utf8,' + encodeURIComponent(svg)
    img.onload = () => {
      maskCache[type] = img
      resolve(img)
    }
    img.onerror = () => resolve(null)
  })
}

const topWords = computed(() => {
  const list = cloudData[currentCity.value] || []
  return [...list].sort((a, b) => (b.value || 0) - (a.value || 0)).slice(0, 5)
})

const singleTop = computed(() => {
  const list = cloudData[currentCity.value] || []
  return [...list]
    .filter(item => (item.name || '').length === 1)
    .sort((a, b) => (b.value || 0) - (a.value || 0))
    .slice(0, 8)
})

const bigramTop = computed(() => {
  const list = cloudData[currentCity.value] || []
  return [...list]
    .filter(item => (item.name || '').length === 2)
    .map(item => ({ ...item, value: Math.round((item.value || 0) * 1.2) })) // 适度提升双字词权重
    .sort((a, b) => (b.value || 0) - (a.value || 0))
    .slice(0, 8)
})

const renderCloud = async (city) => {
  if (!myChart) return
  const dom = myChart.getDom ? myChart.getDom() : chartRef.value
  if (dom) {
    const { clientWidth, clientHeight } = dom
    if (!clientWidth || !clientHeight) {
      // 等待容器获得尺寸再渲染
      requestAnimationFrame(() => renderCloud(city))
      return
    }
  }
  const data = cloudData[city] || []
  const sorted = [...data].sort((a, b) => (b.value || 0) - (a.value || 0))
  const maskImage = null

  myChart.setOption({
    tooltip: {
      show: true,
      formatter: '{b}: {c} 次'
    },
    series: [
      {
        type: 'wordCloud',
        shape: 'ellipse',
        gridSize: 4,
        sizeRange: [10, 70],
        rotationRange: [0, 0], // 文字保持正向
        rotationStep: 45,
        width: '100%',
        height: '100%',
        left: 0,
        right: 0,
        top: 0,
        bottom: 0,
        maskImage: maskImage || null,
        drawOutOfBound: false,
        textStyle: {
          fontFamily: 'Noto Serif SC',
          fontWeight: 'bold',
          color() {
            const colors = [
              '#8C1515', // 主红（重复提高占比）
              '#8C1515',
              '#8C1515',
              '#820000', // 深红
              '#B23A48', // 次红
              '#A62639', // 红加强
              '#2E2D29', // 深黑
              '#4D4F53', // 深灰
              '#A8A29E', // 浅灰
              '#1F4C8F', // 深蓝
              '#2C5FA8'  // 稍亮蓝
            ]
            return colors[Math.floor(Math.random() * colors.length)]
          }
        },
        emphasis: {
          textStyle: {
            fontWeight: '900',
            textShadowBlur: 20,
            textShadowColor: 'rgba(255,255,255,0.9)',
            textShadowOffsetX: 0,
            textShadowOffsetY: 0
          }
        },
        data: (() => {
          const boosted = sorted.map(item => {
            const len = (item.name || '').length
            const boost = len >= 2 ? 1.3 : 1
            return { ...item, value: Math.max(1, Math.round((item.value || 0) * boost)) }
          })
          const vals = boosted.map(i => i.value || 0)
          const minVal = Math.min(...vals)
          const maxVal = Math.max(...vals)
          const spread = Math.max(1, maxVal - minVal)
          const scaled = boosted.map(item => {
            const norm = (item.value - minVal) / spread
            const eased = Math.pow(norm, 0.6) // 收窄差距，增强随机分布
            const scaledVal = 25 + eased * 55
            return { ...item, value: Math.round(scaledVal) }
          })
          return scaled.sort(() => Math.random() - 0.5)
        })()
      }
    ]
  })
}

const initChart = () => {
  if (!chartRef.value) return
  myChart = echarts.init(chartRef.value)
  if (currentCity.value) renderCloud(currentCity.value)

  resizeHandler = () => myChart && myChart.resize()
  window.addEventListener('resize', resizeHandler)
}

const handleTabClick = (city) => {
  currentCity.value = city
  renderCloud(city)
}

onMounted(() => {
  nextTick(() => {
    initChart()
  })
})

onUnmounted(() => {
  if (myChart) {
    myChart.dispose()
    myChart = null
  }
  if (resizeHandler) {
    window.removeEventListener('resize', resizeHandler)
  }
})
</script>

<template>
  <div class="word-cloud-card">
    <div class="flex flex-col gap-2 mb-4">
      <h2 class="font-serif text-2xl font-bold text-stanford-black flex items-center gap-2">
        区域词云分析
      </h2>
      <p class="text-xs text-gray-500">
        基于 {{ currentCity }} 地区相关诗文统计的高频意象分布
      </p>
      <div class="hero-tabs hero-tabs--inline">
        <button
          v-for="city in cities"
          :key="city"
          :class="['hero-tab', { active: currentCity === city }]"
          @click="handleTabClick(city)"
        >
          {{ city }}
        </button>
      </div>
    </div>

    <div class="cloud-top-grid">
      <div class="chart-box">
        <div ref="chartRef" class="chart-canvas"></div>
      </div>

      <div class="rank-column">
        <div class="rank-stack">
          <div class="word-top5">
            <h3>单字意象 TOP 5</h3>
            <ul>
              <li v-for="(item, index) in singleTop.slice(0, 5)" :key="item.name + index">
                <div class="top5-row">
                  <span class="label">{{ index + 1 }}. {{ item.name }}</span>
                  <span class="value">{{ item.value }} 次</span>
                </div>
                <div class="bar">
                  <div class="bar-fill" :style="{ width: `${Math.max(20, (item.value / (singleTop[0]?.value || 1)) * 100)}%` }" />
                </div>
              </li>
            </ul>
          </div>

          <div class="word-top5">
            <h3>双字意象 TOP 5</h3>
            <ul>
              <li v-for="(item, index) in bigramTop.slice(0, 5)" :key="item.name + index">
                <div class="top5-row">
                  <span class="label">{{ index + 1 }}. {{ item.name }}</span>
                  <span class="value">{{ item.value }} 次</span>
                </div>
                <div class="bar">
                  <div class="bar-fill" :style="{ width: `${Math.max(20, (item.value / (bigramTop[0]?.value || 1)) * 100)}%` }" />
                </div>
              </li>
            </ul>
          </div>
        </div>

        <p class="insight">
          💡 全库前百高频词已纳入 “{{ cities[0] || '全部' }}” 数据集，默认展示。
        </p>
      </div>
    </div>
  </div>
</template>

<style scoped>
.cloud-top-grid {
  display: grid;
  grid-template-columns: 1fr;
  gap: 1rem;
}

.hero-tabs {
  display: flex;
  gap: 0.6rem;
  flex-wrap: wrap;
}

.hero-tab {
  padding: 0.5rem 0.9rem;
  border-radius: 999px;
  border: 1px solid #e5e7eb;
  background: #f8fafc;
  color: #374151;
  font-weight: 700;
  font-size: 0.9rem;
  transition: all 0.16s ease;
}

.hero-tab:hover {
  border-color: #8c1515;
  color: #8c1515;
}

.hero-tab.active {
  background: #8c1515;
  color: #fff;
  border-color: #8c1515;
  box-shadow: 0 6px 18px -12px rgba(140, 21, 21, 0.6);
}

.chart-box {
  position: relative;
  width: 100%;
  height: 460px;
  background: #f7f7f7;
  border-radius: 8px;
  overflow: hidden;
}

@media (min-width: 768px) {
  .chart-box {
    height: 520px;
  }
}

.chart-canvas {
  width: 100%;
  height: 100%;
}

.word-top5 {
  background: #fff;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  padding: 0.75rem;
  box-shadow: 0 8px 20px -12px rgba(0, 0, 0, 0.12);
}

.word-top5 h3 {
  font-weight: 800;
  color: var(--stanford-black);
  margin-bottom: 0.5rem;
}

.word-top5 ul {
  display: flex;
  flex-direction: column;
  gap: 0.3rem;
}

.top5-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 700;
  color: #374151;
  margin-bottom: 0.12rem;
  font-size: 0.95rem;
}

.bar {
  background: #f3f4f6;
  height: 7px;
  border-radius: 999px;
  overflow: hidden;
}

.bar-fill {
  background: #8c1515;
  height: 100%;
  border-radius: 999px;
  opacity: 0.85;
}

.rank-stack {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.rank-column {
  display: flex;
  flex-direction: column;
  gap: 0.4rem;
}

@media (min-width: 1024px) {
  .cloud-top-grid {
    grid-template-columns: 2fr 1fr;
    align-items: start;
  }
}

.insight {
  margin-top: 0.5rem;
  background: #fef2f2;
  border: 1px solid #fee2e2;
  padding: 0.75rem;
  border-radius: 6px;
  color: #7f1d1d;
  font-size: 0.9rem;
}

.rank-columns {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
  gap: 0.8rem;
  margin-top: 0.8rem;
}

.rank-box {
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  padding: 0.8rem;
  background: #fff;
}

.rank-box h4 {
  font-weight: 800;
  color: #111827;
  margin-bottom: 0.5rem;
}

.rank-box ul {
  display: flex;
  flex-direction: column;
  gap: 0.35rem;
}

.rank-box li {
  display: flex;
  justify-content: space-between;
  font-weight: 600;
  color: #374151;
}

.no-scrollbar::-webkit-scrollbar {
  display: none;
}
.no-scrollbar {
  -ms-overflow-style: none;
  scrollbar-width: none;
}

</style>
