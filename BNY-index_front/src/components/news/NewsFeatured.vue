<template>
  <div class="featured-card">
    <div class="featured-media">
      <img :src="imageUrl" :alt="title" />
      <span class="badge">FEATURED STORY</span>
    </div>

    <div class="featured-body">
      <div class="meta">
        <span class="meta-badge">{{ category }}</span>
        <span class="meta-divider"></span>
        <span class="meta-date">{{ date }}</span>
      </div>
      <h2 class="title">{{ title }}</h2>
      <p class="description">{{ description }}</p>
      <button class="read-more" type="button">{{ cta || '阅读完整报告 →' }}</button>
    </div>
  </div>
</template>

<script setup>
defineProps({
  title: {
    type: String,
    default: ''
  },
  description: {
    type: String,
    default: ''
  },
  date: {
    type: String,
    default: ''
  },
  category: {
    type: String,
    default: ''
  },
  imageUrl: {
    type: String,
    default: ''
  },
  cta: {
    type: String,
    default: ''
  }
})
</script>

<style scoped>
.featured-card {
  max-width: 1260px;
  margin: 0 auto;
  display: grid;
  grid-template-columns: minmax(0, 1.25fr) minmax(0, 0.75fr);
  gap: clamp(1.5rem, 3vw, 2.4rem);
  align-items: center;
}

.featured-media {
  position: relative;
  overflow: hidden;
  border-radius: 10px;
  background: #0f172a;
  aspect-ratio: 16 / 9;
  min-height: 360px;
  box-shadow: 0 28px 60px -30px rgba(0, 0, 0, 0.45);
}

.featured-media img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.6s ease;
}

.featured-media:hover img {
  transform: scale(1.02);
}

.badge {
  position: absolute;
  top: 14px;
  right: 14px;
  background: var(--stanford-red);
  color: #fff;
  font-weight: 800;
  letter-spacing: 0.08em;
  text-transform: uppercase;
  font-size: 0.75rem;
  padding: 0.45rem 0.85rem;
  border-radius: 3px;
  box-shadow: 0 10px 20px -12px rgba(0, 0, 0, 0.45);
}

.featured-body {
  max-width: 640px;
  margin-left: auto;
}

.meta {
  display: flex;
  align-items: center;
  gap: 0.7rem;
  color: #6b7280;
  font-size: 0.92rem;
}

.meta-badge {
  color: var(--stanford-red);
  font-weight: 800;
  letter-spacing: 0.04em;
  font-size: 0.9rem;
  text-transform: uppercase;
}

.meta-divider {
  width: 1px;
  height: 14px;
  background: #d4d4d8;
  display: inline-flex;
}

.meta-date {
  color: #9ca3af;
  font-weight: 600;
  font-size: 0.9rem;
}

.title {
  font-family: var(--font-serif);
  font-size: clamp(32px, 4.6vw, 44px);
  line-height: 1.2;
  margin: 0;
  color: var(--stanford-black);
  white-space: pre-line;
  margin-top: 0.4rem;
}

.description {
  color: #4b5563;
  font-size: 1.08rem;
  line-height: 1.8;
  margin-top: 1rem;
  margin-bottom: 1.4rem;
  max-width: 980px;
}

.read-more {
  display: inline-flex;
  align-items: center;
  gap: 0.5rem;
  padding-bottom: 0.25rem;
  border-bottom: 2px solid var(--stanford-red);
  color: var(--stanford-red);
  font-weight: 800;
  width: fit-content;
  transition: color 0.2s ease, border-color 0.2s ease;
}

.read-more:hover {
  color: var(--stanford-red-dark);
  border-color: var(--stanford-red-dark);
}

@media (max-width: 960px) {
  .featured-card {
    grid-template-columns: 1fr;
  }

  .featured-body {
    margin-left: 0;
  }
}
</style>
