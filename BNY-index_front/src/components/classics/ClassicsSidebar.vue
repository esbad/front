<script setup>
import { ref } from 'vue'

const emit = defineEmits(['change'])

const categories = ref([
  { label: '全部典籍', value: '' },
  { label: '古籍善本 (Ancient)', value: 'ancient' },
  { label: '地方方志 (Gazetteers)', value: 'gazetteer' },
  { label: '现代研究 (Research)', value: 'research' },
  { label: '音画档案 (Media)', value: 'media' }
])

const formats = ref([
  { label: '古本影印 (Scanned)', value: 'scan' },
  { label: '全文录入 (Text)', value: 'text' },
  { label: '可下载 PDF', value: 'pdf' }
])

const selectedCategory = ref('')
const selectedFormats = ref([])

const selectCategory = (value) => {
  selectedCategory.value = value
  notify()
}

const toggleFormat = (value) => {
  if (selectedFormats.value.includes(value)) {
    selectedFormats.value = selectedFormats.value.filter((f) => f !== value)
  } else {
    selectedFormats.value = [...selectedFormats.value, value]
  }
  notify()
}

const notify = () => {
  emit('change', {
    category: selectedCategory.value,
    format: selectedFormats.value
  })
}
</script>

<template>
  <div class="classics-sidebar">
    <h3 class="sidebar-title">馆藏分类</h3>

    <div class="sidebar-block">
      <h4>类别</h4>
      <nav class="sidebar-list">
        <button
          v-for="item in categories"
          :key="item.value || 'all'"
          class="sidebar-item"
          :class="{ active: selectedCategory === item.value }"
          @click="selectCategory(item.value)"
          type="button"
        >
          {{ item.label }}
        </button>
      </nav>
    </div>

    <div class="sidebar-block">
      <h4>格式</h4>
      <div class="format-list">
        <label
          v-for="item in formats"
          :key="item.value"
          class="format-row"
        >
          <input
            type="checkbox"
            :checked="selectedFormats.includes(item.value)"
            @change="toggleFormat(item.value)"
          />
          <span>{{ item.label }}</span>
        </label>
      </div>
    </div>
  </div>
</template>

<style scoped>
.classics-sidebar {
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

.format-list {
  display: grid;
  gap: 0.6rem;
}

.format-row {
  display: flex;
  align-items: center;
  gap: 0.55rem;
  color: #4b5563;
  font-size: 0.92rem;
  cursor: pointer;
}

.format-row input {
  width: 16px;
  height: 16px;
  accent-color: var(--stanford-red);
}
</style>
