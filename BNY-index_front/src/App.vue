<script setup>
import { ref, computed } from 'vue'
import { RouterView, useRoute } from 'vue-router'
import SiteHeader from './components/layout/SiteHeader.vue'
import SiteNav from './components/layout/SiteNav.vue'
import SiteFooter from './components/layout/SiteFooter.vue'
import LoginModal from './components/auth/LoginModal.vue'
import { useLocaleStore } from '@/stores/locale'

const { locale } = useLocaleStore()
const showLogin = ref(false)
const route = useRoute()
const showNav = computed(() => !['poems', 'poem-detail', 'poets', 'landscapes', 'classics', 'quotes'].includes(route.name))
</script>

<template>
  <div class="app-container">
    <SiteHeader @open-login="showLogin = true" />
    <Transition name="nav-fade" mode="out-in">
      <SiteNav v-if="showNav" />
    </Transition>

    <RouterView />

    <SiteFooter />

    <LoginModal
      :show="showLogin"
      @close="showLogin = false"
      :lang="locale"
    />
  </div>
</template>

<style>
.nav-fade-enter-active,
.nav-fade-leave-active {
  transition: opacity 0.2s ease, transform 0.2s ease;
}
.nav-fade-enter-from,
.nav-fade-leave-to {
  opacity: 0;
  transform: translateY(-8px);
}
</style>
