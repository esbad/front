<script setup>
import { ref, onMounted, onUnmounted, nextTick, computed, watch } from 'vue'
import * as echarts from 'echarts/core'
import { TooltipComponent } from 'echarts/components'
import { CanvasRenderer } from 'echarts/renderers'
import 'echarts-wordcloud'
import cloudData from '@/assets/words/city_wordclouds.json'
import { getWordMap } from '@/api/library/words'
import { useRouter } from 'vue-router'

echarts.use([TooltipComponent, CanvasRenderer])

const CHART_COLORS = [
  '#8C1515',
  '#8C1515',
  '#8C1515',
  '#820000',
  '#B23A48',
  '#A62639',
  '#2E2D29',
  '#4D4F53',
  '#A8A29E',
  '#1F4C8F',
  '#2C5FA8'
]

const chartRef = ref(null)
const cities = Object.keys(cloudData)
const defaultCity = cities.find(city => city === '全部') || cities[0] || ''
const currentCity = ref(defaultCity)
let myChart = null
let resizeHandler = null
const wordMap = ref({})
const router = useRouter()

const currentWords = computed(() => cloudData[currentCity.value] || [])

const createTopGetter = ({ length, limit, boost = 1 }) =>
  computed(() => {
    return currentWords.value
      .filter(item => (item.name || '').length === length)
      .map(item => ({
        ...item,
        value: Math.round((item.value || 0) * boost)
      }))
      .sort((a, b) => (b.value || 0) - (a.value || 0))
      .slice(0, limit)
  })

const singleTopFive = createTopGetter({ length: 1, limit: 5 })
const bigramTopFive = createTopGetter({ length: 2, limit: 5, boost: 1.2 })

const rankSections = computed(() => [
  { key: 'single', title: '单字意象 TOP 5', items: singleTopFive.value },
  { key: 'bigram', title: '双字意象 TOP 5', items: bigramTopFive.value }
])

const pickColor = () => CHART_COLORS[Math.floor(Math.random() * CHART_COLORS.length)]

const barWidth = (value, maxValue) => {
  const base = Math.max(1, maxValue || 1)
  return `${Math.max(20, (value / base) * 100)}%`
}

const buildScaledData = (words) => {
  if (!words.length) return []

  const boosted = words.map(item => {
    const len = (item.name || '').length
    const boost = len >= 2 ? 1.3 : 1
    return { ...item, value: Math.max(1, Math.round((item.value || 0) * boost)) }
  })

  const values = boosted.map(i => i.value || 0)
  const minVal = Math.min(...values)
  const maxVal = Math.max(...values)
  const spread = Math.max(1, maxVal - minVal)

  return boosted
    .map(item => {
      const norm = (item.value - minVal) / spread
      const eased = Math.pow(norm, 0.6) // 收窄差距，增强随机分布
      const scaledVal = 25 + eased * 55
      return { ...item, value: Math.round(scaledVal) }
    })
    .sort(() => Math.random() - 0.5)
}

const buildCloudOption = (words) => ({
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
      drawOutOfBound: false,
      textStyle: {
        fontFamily: 'Noto Serif SC',
        fontWeight: 'bold',
        color: pickColor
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
      data: buildScaledData(words)
    }
  ]
})

const ensureChartContainerReady = () => {
  const dom = myChart?.getDom ? myChart.getDom() : chartRef.value
  if (!dom) return false
  const { clientWidth, clientHeight } = dom
  return !!(clientWidth && clientHeight)
}

const renderCloud = () => {
  if (!myChart) return
  if (!ensureChartContainerReady()) {
    // 等待容器获得尺寸再渲染
    requestAnimationFrame(renderCloud)
    return
  }
  myChart.setOption(buildCloudOption(currentWords.value))
}

const initChart = () => {
  if (!chartRef.value) return
  myChart = echarts.init(chartRef.value)
  myChart.on('click', handleCloudClick)
  renderCloud()

  resizeHandler = () => myChart && myChart.resize()
  window.addEventListener('resize', resizeHandler)
}

const handleTabClick = (city) => {
  if (city === currentCity.value) return
  currentCity.value = city
}

watch(currentCity, () => renderCloud())

onMounted(() => {
  nextTick(() => {
    initChart()
  })
  fetchWordMap()
})

onUnmounted(() => {
  if (myChart) {
    myChart.off('click', handleCloudClick)
    myChart.dispose()
    myChart = null
  }
  if (resizeHandler) {
    window.removeEventListener('resize', resizeHandler)
  }
})

const fetchWordMap = async () => {
  try {
    const res = await getWordMap()
    wordMap.value = res?.data?.data || {}
  } catch (e) {
    console.error('加载词映射失败', e)
  }
}

const goWordDetail = (word) => {
  const id = wordMap.value?.[word] || word
  if (!id) return
  router.push(`/words/${encodeURIComponent(id)}`)
}

const handleCloudClick = (params) => {
  if (!params?.name) return
  goWordDetail(params.name)
}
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
          <div v-for="section in rankSections" :key="section.key" class="word-top5">
            <h3>{{ section.title }}</h3>
            <ul>
              <li v-for="(item, index) in section.items" :key="item.name + index">
                <div class="top5-row">
                  <span class="label">{{ index + 1 }}. {{ item.name }}</span>
                  <span class="value">{{ item.value }} 次</span>
                </div>
                <div class="bar">
                  <div class="bar-fill" :style="{ width: barWidth(item.value, section.items[0]?.value) }" />
                </div>
              </li>
            </ul>
          </div>
        </div>

        <p class="insight">
          提示：全库前百高频词已纳入 “{{ cities[0] || '全部' }}” 数据集，默认展示。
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
