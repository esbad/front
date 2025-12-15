<script setup>
import { RouterLink } from 'vue-router'

defineProps({
  poem: {
    type: Object,
    required: true
  }
})
</script>

<template>
  <RouterLink :to="`/poems/${poem.id}`" class="poem-card-link">
    <article class="poem-card">
      <div class="poem-card__cover">
        <img :src="poem.image" :alt="poem.title" />
      </div>

      <div class="poem-card__body">
        <div class="poem-card__meta">
          <span class="meta-primary">
            {{ poem.author }} · {{ poem.dynasty }}
          </span>
          <span class="meta-id">ID: {{ poem.id }}</span>
        </div>

        <h3 class="poem-card__title">{{ poem.title }}</h3>

        <p class="poem-card__excerpt">
          “{{ poem.excerpt }}”
        </p>

        <div class="poem-card__footer">
          <span v-if="poem.location" class="meta-chip">
            <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z"></path>
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z"></path>
            </svg>
            {{ poem.location }}
          </span>
          <span v-if="poem.category" class="meta-chip">
            <svg class="icon" viewBox="0 0 24 24" stroke="currentColor" fill="none">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 7h.01M7 3h5c.512 0 1.024.195 1.414.586l7 7a2 2 0 010 2.828l-7 7a2 2 0 01-2.828 0l-7-7A1.994 1.994 0 013 12V7a4 4 0 014-4z"></path>
            </svg>
            {{ poem.category }}
          </span>
        </div>
      </div>
    </article>
  </RouterLink>
</template>

<style scoped>
.poem-card-link {
  text-decoration: none;
  color: inherit;
}
.poem-card {
  display: grid;
  grid-template-columns: 1fr;
  gap: 1rem;
  background: white;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  overflow: hidden;
  box-shadow: 0 12px 24px -18px rgba(0, 0, 0, 0.25);
  transition: transform 0.25s ease, box-shadow 0.25s ease;
}

.poem-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 16px 28px -18px rgba(0, 0, 0, 0.3);
}

.poem-card__cover {
  position: relative;
  aspect-ratio: 16 / 10;
  overflow: hidden;
}

.poem-card__cover img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.4s ease;
}

.poem-card:hover .poem-card__cover img {
  transform: scale(1.04);
}

.poem-card__body {
  padding: 1.2rem 1.2rem 1.1rem;
  display: flex;
  flex-direction: column;
  gap: 0.65rem;
}

.poem-card__meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 0.8rem;
  color: #9ca3af;
}

.meta-primary {
  color: var(--stanford-red);
  font-weight: 700;
  letter-spacing: 0.04em;
  text-transform: uppercase;
}

.meta-id {
  color: #9ca3af;
}

.poem-card__title {
  font-family: var(--font-serif);
  font-size: 1.35rem;
  font-weight: 800;
  color: var(--stanford-black);
  line-height: 1.25;
  transition: color 0.2s ease;
}

.poem-card:hover .poem-card__title {
  color: var(--stanford-red);
}

.poem-card__excerpt {
  color: #4b5563;
  line-height: 1.7;
  font-size: 0.98rem;
  font-style: italic;
  border-left: 2px solid #e5e7eb;
  padding-left: 0.8rem;
}

.poem-card__footer {
  display: flex;
  flex-wrap: wrap;
  gap: 0.75rem;
  padding-top: 0.8rem;
  border-top: 1px solid #f1f5f9;
  margin-top: auto;
}

.meta-chip {
  display: inline-flex;
  align-items: center;
  gap: 0.4rem;
  font-size: 0.85rem;
  color: #6b7280;
}

.icon {
  width: 14px;
  height: 14px;
}

@media (min-width: 768px) {
  .poem-card {
    grid-template-columns: 200px 1fr;
    gap: 0;
  }

  .poem-card__cover {
    height: 100%;
    min-height: 100%;
  }

  .poem-card__body {
    padding: 1.25rem 1.5rem;
  }
}
</style>
