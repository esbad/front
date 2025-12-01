<script setup>
import { ref, computed } from 'vue'
import { useLocaleStore } from '@/stores/locale'

const { locale } = useLocaleStore()

const isMobileMenuOpen = ref(false)
const toggleMenu = () => { isMobileMenuOpen.value = !isMobileMenuOpen.value }

const labels = computed(() => {
  if (locale.value === 'zh') {
    return {
      section: '新闻 & 纪实',
      links: ['诗文', '诗人', '名句', '字词解析', '风景名胜', '古今典册', '关于'],
      search: '搜索'
    }
  }
  return {
    section: 'News & Features',
    links: ['Poems', 'Poets', 'Quotes', 'Glossary', 'Scenic Spots', 'Classics', 'About'],
    search: 'Search'
  }
})
</script>

<template>
  <nav class="main-nav">
    <div class="container">
      <div class="nav-inner">

        <div class="nav-brand">
          <span class="section-label">{{ labels.section }}</span>
        </div>

        <div class="desktop-menu">
          <a v-for="item in labels.links" :key="item" href="#" class="nav-link">{{ item }}</a>
          <button class="icon-btn search-btn" :aria-label="labels.search">
            <svg width="20" height="20" fill="none" viewBox="0 0 24 24" stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
            </svg>
          </button>
        </div>

        <div class="mobile-toggle">
          <button @click="toggleMenu" class="icon-btn" aria-label="menu">
            <svg width="24" height="24" fill="none" viewBox="0 0 24 24" stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16M4 18h16" />
            </svg>
          </button>
        </div>
      </div>
    </div>

    <div v-show="isMobileMenuOpen" class="mobile-dropdown">
      <a v-for="item in labels.links" :key="item" href="#" class="mobile-link">{{ item }}</a>
    </div>
  </nav>
</template>

<style scoped>
.main-nav {
  background-color: rgba(255, 255, 255, 0.95);
  border-bottom: 1px solid #e5e7eb;
  position: sticky;
  top: 0;
  z-index: 40;
  backdrop-filter: blur(12px);
}

.main-nav .container {
  max-width: var(--container-width);
  width: 100%;
  padding-left: clamp(1rem, 3vw, 2.5rem);
  padding-right: clamp(1rem, 3vw, 2.5rem);
}

.nav-inner {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: var(--header-height-mobile);
}

.section-label {
  color: var(--stanford-red);
  font-family: var(--font-sans);
  font-weight: 700;
  text-transform: uppercase;
  letter-spacing: 0.05em;
  font-size: 1.25rem;
}

.desktop-menu {
  display: none;
  align-items: center;
  gap: 1.5rem;
}

.nav-link {
  color: var(--stanford-black);
  font-weight: 600;
  font-size: 1.15rem;
  transition: color 0.25s ease;
  position: relative;
  display: flex;
  align-items: center;
  height: 100%;
  padding-bottom: 0.4rem;
}

.nav-link::after {
  content: '';
  position: absolute;
  left: 50%;
  bottom: -0.3rem;
  width: 0;
  height: 3px;
  background: var(--stanford-red);
  transition: width 0.25s ease, left 0.25s ease;
}

.nav-link:hover {
  color: var(--stanford-red);
}

.nav-link:hover::after {
  width: 100%;
  left: 0;
}

.icon-btn {
  color: var(--stanford-red);
  padding: 0.5rem;
  border-radius: 9999px;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: background-color 0.2s;
}
.icon-btn:hover { background-color: #fef2f2; }

.mobile-toggle { display: block; }

.mobile-dropdown {
  background-color: var(--light-grey);
  border-top: 1px solid #e5e7eb;
  padding: 0.5rem 1rem;
  box-shadow: inset 0 2px 4px 0 rgba(0, 0, 0, 0.06);
}

.mobile-link {
  display: block;
  padding: 0.75rem 0.5rem;
  font-size: 0.875rem;
  font-weight: 500;
  color: var(--stanford-black);
  border-bottom: 1px solid #f3f4f6;
}
.mobile-link:last-child { border-bottom: none; }
.mobile-link:hover {
  color: var(--stanford-red);
  background-color: rgba(0, 0, 0, 0.02);
}

@media (min-width: 1024px) {
  .nav-inner { height: var(--header-height-desktop); }
  .desktop-menu { display: flex; }
  .mobile-toggle { display: none; }
  .mobile-dropdown { display: none !important; }
}
</style>
