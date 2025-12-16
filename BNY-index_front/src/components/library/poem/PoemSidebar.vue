<script setup>
import { ref, onMounted } from 'vue'
import { getCategories } from '@/api/library/poem'

const emit = defineEmits(['change'])

const dynasties = ref(['晋','隋', '唐', '宋', '元', '明', '清', '民国'])
const themes = ref([])

const selectedDynasty = ref('')
const selectedCategory = ref(null)

onMounted(async () => {
  try {
    const res = await getCategories()
    const data = res?.data?.data || res?.data || res
    dynasties.value = data?.dynasty?.length ? data.dynasty : dynasties.value
    themes.value = data?.theme?.length ? data.theme : []
  } catch (error) {
    console.error('获取分类失败', error)
  }
})

const selectDynasty = (val) => {
  selectedDynasty.value = val === selectedDynasty.value ? '' : val
  notifyParent()
}

const selectCategory = (id) => {
  selectedCategory.value = id === selectedCategory.value ? null : id
  notifyParent()
}

const notifyParent = () => {
  emit('change', {
    dynasty: selectedDynasty.value,
    categoryId: selectedCategory.value
  })
}
</script>

<template>
  <div class="poem-sidebar">
    <h3 class="sidebar-title">分类筛选</h3>

    <nav class="sidebar-list" :class="{ 'two-col': themes.length > 6 }">
      <button
        class="sidebar-item"
        :class="{ active: !selectedCategory }"
        @click="selectCategory(null)"
        type="button"
      >
        全部诗文
      </button>

      <button
        v-for="item in themes"
        :key="item.id"
        class="sidebar-item"
        :class="{ active: selectedCategory === item.id }"
        @click="selectCategory(item.id)"
        type="button"
      >
        {{ item.name }}
      </button>
    </nav>

    <div class="sidebar-block">
      <h4>按朝代</h4>
      <div class="dynasty-chips">
        <span
          v-for="d in dynasties"
          :key="d"
          class="chip"
          :class="{ active: selectedDynasty === d }"
          @click="selectDynasty(d)"
        >
          {{ d }}
        </span>
      </div>
    </div>
  </div>
</template>

<style scoped>
.poem-sidebar {
  background: white;
  border: 2px solid #e5e7eb;
  padding: 1.8rem;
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

.sidebar-block {
  margin-top: 1.25rem;
  padding-top: 1rem;
  border-top: 1px solid #f0f2f5;
}

.sidebar-block h4 {
  font-size: 0.8rem;
  letter-spacing: 0.08em;
  text-transform: uppercase;
  color: #9ca3af;
  margin-bottom: 0.65rem;
}

.dynasty-chips {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
}

.chip {
  display: inline-flex;
  align-items: center;
  padding: 0.4rem 0.8rem;
  border-radius: 999px;
  background: #f3f4f6;
  color: #4b5563;
  font-size: 0.85rem;
  cursor: pointer;
  transition: all 0.2s ease;
  border: 1px solid transparent;
}

.chip:hover {
  background: #e5e7eb;
}

.chip.active {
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
