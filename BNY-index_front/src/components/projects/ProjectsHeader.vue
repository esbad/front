<script setup>
const emit = defineEmits(['import', 'create'])
</script>

<template>
  <header class="projects-header">
    <div class="container projects-container">
      <div class="header-inner">
        <div class="header-title">
          <h1>成果项目库</h1>
          <p>Achievement Library · 实验室学术资产归档</p>
        </div>
        <div class="action-group">
          <button class="projects-btn projects-btn--ghost" type="button" @click="emit('import')">
            <svg viewBox="0 0 24 24" aria-hidden="true">
              <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4" />
              <polyline points="7 10 12 15 17 10" />
              <line x1="12" y1="15" x2="12" y2="3" />
            </svg>
            导入 Excel
          </button>
          <button class="projects-btn projects-btn--primary" type="button" @click="emit('create')">
            <svg viewBox="0 0 24 24" aria-hidden="true">
              <line x1="12" y1="5" x2="12" y2="19" />
              <line x1="5" y1="12" x2="19" y2="12" />
            </svg>
            新增记录
          </button>
        </div>
      </div>
    </div>
  </header>
</template>

<style scoped>
.projects-header {
  padding: 2.5rem 0 1.5rem;
}

.projects-container {
  max-width: 1280px;
}

.header-inner {
  display: flex;
  justify-content: space-between;
  align-items: flex-end;
  gap: 1.5rem;
  flex-wrap: wrap;
}

.header-title h1 {
  font-family: var(--font-serif);
  font-size: clamp(2rem, 3vw, 2.5rem);
  font-weight: 700;
  letter-spacing: -0.02em;
  color: var(--projects-text-main);
  margin-bottom: 0.5rem;
}

.header-title p {
  color: var(--projects-text-secondary);
  font-size: 1rem;
}

.action-group {
  display: flex;
  gap: 0.75rem;
  flex-wrap: wrap;
}

.projects-btn {
  height: 44px;
  padding: 0 1.2rem;
  border-radius: 8px;
  font-size: 0.9rem;
  font-weight: 600;
  display: inline-flex;
  align-items: center;
  gap: 0.5rem;
  border: 1px solid transparent;
  box-shadow: 0 1px 2px rgba(16, 24, 40, 0.05);
  transition: all 0.2s ease;
}

.projects-btn svg {
  width: 16px;
  height: 16px;
  fill: none;
  stroke: currentColor;
  stroke-width: 2;
  stroke-linecap: round;
  stroke-linejoin: round;
}

.projects-btn--ghost {
  background: #fff;
  border-color: #d0d5dd;
  color: #344054;
}

.projects-btn--ghost:hover {
  background: #f9fafb;
  border-color: #98a2b3;
}

.projects-btn--primary {
  background: var(--projects-primary, #781010);
  border-color: var(--projects-primary, #781010);
  color: #fff;
}

.projects-btn--primary:hover {
  background: var(--projects-primary-hover, #5a0c0c);
  border-color: var(--projects-primary-hover, #5a0c0c);
}
</style>
