import { createRouter, createWebHistory } from 'vue-router'

import HomeView from '@/views/HomeView.vue'
import LibraryHome from '@/views/library/LibraryHome.vue'
import PoemView from '@/views/library/PoemView.vue'
import PoemDetailView from '@/views/library/PoemDetailView.vue'
import PoetView from '@/views/library/PoetView.vue'
import PoetDetailView from '@/views/library/PoetDetailView.vue'
import LandscapeView from '@/views/library/LandscapeView.vue'
import LandscapeDetailView from '@/views/library/LandscapeDetailView.vue'
import ClassicsView from '@/views/library/ClassicsView.vue'
import QuotesView from '@/views/library/QuotesView.vue'
import ClassicsDetailView from '@/views/library/ClassicsDetailView.vue'
import AboutView from '@/views/AboutView.vue'
import UserCenterView from '@/views/UserCenterView.vue'
import ContentUploadView from '@/views/ContentUploadView.vue'
import WordView from '@/views/library/WordView.vue'
import WordDetailView from '@/views/library/WordDetailView.vue'
import ModelLibraryView from '@/views/models/ModelLibraryView.vue'
import ProjectArchiveView from '@/views/projects/ProjectArchiveView.vue'
import ProjectCreateView from '@/views/projects/ProjectCreateView.vue'
import NewsView from '@/views/news/NewsView.vue'
import NewsEditor from '@/views/news/NewsEditor.vue'
import NewsDetailView from '@/views/news/NewsDetailView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView
    },
    {
      path: '/library',
      name: 'library-home',
      component: LibraryHome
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
      path: '/models',
      name: 'models',
      component: ModelLibraryView
    },
    {
      path: '/news/editor',
      name: 'news-editor',
      component: NewsEditor
    },
    {
      path: '/news/:id',
      name: 'news-detail',
      component: NewsDetailView
    },
    {
      path: '/news',
      name: 'news',
      component: NewsView
    },
    {
      path: '/projects/create',
      name: 'projects-create',
      component: ProjectCreateView
    },
    {
      path: '/projects',
      name: 'projects',
      component: ProjectArchiveView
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
  scrollBehavior() {
    return { top: 0 }
  }
})

export default router
