<script setup>
import { RouterLink } from 'vue-router'

defineProps({
  spot: {
    type: Object,
    required: true
  }
})
</script>

<template>
  <RouterLink :to="`/landscapes/${spot.id}`" class="landscape-card-link">
    <article class="landscape-card group">
      <div class="landscape-card__cover">
        <img :src="spot.coverImage" :alt="spot.name" />
        <div class="landscape-card__badge">
          <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 11a7 7 0 01-7 7m0 0a7 7 0 01-7-7m7 7v4m0 0H8m4 0h4m-4-8a3 3 0 01-3-3V5a3 3 0 116 0v6a3 3 0 01-3 3z" />
          </svg>
          关联 {{ spot.poemCount }} 首诗
        </div>
        <div class="landscape-card__loc">{{ spot.address }}</div>
      </div>

      <div class="landscape-card__body">
        <div class="landscape-card__header">
          <h3 class="landscape-card__title">{{ spot.name }}</h3>
          <span class="landscape-card__tag">{{ spot.time || '推荐季节' }}</span>
        </div>
        <p class="landscape-card__desc">
          {{ spot.description }}
        </p>
        <span class="landscape-card__link">探索地图 & 诗文</span>
      </div>
    </article>
  </RouterLink>
</template>

<style scoped>
.landscape-card-link {
  display: block;
  text-decoration: none;
  color: inherit;
}

.landscape-card {
  display: flex;
  flex-direction: column;
  height: 100%;
  gap: 1rem;
}

.landscape-card__cover {
  position: relative;
  height: 16rem;
  border-radius: 6px;
  overflow: hidden;
  box-shadow: 0 8px 18px -12px rgba(0, 0, 0, 0.3);
}

.landscape-card__cover img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.6s ease;
}

.landscape-card:hover .landscape-card__cover img {
  transform: scale(1.05);
}

.landscape-card__badge {
  position: absolute;
  top: 0.9rem;
  right: 0.9rem;
  background: rgba(255, 255, 255, 0.92);
  padding: 0.45rem 0.75rem;
  font-size: 0.8rem;
  font-weight: 800;
  color: var(--stanford-red);
  display: inline-flex;
  align-items: center;
  gap: 0.35rem;
  border-radius: 6px;
  box-shadow: 0 8px 16px -12px rgba(0, 0, 0, 0.25);
}

.landscape-card__loc {
  position: absolute;
  bottom: 0.9rem;
  left: 0.9rem;
  background: rgba(0, 0, 0, 0.55);
  color: white;
  padding: 0.35rem 0.65rem;
  font-size: 0.75rem;
  letter-spacing: 0.05em;
  text-transform: uppercase;
  border-radius: 4px;
}

.landscape-card__body {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 0.65rem;
}

.landscape-card__header {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 0.5rem;
}

.landscape-card__title {
  font-family: var(--font-serif);
  font-size: 1.4rem;
  font-weight: 800;
  color: var(--stanford-black);
  transition: color 0.2s ease;
}

.landscape-card:hover .landscape-card__title {
  color: var(--stanford-red);
}

.landscape-card__tag {
  font-size: 0.78rem;
  color: #9ca3af;
  background: #f3f4f6;
  padding: 0.3rem 0.6rem;
  border-radius: 999px;
  border: 1px solid #e5e7eb;
  white-space: nowrap;
}

.landscape-card__desc {
  color: #4b5563;
  font-size: 0.95rem;
  line-height: 1.65;
  flex: 1;
}

.landscape-card__link {
  display: inline-block;
  color: var(--stanford-red);
  font-size: 0.85rem;
  font-weight: 800;
  letter-spacing: 0.04em;
  border-bottom: 1px solid var(--stanford-red);
  padding-bottom: 0.15rem;
  width: max-content;
}

.icon {
  width: 14px;
  height: 14px;
}
</style>
