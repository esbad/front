<script setup>
import { computed } from 'vue'
import { RouterLink, useRoute } from 'vue-router'
import { getNewsById, getNewsDetail, getNextNews } from '@/data/news'

const route = useRoute()

const detail = computed(() => getNewsDetail(route.params.id))
const nextNews = computed(() => {
  if (detail.value?.nextId) return getNewsById(detail.value.nextId)
  return getNextNews(detail.value?.id)
})
</script>

<template>
  <main class="news-detail">
    <div class="main-container">
      <nav class="breadcrumb">
        <RouterLink to="/">首页</RouterLink>
        <span class="divider">/</span>
        <RouterLink to="/news">新闻资讯集</RouterLink>
        <span class="divider">/</span>
        <strong class="current">{{ detail.title }}</strong>
      </nav>

      <header class="article-header">
        <div class="kicker-badge">{{ detail.kicker }}</div>
        <h1 class="title">{{ detail.title }}</h1>
        <div class="meta-info">
          <span class="meta-item">{{ detail.date }}</span>
          <span class="meta-separator">·</span>
          <span class="meta-item">{{ detail.author }}</span>
          <template v-if="detail.location">
            <span class="meta-separator">·</span>
            <span class="meta-item">{{ detail.location }}</span>
          </template>
        </div>
      </header>

      <figure class="hero-figure" v-if="detail.hero">
        <img :src="detail.hero" :alt="detail.title" />
      </figure>
      <figcaption v-if="detail.caption" class="hero-caption">{{ detail.caption }}</figcaption>

      <article class="article-content" style="margin-top: 50px;">
        <div v-if="detail.lead" class="lead-text">
          {{ detail.lead }}
        </div>

        <template v-for="(block, idx) in detail.body" :key="idx">
          <h2 v-if="block.type === 'h2'">{{ block.text }}</h2>
          <blockquote v-else-if="block.type === 'blockquote'">{{ block.text }}</blockquote>
          <p v-else>{{ block.text }}</p>
        </template>

        <section v-if="detail.attachments?.length" class="download-section">
          <span class="section-label">附件 & 数据下载</span>
          <div class="file-list">
            <a
              v-for="file in detail.attachments"
              :key="file.label"
              class="file-card"
              :href="file.href || '#'"
              download
            >
              <div class="file-badge" :class="file.variant?.toLowerCase()">
                {{ file.type || file.variant }}
              </div>
              <div class="file-info">
                <span class="file-name">{{ file.label }}</span>
                <span class="file-meta">
                  {{ [file.size, file.meta].filter(Boolean).join(' · ') }}
                </span>
              </div>
              <div class="download-icon">↓</div>
            </a>
          </div>
        </section>
      </article>

      <footer class="article-footer" v-if="nextNews">
        <RouterLink :to="`/news/${encodeURIComponent(nextNews.id)}`" class="next-post-card">
          <span class="next-label">阅读下一篇</span>
          <div class="next-title">
            {{ nextNews.title }}
            <span class="next-arrow">→</span>
          </div>
        </RouterLink>
      </footer>
    </div>
  </main>
</template>

<style scoped>
.news-detail {
  --primary-red: #9d2235;
  --text-dark: #1a1a1a;
  --text-gray: #666;
  --bg-light: #f8f9fa;
  --border-color: #e5e5e5;
  --font-serif: var(--font-serif);
  --font-sans: var(--font-sans);
  background: #fff;
  color: var(--text-dark);
  line-height: 1.75;
  padding-bottom: 80px;
}

.main-container {
  max-width: 900px;
  margin: 0 auto;
  padding: 20px;
}

.breadcrumb {
  padding: 30px 0 20px;
  font-size: 0.9rem;
  color: var(--text-gray);
  font-weight: 500;
}

.back-link {
  text-decoration: none;
  color: var(--text-gray);
  transition: color 0.2s;
  display: inline-flex;
  align-items: center;
  gap: 5px;
}

.back-link:hover {
  color: var(--primary-red);
}

.breadcrumb .divider {
  margin: 0 10px;
  color: #ddd;
}

.article-header {
  margin-bottom: 40px;
  text-align: left;
}

.kicker-badge {
  display: inline-block;
  font-size: 0.85rem;
  font-weight: 700;
  color: var(--primary-red);
  text-transform: uppercase;
  letter-spacing: 0.05em;
  margin-bottom: 15px;
  position: relative;
  padding-left: 15px;
}

