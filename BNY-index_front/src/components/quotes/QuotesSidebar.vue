<script setup>
import { ref } from 'vue'

const emit = defineEmits(['change'])

const imageries = ref(['明月', '流水', '孤舟', '白云', '落花', '松柏', '烟雨'])
const sentiments = ref(['山水闲适',"归隐田园","凄清孤寂","怀古伤今",'离别赠友', '羁旅思乡', '豁达乐观', '忧国忧民','坚贞不屈','壮志未酬', '孤高自许', '抑郁牢骚'])
const seasons = ref([
  { label: '春 Spring', value: 'spring' },
  { label: '夏 Summer', value: 'summer' },
  { label: '秋 Autumn', value: 'autumn' },
  { label: '冬 Winter', value: 'winter' }
])

const selectedImagery = ref('')
const selectedSentiment = ref('')
const selectedSeason = ref('')
const keyword = ref('')

const selectImagery = (v) => {
  selectedImagery.value = v === selectedImagery.value ? '' : v
  notify()
}

const selectSentiment = (v) => {
  selectedSentiment.value = v === selectedSentiment.value ? '' : v
  notify()
}

const selectSeason = (v) => {
  selectedSeason.value = v === selectedSeason.value ? '' : v
  notify()
}

const handleKeyword = (e) => {
  keyword.value = e.target.value
  notify()
}

const notify = () => {
  emit('change', {
    imagery: selectedImagery.value,
    sentiment: selectedSentiment.value,
    season: selectedSeason.value,
    keyword: keyword.value
  })
}
</script>

<template>
  <div class="quotes-sidebar">
    <div class="search-box">
      <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
      </svg>
      <input
        :value="keyword"
        @input="handleKeyword"
        type="text"
        placeholder="搜索名句..."
      />
    </div>

    <div class="section">
      <h4 class="section-title">
        <span class="dot"></span> 常见意象
      </h4>
      <div class="pill-wrap">
        <button
          v-for="t in imageries"
          :key="t"
          class="pill"
          :class="{ active: selectedImagery === t }"
          @click="selectImagery(t)"
          type="button"
        >
          {{ t }}
        </button>
      </div>
    </div>

    <div class="section">
      <h4 class="section-title">
        <span class="dot"></span> 情感基调
      </h4>
      <div class="pill-column">
        <button
          v-for="m in sentiments"
          :key="m"
          class="row"
          :class="{ active: selectedSentiment === m }"
          @click="selectSentiment(m)"
          type="button"
        >
          <span>{{ m }}</span>
        </button>
      </div>
    </div>

    <div class="section">
      <h4 class="section-title">
        <span class="dot"></span> 四季时令
      </h4>
      <div class="season-grid">
        <button
          v-for="s in seasons"
          :key="s.value"
          class="season"
          :class="{ active: selectedSeason === s.value }"
          @click="selectSeason(s.value)"
          type="button"
        >
          {{ s.label }}
        </button>
      </div>
    </div>
  </div>
</template>

<style scoped>
.quotes-sidebar {
  background: white;
  border: 1px solid #e5e7eb;
  padding: 1.5rem;
  box-shadow: 0 12px 24px -14px rgba(0, 0, 0, 0.14);
  border-radius: 8px;
}

.search-box {
  position: relative;
  margin-bottom: 1.4rem;
}

.search-box input {
  width: 100%;
  padding: 0.75rem 0.9rem 0.75rem 2.6rem;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  background: #f8fafc;
  transition: border-color 0.2s ease, box-shadow 0.2s ease;
}

.search-box input:focus {
  border-color: var(--stanford-red);
  box-shadow: 0 0 0 3px rgba(140, 21, 21, 0.12);
  outline: none;
}

.search-box .icon {
  position: absolute;
  width: 16px;
  height: 16px;
  left: 0.9rem;
  top: 50%;
  transform: translateY(-50%);
  color: #9ca3af;
}

.section { margin-bottom: 1.4rem; }
.section-title {
  font-family: "Noto Serif SC", serif;
  font-weight: 700;
  font-size: 0.85rem;
  letter-spacing: 0.05em;
  color: #9ca3af;
  margin-bottom: 0.9rem;
  display: flex;
  align-items: center;
  gap: 0.5rem;
}
.dot {
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: var(--stanford-red);
}

.pill-wrap {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
}
.pill {
  padding: 0.45rem 0.85rem;
  border-radius: 999px;
  border: 1px solid #e5e7eb;
  background: #f9fafb;
  color: #4b5563;
  font-size: 0.85rem;
  transition: all 0.2s ease;
  cursor: pointer;
}
.pill:hover {
  border-color: var(--stanford-red);
  color: var(--stanford-red);
  background: #fef2f2;
}
.pill.active {
  border-color: var(--stanford-red);
  color: white;
  background: var(--stanford-red);
}

.pill-column {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 0.4rem 0.5rem;
}
.row {
  text-align: left;
  padding: 0.5rem 0.65rem;
  border-radius: 10px;
  border: 1px solid #e5e7eb;
  background: #f9fafb;
  color: #4b5563;
  font-size: 0.9rem;
  transition: all 0.2s ease;
  cursor: pointer;
}
.row:hover {
  background: #f3f4f6;
}
.row.active {
  border-color: var(--stanford-red);
  background: #fef2f2;
  color: var(--stanford-red);
  font-weight: 700;
}

.season-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 0.5rem;
}
.season {
  padding: 0.6rem 0.75rem;
  border-radius: 6px;
  border: 1px solid transparent;
  font-size: 0.85rem;
  font-weight: 700;
  text-align: left;
  background: #f8fafc;
  color: #4b5563;
  transition: all 0.2s ease;
  cursor: pointer;
}
.season:hover {
  background: #f3f4f6;
}
.season.active {
  border-color: var(--stanford-red);
  color: var(--stanford-red);
  background: #fef2f2;
}
</style>
