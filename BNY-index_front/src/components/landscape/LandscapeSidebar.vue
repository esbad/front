<script setup>
import { ref } from 'vue'

const emit = defineEmits(['change'])

const regions = ref([
  { label: '全部地域', value: '' },
  { label: '绍兴 (Shaoxing)', value: '绍兴' },
  { label: '台州 (Taizhou)', value: '台州' },
  { label: '宁波 (Ningbo)', value: '宁波' },
  { label: '杭州 (Hangzhou)', value: '杭州' }
])

const types = ref(['名山', '江河', '古刹', '城镇'])

const selectedRegion = ref('')
const selectedType = ref('')

const selectRegion = (value) => {
  selectedRegion.value = value
  notify()
}

const selectType = (value) => {
  selectedType.value = value === selectedType.value ? '' : value
  notify()
}

const notify = () => {
  emit('change', {
    region: selectedRegion.value,
    type: selectedType.value
  })
}
</script>

<template>
  <div class="landscape-sidebar">
    <h3 class="sidebar-title">景观索引</h3>

    <div class="sidebar-block">
      <h4>按地域</h4>
      <nav class="sidebar-list">
        <button
          v-for="item in regions"
          :key="item.value || 'all'"
          class="sidebar-item"
          :class="{ active: selectedRegion === item.value }"
          @click="selectRegion(item.value)"
          type="button"
        >
          {{ item.label }}
        </button>
      </nav>
    </div>

    <div class="sidebar-block">
      <h4>按类型</h4>
      <div class="type-chips">
        <button
          v-for="t in types"
          :key="t"
          class="type-chip"
          :class="{ active: selectedType === t }"
          @click="selectType(t)"
          type="button"
        >
          {{ t }}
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
