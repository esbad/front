<template>
  <div class="news-grid">
    <RouterLink
      v-for="(item, index) in newsList"
      :key="item.id || index"
      class="news-card"
      :to="item.link || `/news/${encodeURIComponent(item.id)}`"
    >
      <div class="card-image">
        <img :src="item.image" :alt="item.title" loading="lazy" />
        <div class="overlay">
          <div class="card-cat">{{ item.badge || item.category }}</div>
          <h3 class="card-title">{{ item.title }}</h3>
          <p class="card-desc">{{ item.description }}</p>
        </div>
      </div>
      <div class="card-date">{{ item.date }}</div>
    </RouterLink>
  </div>
</template>

<script setup>
import { RouterLink } from 'vue-router'

defineProps({
  newsList: {
    type: Array,
    default: () => []
  }
})
</script>

<style scoped>
.news-grid {
  display: grid;
  gap: clamp(1.5rem, 2.8vw, 2.25rem);
  grid-template-columns: repeat(auto-fit, minmax(320px, 1fr));
}

.news-card {
  display: flex;
  flex-direction: column;
  background: #fff;
  border-radius: 10px;
  box-shadow: 0 14px 38px -26px rgba(0, 0, 0, 0.32);
  overflow: hidden;
  transition: transform 0.35s ease, box-shadow 0.35s ease;
  cursor: pointer;
}

.news-card:hover {
  transform: translateY(-6px);
  box-shadow: 0 18px 42px -28px rgba(0, 0, 0, 0.35);
}

.card-image {
  width: 100%;
  aspect-ratio: 16 / 10;
  position: relative;
  overflow: hidden;
  background: #f1f5f9;
}

.card-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.45s ease;
}

.news-card:hover .card-image img {
  transform: scale(1.06);
}

.overlay {
  position: absolute;
  inset: 0;
  display: flex;
  flex-direction: column;
  justify-content: flex-end;
  gap: 0.35rem;
  padding: 1rem 1.15rem 1.25rem;
  background: linear-gradient(180deg, rgba(0, 0, 0, 0.05) 0%, rgba(0, 0, 0, 0.4) 55%, rgba(0, 0, 0, 0.72) 100%);
}

.card-cat {
  color: #f8fafc;
  font-weight: 800;
  font-size: 0.82rem;
  text-transform: uppercase;
  letter-spacing: 0.06em;
}

.card-title {
  margin: 0;
  font-family: var(--font-serif);
  font-size: 1.25rem;
  line-height: 1.35;
  color: #fff;
  transition: color 0.2s ease;
}

.news-card:hover .card-title {
  color: #fef3c7;
}

.card-desc {
  margin: 0;
  color: #e5e7eb;
  font-size: 0.9rem;
  line-height: 1.65;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.card-date {
  color: #9ca3af;
  font-size: 0.82rem;
  padding: 0.65rem 1.1rem 1rem;
}

@media (max-width: 720px) {
  .card-image {
    aspect-ratio: 4 / 3;
  }
}
</style>