.kicker-badge::before {
  content: '';
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 8px;
  height: 2px;
  background: var(--primary-red);
}

h1.title {
  font-family: var(--font-serif);
  font-size: clamp(2.2rem, 4vw, 3rem);
  line-height: 1.2;
  color: var(--text-dark);
  margin-bottom: 25px;
  font-weight: 700;
}

.meta-info {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 15px;
  font-size: 0.95rem;
  color: var(--text-gray);
}

.meta-separator {
  color: #ccc;
  font-size: 0.8rem;
}

.hero-figure {
  margin: 0 auto 50px;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.08);
  max-height: 450px;
  width: 100%;
}

.hero-figure img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  display: block;
}

.hero-caption {
  font-size: 0.9rem;
  color: var(--text-gray);
  margin-top: 12px;
  text-align: left;
  font-family: var(--font-serif);
}

.article-content {
  max-width: 840px;
}

.lead-text {
  font-size: 1.4rem;
  line-height: 1.6;
  color: #333;
  font-family: var(--font-serif);
  margin-bottom: 40px;
  font-weight: 400;
  border-left: 4px solid var(--primary-red);
  padding-left: 20px;
}

.article-content p {
  margin-bottom: 2em;
  font-size: 1.125rem;
  text-align: justify;
}

.article-content h2 {
  font-family: var(--font-sans);
  font-size: 1.75rem;
  margin-top: 2.5em;
  margin-bottom: 1em;
  font-weight: 700;
  color: var(--text-dark);
}

.article-content blockquote {
  background: var(--bg-light);
  padding: 30px;
  border-radius: 8px;
  margin: 40px 0;
  font-family: var(--font-serif);
  font-size: 1.25rem;
  color: #555;
  font-style: italic;
}

.download-section {
  margin-top: 80px;
  padding-top: 40px;
  border-top: 1px solid var(--border-color);
}

.section-label {
  font-size: 0.85rem;
  font-weight: 700;
  color: var(--text-gray);
  text-transform: uppercase;
  letter-spacing: 0.05em;
  margin-bottom: 25px;
  display: block;
}

.file-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.file-card {
  display: flex;
  align-items: center;
  background: #fff;
  border: 1px solid var(--border-color);
  border-radius: 8px;
  padding: 20px;
  transition: all 0.2s ease;
  text-decoration: none;
  cursor: pointer;
}

.file-card:hover {
  border-color: var(--primary-red);
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

.file-badge {
  width: 44px;
  height: 44px;
  background-color: var(--bg-light);
  color: var(--text-dark);
  border-radius: 6px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 700;
  font-size: 0.8rem;
  margin-right: 15px;
  flex-shrink: 0;
}

.file-badge.pdf {
  color: #d32f2f;
  background: #fff0f0;
}

.file-badge.zip {
  color: #1976d2;
  background: #f0f7ff;
}

.file-info {
  flex-grow: 1;
}

.file-name {
  display: block;
  font-weight: 600;
  color: var(--text-dark);
  font-size: 1rem;
  margin-bottom: 4px;
}

.file-meta {
  font-size: 0.8rem;
  color: var(--text-gray);
}

.download-icon {
  color: var(--text-gray);
  margin-left: 10px;
}

.file-card:hover .download-icon {
  color: var(--primary-red);
}

.article-footer {
  margin-top: 60px;
  padding-top: 40px;
  border-top: 1px solid var(--border-color);
}

.next-post-card {
  display: block;
  text-decoration: none;
}

.next-label {
  font-size: 0.85rem;
  color: var(--text-gray);
  margin-bottom: 10px;
  display: block;
}

.next-title {
  font-family: var(--font-serif);
  font-size: 1.8rem;
  font-weight: 700;
  color: var(--text-dark);
  transition: color 0.2s;
  line-height: 1.3;
}

.next-post-card:hover .next-title {
  color: var(--primary-red);
}

.next-arrow {
  display: inline-block;
  margin-left: 10px;
  transition: transform 0.2s;
}

.next-post-card:hover .next-arrow {
  transform: translateX(5px);
}

@media (max-width: 768px) {
  h1.title {
    font-size: 2.2rem;
  }

  .hero-figure {
    max-height: 300px;
  }

  .file-list {
    grid-template-columns: 1fr;
  }
}
</style>
