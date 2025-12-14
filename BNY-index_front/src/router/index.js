import { createRouter, createWebHistory } from 'vue-router'

import HomeView from '@/views/HomeView.vue'
import PoemView from '@/views/PoemView.vue'
import PoemDetailView from '@/views/PoemDetailView.vue'
import PoetView from '@/views/PoetView.vue'
import PoetDetailView from '@/views/PoetDetailView.vue'
import LandscapeView from '@/views/LandscapeView.vue'
import LandscapeDetailView from '@/views/LandscapeDetailView.vue'
import ClassicsView from '@/views/ClassicsView.vue'
import QuotesView from '@/views/QuotesView.vue'
import ClassicsDetailView from '@/views/ClassicsDetailView.vue'
import AboutView from '@/views/AboutView.vue'
import UserCenterView from '@/views/UserCenterView.vue'
import ContentUploadView from '@/views/ContentUploadView.vue'
import WordView from '@/views/WordView.vue'
import WordDetailView from '@/views/WordDetailView.vue'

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
    },
    {
      path: '/poems/:id',
      name: 'poem-detail',
      component: PoemDetailView
    },
    {
      path: '/poets',
      name: 'poets',
      component: PoetView
    },
    {
      path: '/poets/:id',
      name: 'poet-detail',
      component: PoetDetailView
    },
    {
      path: '/landscapes',
      name: 'landscapes',
      component: LandscapeView
    },
    {
      path: '/landscapes/:id',
      name: 'landscape-detail',
      component: LandscapeDetailView
    },
    {
      path: '/classics',
      name: 'classics',
      component: ClassicsView
    },
    {
      path: '/classics/:id',
      name: 'classics-detail',
      component: ClassicsDetailView
    },
    {
      path: '/quotes',
      name: 'quotes',
      component: QuotesView
    },
    {
      path: '/words',
      name: 'words',
      component: WordView
    },
    {
      path: '/words/:id',
      name: 'word-detail',
      component: WordDetailView
    },
    {
      path: '/user-center',
      name: 'user-center',
      component: UserCenterView
    },
    {
      path: '/about',
      name: 'about',
      component: AboutView
    },
    {
      path: '/contribute',
      name: 'contribute',
      component: ContentUploadView
    }
  ],
  scrollBehavior(to, from, savedPosition) {
    if (savedPosition) return savedPosition
    // 在同一路径内仅修改 query（例如筛选）时，保持当前位置，不强制跳到顶部
    if (to.path === from.path) return false
    return { top: 0 }
  }
})

export default router
