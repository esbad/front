<script setup>
import { computed } from 'vue'

const props = defineProps({
  page: {
    type: Number,
    required: true,
    default: 1
  },
  size: {
    type: Number,
    default: 20
  },
  total: {
    type: Number,
    required: true,
    default: 0
  }
})

const emit = defineEmits(['update:page', 'change'])

const totalPages = computed(() => Math.max(1, Math.ceil(props.total / props.size)))

const handlePageChange = (newPage) => {
  if (newPage > 0 && newPage <= totalPages.value && newPage !== props.page) {
    emit('update:page', newPage)
    emit('change', newPage)
  }
}

const visiblePages = computed(() => {
  const pages = []
  const current = props.page
  const total = totalPages.value

  if (total <= 7) {
    for (let i = 1; i <= total; i++) pages.push(i)
  } else {
    pages.push(1)
    if (current > 4) pages.push('...')
    const start = Math.max(2, current - 1)
    const end = Math.min(total - 1, current + 1)
    for (let i = start; i <= end; i++) pages.push(i)
    if (current < total - 3) pages.push('...')
    pages.push(total)
  }
  return pages
})
</script>

<template>
  <nav v-if="totalPages >= 1" class="pagination">
    <button
      class="page-btn"
      :disabled="page === 1"
      @click="handlePageChange(page - 1)"
    >
      Previous
    </button>

    <template v-for="(p, index) in visiblePages" :key="index">
      <span v-if="p === '...'" class="ellipsis">...</span>
      <button
        v-else
        class="page-btn"
        :class="{ active: p === page }"
        @click="handlePageChange(p)"
      >
        {{ p }}
      </button>
    </template>

    <button
      class="page-btn"
      :disabled="page === totalPages"
      @click="handlePageChange(page + 1)"
    >
      Next
    </button>
  </nav>
</template>

<style scoped>
.pagination {
  display: flex;
  gap: 0.5rem;
  justify-content: center;
  align-items: center;
  margin-top: 2.5rem;
}

.page-btn {
  padding: 0.55rem 0.95rem;
  border: 1px solid #d1d5db;
  border-radius: 4px;
  background: white;
  color: #4b5563;
  font-size: 0.9rem;
  font-weight: 600;
  cursor: pointer;
  transition: background-color 0.15s ease, color 0.15s ease, border-color 0.15s ease;
}

.page-btn:hover {
  background: #f9fafb;
}

.page-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
  background: #f9fafb;
}

.page-btn.active {
  background: var(--stanford-red);
  border-color: var(--stanford-red);
  color: white;
}

.ellipsis {
  color: #9ca3af;
  padding: 0.4rem 0.35rem;
}
</style>
