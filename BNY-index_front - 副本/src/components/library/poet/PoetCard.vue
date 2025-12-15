<script setup>
import { RouterLink } from 'vue-router'

defineProps({
  poet: {
    type: Object,
    required: true
  }
})
</script>

<template>
  <RouterLink :to="`/poets/${poet.id}`" class="poet-card-link">
    <article class="poet-card">
      <div class="poet-card__cover">
        <img :src="poet.image" :alt="poet.name" />
        <div class="poet-card__tag">{{ poet.period }}</div>
      </div>

      <div class="poet-card__body">
        <div class="poet-card__header">
          <h3 class="poet-card__title">{{ poet.name }}</h3>
          <span class="poet-card__count">{{ poet.count }} 首收录</span>
        </div>

        <p class="poet-card__bio">
          {{ poet.bio }}
        </p>

        <div class="poet-card__footer">
          <span class="poet-card__cta">查看生平与作品 →</span>
        </div>
      </div>
    </article>
  </RouterLink>
</template>

<style scoped>
.poet-card-link {
  display: block;
  text-decoration: none;
  color: inherit;
}

.poet-card {
  display: flex;
  flex-direction: column;
  height: 100%;
  background: white;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  overflow: hidden;
  transition: transform 0.25s ease, box-shadow 0.25s ease;
  box-shadow: 0 12px 24px -18px rgba(0, 0, 0, 0.22);
}

.poet-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 16px 30px -18px rgba(0, 0, 0, 0.28);
}

.poet-card__cover {
  position: relative;
  height: 15rem;
  overflow: hidden;
  background: #f3f4f6;
}

.poet-card__cover img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  object-position: center;
  filter: grayscale(0.2);
  transition: transform 0.45s ease, filter 0.3s ease;
}

.poet-card:hover .poet-card__cover img {
  transform: scale(1.05);
  filter: grayscale(0);
}

.poet-card__tag {
  position: absolute;
  top: 0.85rem;
  left: 0.85rem;
  background: rgba(255, 255, 255, 0.95);
  padding: 0.35rem 0.6rem;
  font-size: 0.75rem;
  font-weight: 800;
  color: var(--stanford-red);
  border-left: 2px solid var(--stanford-red);
  box-shadow: 0 6px 12px -8px rgba(0, 0, 0, 0.18);
}

.poet-card__body {
  flex: 1;
  display: flex;
  flex-direction: column;
  padding: 1.25rem 1.3rem;
  gap: 0.75rem;
}

.poet-card__header {
  display: flex;
  align-items: baseline;
  justify-content: space-between;
  gap: 0.75rem;
}

.poet-card__title {
  font-family: var(--font-serif);
  font-size: 1.4rem;
  font-weight: 800;
  color: var(--stanford-black);
  transition: color 0.2s ease;
}

.poet-card:hover .poet-card__title {
  color: var(--stanford-red);
}

.poet-card__count {
  font-size: 0.78rem;
  color: #9ca3af;
  background: #f3f4f6;
  padding: 0.25rem 0.5rem;
  border-radius: 4px;
  white-space: nowrap;
}

.poet-card__bio {
  color: #4b5563;
  font-size: 0.95rem;
  line-height: 1.65;
  flex: 1;
}

.poet-card__footer {
  border-top: 1px solid #f1f5f9;
  padding-top: 0.9rem;
}

.poet-card__cta {
  font-size: 0.85rem;
  font-weight: 800;
  color: var(--stanford-red);
  letter-spacing: 0.04em;
}
</style>
