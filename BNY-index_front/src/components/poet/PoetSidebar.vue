<script setup>
import { ref, onMounted } from 'vue'

const emit = defineEmits(['change'])

const dynasties = ref([
  { label: '全部诗人', value: '' },
  { label: '初唐 (618-712)', value: '初唐' },
  { label: '盛唐 (713-766)', value: '盛唐' },
  { label: '中唐 (766-835)', value: '中唐' },
  { label: '晚唐 (836-907)', value: '晚唐' }
])

const letters = ref([
  'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
  'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'
])

const selectedDynasty = ref('')
const selectedLetter = ref('')

onMounted(() => {
  notify()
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

const notify = () => {
  emit('change', {
    dynasty: selectedDynasty.value,
    letter: selectedLetter.value
  })
}
</script>

<template>
  <div class="poet-sidebar">
    <h3 class="sidebar-title">诗人索引</h3>

    <div class="sidebar-block">
      <h4>按时期</h4>
      <nav class="sidebar-list">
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
  gap: 0.5rem;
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
</style>
