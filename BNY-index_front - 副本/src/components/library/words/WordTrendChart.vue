<script setup>
import { ref, onMounted, onUnmounted, watch, nextTick, computed } from 'vue'
import * as echarts from 'echarts'

const props = defineProps({
  freqData: {
    type: Object,
    required: true,
    default: () => ({})
  }
})

const chartRef = ref(null)
let myChart = null

const eras = ['晋', '南北朝', '隋', '唐', '宋', '元', '明', '清', '民国']

const chartData = computed(() =>
  eras.map((era) => props.freqData[era] || props.freqData[`${era}_freq`] || 0)
)

const handleResize = () => myChart && myChart.resize()

const initChart = () => {
  if (!chartRef.value) return
  if (echarts.getInstanceByDom(chartRef.value)) {
    echarts.dispose(chartRef.value)
  }
  myChart = echarts.init(chartRef.value)
  myChart.setOption({
    grid: { top: '15%', right: '5%', bottom: '10%', left: '10%', containLabel: true },
    tooltip: {
      trigger: 'axis',
      backgroundColor: 'rgba(255, 255, 255, 0.95)',
      borderColor: '#eee',
      textStyle: { color: '#333', fontFamily: 'Noto Serif SC' },
      formatter: '{b}: {c} 次'
    },
    xAxis: {
      type: 'category',
      boundaryGap: false,
      data: eras,
      axisLine: { lineStyle: { color: '#e5e7eb' } },
      axisTick: { show: false },
      axisLabel: { color: '#6b7280', fontFamily: 'Noto Serif SC', interval: 0 }
    },
    yAxis: {
      type: 'value',
      splitLine: { lineStyle: { type: 'dashed', color: '#f3f4f6' } },
      axisLabel: { color: '#9ca3af', fontFamily: 'Source Sans 3' }
    },
    series: [
      {
        name: '热度',
        type: 'line',
        smooth: 0.4,
        showSymbol: true,
        symbol: 'circle',
        symbolSize: 6,
        itemStyle: { color: '#8C1515', borderWidth: 2, borderColor: '#fff' },
        lineStyle: { color: '#8C1515', width: 3, shadowColor: 'rgba(140,21,21,0.2)', shadowBlur: 10 },
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(140, 21, 21, 0.25)' },
            { offset: 1, color: 'rgba(140, 21, 21, 0.02)' }
          ])
        },
        data: chartData.value
      }
    ]
  })
}

onMounted(() => {
  nextTick(() => {
    initChart()
    window.addEventListener('resize', handleResize)
  })
})

onUnmounted(() => {
  if (myChart) myChart.dispose()
  window.removeEventListener('resize', handleResize)
})

watch(
  () => props.freqData,
  () => {
    if (myChart) {
      myChart.setOption({
        series: [{ data: chartData.value }]
      })
    } else {
      initChart()
    }
  },
  { deep: true }
)
</script>

<template>
  <div class="trend-chart-container">
    <div class="chart-header">
      <h3 class="title">历史热度趋势 (Frequency by Era)</h3>
    </div>
    <div ref="chartRef" class="chart-body"></div>
  </div>
</template>

<style scoped>
.trend-chart-container {
  background: white;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  padding: 1.25rem;
  box-shadow: 0 1px 2px 0 rgba(0, 0, 0, 0.05);
}
.chart-header {
  margin-bottom: 0.75rem;
  border-bottom: 1px dashed #f3f4f6;
  padding-bottom: 0.4rem;
}
.title {
  font-family: 'Noto Serif SC', serif;
  font-size: 0.9rem;
  font-weight: 700;
  color: #6b7280;
}
.chart-body {
  width: 100%;
  height: 280px;
}
</style>
