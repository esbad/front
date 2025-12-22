<script setup>
const props = defineProps({
  stats: {
    type: Array,
    default: () => []
  }
})
</script>

<template>
  <section class="projects-stats">
    <div class="container projects-container">
      <div class="stats-grid">
        <article v-for="stat in props.stats" :key="stat.id" class="stat-card">
          <div class="stat-meta">
            <span class="stat-label">{{ stat.label }}</span>
            <svg v-if="stat.icon === 'paper'" class="stat-icon" viewBox="0 0 24 24" aria-hidden="true">
              <path d="M14 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8z" />
              <polyline points="14 2 14 8 20 8" />
              <line x1="16" y1="13" x2="8" y2="13" />
              <line x1="16" y1="17" x2="8" y2="17" />
              <polyline points="10 9 9 9 8 9" />
            </svg>
            <svg v-else-if="stat.icon === 'trophy'" class="stat-icon" viewBox="0 0 24 24" aria-hidden="true">
              <circle cx="12" cy="8" r="7" />
              <polyline points="8.21 13.89 7 23 12 20 17 23 15.79 13.88" />
            </svg>
            <svg v-else-if="stat.icon === 'globe'" class="stat-icon" viewBox="0 0 24 24" aria-hidden="true">
              <circle cx="12" cy="12" r="10" />
              <line x1="2" y1="12" x2="22" y2="12" />
              <path d="M12 2a15.3 15.3 0 0 1 4 10 15.3 15.3 0 0 1-4 10 15.3 15.3 0 0 1-4-10 15.3 15.3 0 0 1 4-10z" />
            </svg>
            <svg v-else-if="stat.icon === 'layers'" class="stat-icon" viewBox="0 0 24 24" aria-hidden="true">
              <polygon points="12 2 2 7 12 12 22 7 12 2" />
              <polyline points="2 17 12 22 22 17" />
              <polyline points="2 12 12 17 22 12" />
            </svg>
          </div>
          <div class="stat-value">{{ stat.value }}</div>
          <div class="stat-desc">
            <template v-if="stat.trend">
              <span class="trend-up">{{ stat.trend }}</span>
              {{ stat.desc }}
            </template>
            <template v-else>
              {{ stat.desc }}
            </template>
          </div>
        </article>
      </div>
    </div>
  </section>
</template>

<style scoped>
.projects-stats {
  padding: 0 0 2rem;
}

.projects-container {
  max-width: 1280px;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, minmax(0, 1fr));
  gap: 24px;
}

.stat-card {
  background: var(--projects-bg-surface);
  border: 1px solid var(--projects-border);
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 1px 3px rgba(16, 24, 40, 0.05);
  transition: transform 0.2s ease, box-shadow 0.2s ease;
}

.stat-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 12px 24px -8px rgba(0, 0, 0, 0.08);
}

.stat-meta {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 16px;
}

.stat-label {
  font-size: 0.9rem;
  font-weight: 600;
  color: var(--projects-text-secondary);
}

.stat-icon {
  color: #98a2b3;
  width: 20px;
  height: 20px;
  fill: none;
  stroke: currentColor;
  stroke-width: 2;
  stroke-linecap: round;
  stroke-linejoin: round;
}

.stat-value {
  font-family: var(--font-serif);
  font-size: 2.5rem;
  font-weight: 600;
  color: var(--projects-text-main);
  line-height: 1;
  margin-bottom: 8px;
}

.stat-desc {
  font-size: 0.8rem;
  color: var(--projects-text-tertiary);
}

.trend-up {
  color: #027a48;
  font-weight: 600;
  margin-right: 0.25rem;
}

@media (max-width: 1024px) {
  .stats-grid {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
}

@media (max-width: 640px) {
  .stats-grid {
    grid-template-columns: 1fr;
  }
}
</style>
