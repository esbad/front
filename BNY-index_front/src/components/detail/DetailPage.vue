<script setup>
import { computed, useSlots } from 'vue'
import { RouterLink } from 'vue-router'

const props = defineProps({
  breadcrumb: {
    type: Array,
    default: () => []
  },
  sideSticky: {
    type: Number,
    default: 88 // px
  }
})

const slots = useSlots()
const hasSide = computed(() => !!slots.side)
</script>

<template>
  <div class="detail-page">
    <main class="detail-main">
      <nav v-if="breadcrumb.length" class="breadcrumb">
        <template v-for="(item, idx) in breadcrumb" :key="item.label || idx">
          <RouterLink v-if="item.to && idx !== breadcrumb.length - 1" :to="item.to">{{ item.label }}</RouterLink>
          <span v-else class="current">{{ item.label }}</span>
          <span v-if="idx !== breadcrumb.length - 1">/</span>
        </template>
      </nav>

      <div class="detail-grid" :class="{ 'with-side': hasSide }">
        <div class="detail-main-slot">
          <slot name="main" />
        </div>
        <aside v-if="hasSide" class="detail-side" :style="{ top: `${sideSticky}px` }">
          <slot name="side" />
        </aside>
      </div>
    </main>
  </div>
</template>

<style scoped>
.detail-page {
  background: #f9f9f7;
  min-height: 100vh;
}
.detail-main {
  max-width: 1380px;
  margin: 0 auto;
  padding: 3rem 1rem 4rem;
}
.breadcrumb {
  display: flex;
  gap: 0.5rem;
  font-size: 0.8rem;
  color: #6b7280;
  margin-bottom: 1.5rem;
}
.breadcrumb a { color: #6b7280; }
.breadcrumb a:hover { color: var(--stanford-red); }
.breadcrumb .current { color: var(--stanford-black); font-weight: 700; }

.detail-grid {
  display: grid;
  grid-template-columns: 1fr;
  gap: 1.5rem;
}
.detail-grid.with-side {
  grid-template-columns: 1fr;
}
.detail-side {
  position: sticky;
  align-self: start;
}

@media (min-width: 1024px) {
  .detail-grid.with-side {
    grid-template-columns: 2fr 1fr;
    gap: 1.75rem;
  }
}
</style>
