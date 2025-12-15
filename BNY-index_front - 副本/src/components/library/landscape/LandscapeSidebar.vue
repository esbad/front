<script setup>
import { ref } from 'vue'

const emit = defineEmits(['change'])

const addressOptions = ref([
  { label: '全部市县', value: '' },
  { label: '绍兴', value: '绍兴' },
  { label: '台州', value: '台州' },
  { label: '越城', value: '越城' },
  { label: '新昌', value: '新昌' },
  { label: '嵊州', value: '嵊州' },
  { label: '上虞', value: '上虞' },
  { label: '天台', value: '天台' },
  { label: '柯桥', value: '柯桥' },
])

const seasonOptions = ref([
  { label: '四季皆宜', value: '四季皆宜' },
  { label: '春', value: '春' },
  { label: '夏', value: '夏' },
  { label: '秋', value: '秋' },
  { label: '冬', value: '冬' }
])

const selectedAddress = ref('')
const selectedSeason = ref('')

const selectAddress = (value) => {
  selectedAddress.value = value
  notify()
}

const selectSeason = (value) => {
  selectedSeason.value = value === selectedSeason.value ? '' : value
  notify()
}

const notify = () => {
  emit('change', {
    address: selectedAddress.value,
    time: selectedSeason.value
  })
}
</script>

<template>
  <div class="landscape-sidebar">
    <h3 class="sidebar-title">景观索引</h3>

    <div class="sidebar-block">
      <h4>按市县</h4>
      <nav class="sidebar-list" :class="{ 'two-col': addressOptions.length > 6 }">
        <button
          v-for="item in addressOptions"
          :key="item.value || 'all'"
          class="sidebar-item"
          :class="{ active: selectedAddress === item.value }"
          @click="selectAddress(item.value)"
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

@media (max-width: 640px) {
  .sidebar-list.two-col {
    grid-template-columns: 1fr;
  }
}
</style>
