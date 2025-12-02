import { createRouter, createWebHistory } from 'vue-router'

import HomeView from '@/views/HomeView.vue'
import PoemView from '@/views/PoemView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView
    },
    {
      path: '/poems',
      name: 'poems',
      component: PoemView
    }
  ],
  scrollBehavior() {
    return { top: 0 }
  }
})

export default router
