<template>
  <div class="news-list">
    <article
      v-for="(item, idx) in newsList"
      :key="item.id || idx"
      class="news-row"
    >
      <div class="media">
        <img :src="item.image" :alt="item.title" loading="lazy" />
        <span v-if="item.status" class="status">{{ item.status }}</span>
      </div>

      <div class="body">
        <div class="meta">
          <span class="badge" v-if="item.badge || item.category">{{ item.badge || item.category }}</span>
          <span class="year" v-if="item.year || item.date">{{ item.year || item.date?.slice(0, 4) }}</span>
        </div>
        <h3 class="title">{{ item.title }}</h3>
        <p class="desc">{{ item.description }}</p>

        <div class="footer">
          <div class="tags" v-if="item.tags?.length">
            <span v-for="tag in item.tags" :key="tag" class="tag">{{ tag }}</span>
          </div>
          <a class="cta" :href="item.link || '#'" :aria-label="item.cta || '查看详情'">
            {{ item.cta || '查看详情 →' }}
          </a>
        </div>
      </div>
    </article>
  </div>
</template>

<script setup>
defineProps({
  newsList: {
    type: Array,
    default: () => []
  }
})
</script>

<style scoped>
.news-list {
  display: flex;
  flex-direction: column;
  gap: 0.75rem;
}

.news-row {
  display: grid;
  grid-template-columns: 0.8fr 1.2fr;
  gap: 0.9rem;
  padding: 0.75rem 0;
  border-bottom: 1px solid #e5e7eb;
  min-height: 160px;
}

.media {
  position: relative;
  border-radius: 8px;
  overflow: hidden;
  background: #f8fafc;
  aspect-ratio: 16 / 9;
  min-height: 160px;
  max-height: 220px;
}

.media img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.45s ease;
}

.news-row:hover .media img {
  transform: scale(1.03);
}

.status {
  position: absolute;
  top: 6px;
  left: 6px;
  background: #8c1515;
  color: #fff;
  font-weight: 800;
  letter-spacing: 0.05em;
  font-size: 0.7rem;
  padding: 0.18rem 0.5rem;
  border-radius: 4px;
}

.body {
  display: flex;
  flex-direction: column;
  gap: 0.4rem;
}

.meta {
  display: flex;
  align-items: center;
  gap: 0.55rem;
  color: #6b7280;
  font-size: 0.9rem;
}

.badge {
  color: #8c1515;
  font-weight: 800;
  letter-spacing: 0.06em;
  font-size: 0.8rem;
  background: #fef2f2;
  padding: 0.12rem 0.45rem;
  border-radius: 4px;
}

.year {
  font-weight: 700;
  color: #9ca3af;
}

.title {
  margin: 0;
  font-family: var(--font-serif);
  font-size: 1.32rem;
  color: #2e2d29;
}

.desc {
  margin: 0;
  color: #4d4f53;
  line-height: 1.65;
  font-size: 1rem;
}

.tags {
  display: flex;
  flex-wrap: wrap;
  gap: 0.3rem;
}

.tag {
  background: #f3f4f6;
  color: #4d4f53;
  font-size: 0.76rem;
  padding: 0.2rem 0.48rem;
  border-radius: 4px;
}

.footer {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 0.75rem;
  margin-top: auto;
}

.cta {
  margin-top: auto;
  align-self: flex-end;
  color: #8c1515;
  font-weight: 800;
  text-decoration: none;
  border-bottom: 1px solid transparent;
  padding-bottom: 0.15rem;
  font-size: 0.92rem;
  transition: color 0.2s ease, border-color 0.2s ease;
}

.cta:hover {
  color: #641010;
  border-color: #641010;
}

@media (max-width: 900px) {
  .news-row {
    grid-template-columns: 1fr;
    gap: 1rem;
  }

  .cta {
    align-self: flex-start;
  }
}
</style>
