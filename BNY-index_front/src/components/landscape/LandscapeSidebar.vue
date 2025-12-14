<script setup>
import { ref } from 'vue'

const emit = defineEmits(['change'])

const addressOptions = ref([
  { label: '全部市县', city: '', county: '' },
  { label: '绍兴·柯桥', city: '绍兴', county: '柯桥' },
  { label: '绍兴·越城', city: '绍兴', county: '越城' },
  { label: '宁波', city: '宁波', county: '' },
  { label: '台州', city: '台州', county: '' },
  { label: '杭州', city: '杭州', county: '' }
])

const seasonOptions = ref([
  { label: '全年皆宜', value: '' },
  { label: '春季', value: '春季' },
  { label: '夏季', value: '夏季' },
  { label: '秋季', value: '秋季' },
  { label: '冬季', value: '冬季' }
])

const selectedCity = ref('')
const selectedCounty = ref('')
const selectedSeason = ref('')

const selectAddress = (value) => {
  selectedCity.value = value.city
  selectedCounty.value = value.county
  notify()
}

const selectSeason = (value) => {
  selectedSeason.value = value === selectedSeason.value ? '' : value
  notify()
}

const notify = () => {
  emit('change', {
    city: selectedCity.value,
    county: selectedCounty.value,
    time: selectedSeason.value
  })
}
</script>

<template>
  <div class="landscape-sidebar">
    <h3 class="sidebar-title">景观索引</h3>

    <div class="sidebar-block">
      <h4>按市县</h4>
      <nav class="sidebar-list">
        <button
          v-for="item in addressOptions"
          :key="item.label"
          class="sidebar-item"
          :class="{ active: selectedCity === item.city && selectedCounty === item.county }"
          @click="selectAddress(item)"
          type="button"
        >
          {{ item.label }}
        </button>
      </nav>
    </div>

    <div class="sidebar-block">
      <h4>按季节</h4>
      <div class="type-chips">
        <button
          v-for="item in seasonOptions"
          :key="item.value || 'all-season'"
          class="type-chip"
          :class="{ active: selectedSeason === item.value }"
          @click="selectSeason(item.value)"
          type="button"
        >
          {{ item.label }}
        </button>
      </div>
    </div>
  </div>
</template>

<style scoped>
.landscape-sidebar {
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

.type-chips {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
}

.type-chip {
  padding: 0.55rem 0.95rem;
  border-radius: 6px;
  border: 1px solid #e5e7eb;
  background: #f9fafb;
  color: #4b5563;
  font-size: 0.85rem;
  font-weight: 700;
  cursor: pointer;
  transition: all 0.2s ease;
}

.type-chip:hover {
  border-color: var(--stanford-red);
  color: var(--stanford-red);
  background: #fef2f2;
}

.type-chip.active {
  border-color: var(--stanford-red);
  color: var(--stanford-red);
  background: #fef2f2;
}
</style>
