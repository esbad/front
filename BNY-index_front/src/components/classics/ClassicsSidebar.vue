<script setup>
import { ref } from 'vue'

const emit = defineEmits(['change'])

const categories = ref([
  { label: '全部典籍', value: '' },
  { label: '古籍善本', value: '古籍善本' },
  { label: '文史档案', value: '文史档案' },
  { label: '碑帖拓片', value: '碑帖拓片' },
  { label: '馆藏画本', value: '馆藏画本' }
])

const selectedCategory = ref('')

const selectCategory = (value) => {
  selectedCategory.value = value
  notify()
}

const notify = () => {
  emit('change', {
    type: selectedCategory.value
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
</style>
