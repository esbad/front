<script setup>
import { ref, computed } from 'vue'
import { useLocaleStore } from '@/stores/locale'

const { locale } = useLocaleStore()

const isMobileMenuOpen = ref(false)
const toggleMenu = () => { isMobileMenuOpen.value = !isMobileMenuOpen.value }

const navItems = computed(() => {
  if (locale.value === 'zh') {
    return {
      section: '新闻 & 资讯',
      links: [
        
        { label: '诗文数据库', to: '/library' },
        { label: '三维模型库', to: '/models' },
        { label: '成果项目库', to: '/projects' },
        { label: '关于', to: '/about' }
      ]
    }
  }
  return {
    section: 'Newsroom',
    links: [
      { label: 'Newsroom', to: '/news' },
      { label: 'Poetry Library', to: '/library' },
      { label: '3D Models', to: '/models' },
      { label: 'Project Archive', to: '/projects' }
    ]
  }
})
</script>

<template>
  <nav class="main-nav">
    <div class="container">
      <div class="nav-inner">

        <div class="nav-brand">
          <RouterLink to="/news" class="section-label">
            {{ navItems.section }}
          </RouterLink>
        </div>

        <div class="desktop-menu">
          <component
            v-for="item in navItems.links"
            :key="item.label"
            :is="item.to ? 'RouterLink' : 'a'"
            class="nav-link"
            :to="item.to"
            href="#"
          >
            {{ item.label }}
          </component>
        </div>

        <div class="mobile-toggle">
          <button @click="toggleMenu" class="btn-icon icon-btn" aria-label="menu">
            <svg width="24" height="24" fill="none" viewBox="0 0 24 24" stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16M4 18h16" />
            </svg>
          </button>
        </div>
      </div>
    </div>

    <div v-show="isMobileMenuOpen" class="mobile-dropdown">
      <component
        v-for="item in navItems.links"
        :key="item.label"
        :is="item.to ? 'RouterLink' : 'a'"
        class="mobile-link"
        :to="item.to"
        href="#"
        @click="isMobileMenuOpen = false"
      >
        {{ item.label }}
      </component>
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
  font-weight: 800;
  text-transform: uppercase;
  letter-spacing: 0.08em;
  font-size: 1.2rem;
  text-decoration: none;
}
.section-label:hover { color: var(--stanford-red); }


.desktop-menu {
  display: none;
  align-items: center;
  gap: 1.25rem;
}

.nav-link {
  color: var(--stanford-black);
  font-weight: 700;
  font-size: 1.05rem;
  transition: color 0.25s ease;
  position: relative;
  display: inline-flex;
  align-items: center;
  height: 100%;
  padding: 0.4rem 0;
}

.nav-link::after {
  content: '';
  position: absolute;
  left: 50%;
  bottom: -0.35rem;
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

.icon-btn { color: var(--stanford-red); }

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
  .desktop-menu { display: flex; }
  .mobile-toggle { display: none; }
  .mobile-dropdown { display: none !important; }
}
</style>
