<script setup>
import { RouterLink } from 'vue-router'

defineProps({
  book: {
    type: Object,
    required: true
  }
})
</script>

<template>
  <RouterLink :to="`/classics/${book.id}`" class="book-card group">
    <article>
      <div class="book-card__cover">
        <div class="book-card__flag" v-if="book.badge">{{ book.badge }}</div>
        <div class="book-card__frame" :style="{ backgroundColor: book.spineColor || '#3d4c53' }">
          <div class="book-card__inner">
            <h3 class="book-card__title">{{ book.title }}</h3>
            <span class="book-card__meta">{{ book.meta }}</span>
          </div>
        </div>
      </div>

      <div class="book-card__body">
        <h3 class="book-card__heading">{{ book.displayTitle }}</h3>
        <p class="book-card__subtitle">{{ book.author }}</p>
        <p class="book-card__desc">
          {{ book.desc }}
        </p>
        <div class="book-card__footer">
          <span class="book-card__cta">{{ book.actionLabel }}</span>
          <span class="book-card__format">{{ book.format }}</span>
        </div>
      </div>
    </article>
  </RouterLink>
</template>

<style scoped>
.book-card {
  display: flex;
  flex-direction: column;
  height: 100%;
  gap: 0.75rem;
  text-decoration: none;
}

.book-card__cover {
  position: relative;
  aspect-ratio: 3 / 4;
  background: #f3f4f6;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 1rem;
}

.book-card__frame {
  width: 70%;
  height: 85%;
  position: relative;
  box-shadow: 2px 4px 12px rgba(0, 0, 0, 0.15);
  border-left: 4px solid rgba(255, 255, 255, 0.2);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
  display: flex;
  align-items: center;
  justify-content: center;
}

.book-card:hover .book-card__frame {
  transform: translateY(-4px);
  box-shadow: 4px 8px 20px rgba(0, 0, 0, 0.25);
}

.book-card__inner {
  width: 85%;
  height: 90%;
  border: 1px solid rgba(255, 255, 255, 0.3);
  display: flex;
  flex-direction: column;
  align-items: center;
  text-align: center;
  padding: 0.75rem;
  color: white;
}

.book-card__title {
  font-family: var(--font-serif);
  font-size: 1.3rem;
  font-weight: 800;
  letter-spacing: 0.08em;
  line-height: 1.3;
}

.book-card__meta {
  margin-top: auto;
  font-size: 0.7rem;
  opacity: 0.7;
}

.book-card__flag {
  position: absolute;
  top: 0.6rem;
  right: 0.6rem;
  background: var(--stanford-red);
  color: white;
  font-size: 0.65rem;
  font-weight: 800;
  padding: 0.25rem 0.6rem;
  text-transform: uppercase;
  letter-spacing: 0.04em;
  box-shadow: 0 6px 12px -10px rgba(0, 0, 0, 0.4);
}

.book-card__body {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.book-card__heading {
  font-family: var(--font-serif);
  font-size: 1.05rem;
  font-weight: 800;
  color: var(--stanford-black);
}

.book-card__subtitle {
  font-size: 0.82rem;
  color: #9ca3af;
}

.book-card__desc {
  color: #4b5563;
  font-size: 0.95rem;
  line-height: 1.65;
  flex: 1;
}

.book-card__footer {
  padding-top: 0.7rem;
  border-top: 1px solid #f0f2f5;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.book-card__cta {
  color: var(--stanford-red);
  font-size: 0.82rem;
  font-weight: 800;
  display: inline-flex;
  align-items: center;
  gap: 0.3rem;
}

.book-card__format {
  font-size: 0.7rem;
  color: #9ca3af;
}
</style>
