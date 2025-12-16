<script setup>
import { ref, onMounted } from 'vue'
import { getPoetDynasties } from '@/api/library/poet'

const emit = defineEmits(['change'])

const defaultDynasties = [
  { label: '全部诗人', value: '' },
  { label: '晋', value: '晋' },
  { label: '隋', value: '隋' },
  { label: '唐', value: '唐' },
  { label: '宋', value: '宋' },
  { label: '元', value: '元' },
  { label: '明', value: '明' },
  { label: '清', value: '清' },
  { label: '民国', value: '民国' }
]

const dynasties = ref([...defaultDynasties])
const loadingDynasty = ref(false)

const letters = ref([
  'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
  'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'
])

const selectedDynasty = ref('')
const selectedLetter = ref('')

const notify = () => {
  emit('change', {
    dynasty: selectedDynasty.value,
    letter: selectedLetter.value
  })
}

const loadDynasties = async () => {
  loadingDynasty.value = true
  try {
    const res = await getPoetDynasties()
    const payload = res?.data?.data || res?.data
    if (Array.isArray(payload) && payload.length) {
      dynasties.value = [
        { label: '全部诗人', value: '' },
        ...payload.map((item) => ({
          label: item.label || item,
          value: item.value || item
        }))
      ]
    } else {
      dynasties.value = [...defaultDynasties]
    }
  } catch (error) {
    console.error('加载朝代筛选失败', error)
    dynasties.value = [...defaultDynasties]
  } finally {
    loadingDynasty.value = false
    notify()
  }
}

onMounted(() => {
  loadDynasties()
})

const selectDynasty = (value) => {
  selectedDynasty.value = value
  selectedLetter.value = ''
  notify()
}

const selectLetter = (value) => {
  selectedLetter.value = value === selectedLetter.value ? '' : value
  notify()
}
</script>

<template>
  <div class="poet-sidebar">
    <h3 class="sidebar-title">诗人索引</h3>

    <div class="sidebar-block">
      <h4>按时期</h4>
      <nav class="sidebar-list" :class="{ 'two-col': dynasties.length > 6 }">
        <button
          v-for="item in dynasties"
          :key="item.value || 'all'"
          class="sidebar-item"
          :class="{ active: selectedDynasty === item.value }"
          @click="selectDynasty(item.value)"
          type="button"
        >
          {{ item.label }}
        </button>
        <div v-if="loadingDynasty" class="sidebar-hint">加载中...</div>
      </nav>
    </div>

    <div class="sidebar-block">
      <h4>A-Z 索引</h4>
      <div class="letter-grid">
        <button
          v-for="letter in letters"
          :key="letter"
          class="letter"
          :class="{ active: selectedLetter === letter }"
          @click="selectLetter(letter)"
          type="button"
        >
          {{ letter }}
        </button>
      </div>
    </div>
  </div>
</template>

<style scoped>
.poet-sidebar {
  background: white;
  border: 1px solid #e5e7eb;
  padding: 1.75rem;
  box-shadow: 0 12px 24px -14px rgba(0, 0, 0, 0.14);
  border-radius: 8px;
}

.sidebar-title {
  font-family: var(--font-serif);
  font-size: 1.2rem;
  font-weight: 700;
  color: var(--stanford-black);
  padding-bottom: 0.9rem;
  border-bottom: 1px solid #f0f2f5;
  margin-bottom: 1.25rem;
}

.sidebar-block + .sidebar-block {
  margin-top: 1.4rem;
  padding-top: 1.1rem;
  border-top: 1px solid #f0f2f5;
}

.sidebar-block h4 {
  font-size: 0.8rem;
  letter-spacing: 0.08em;
  text-transform: uppercase;
  color: #9ca3af;
  margin-bottom: 0.65rem;
}

.sidebar-list {
  display: grid;
  grid-template-columns: 1fr;
  gap: 0.5rem;
}
.sidebar-list.two-col {
  grid-template-columns: repeat(2, minmax(0, 1fr));
}

.sidebar-item {
  text-align: left;
  padding: 0.7rem 0.9rem;
  border-radius: 4px;
  border: 1px solid transparent;
  font-size: 0.95rem;
  color: #4b5563;
  background: #f9fafb;
  cursor: pointer;
  transition: all 0.2s ease;
}

.sidebar-item:hover {
  background: #f3f4f6;
}

.sidebar-item.active {
  border-color: var(--stanford-red);
  background: #fef2f2;
  color: var(--stanford-red);
  font-weight: 700;
}

.sidebar-hint {
  color: #9ca3af;
  font-size: 0.8rem;
}

.letter-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(32px, 1fr));
  gap: 0.35rem;
}

.letter {
  height: 32px;
  width: 100%;
  border-radius: 4px;
  background: #f3f4f6;
  color: #6b7280;
  font-size: 0.8rem;
  font-weight: 700;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  border: 1px solid transparent;
  cursor: pointer;
  transition: all 0.2s ease;
}

.letter:hover {
  background: #e5e7eb;
}

.letter.active {
  background: var(--stanford-red);
  color: white;
  border-color: var(--stanford-red);
}

@media (max-width: 640px) {
  .sidebar-list.two-col {
    grid-template-columns: 1fr;
  }
}
</style>
