<script setup>
import { ref } from 'vue'
import SiteHeader from './components/layout/SiteHeader.vue'
import SiteNav from './components/layout/SiteNav.vue'
import SiteFooter from './components/layout/SiteFooter.vue'
import HomeView from './views/HomeView.vue'
import LoginModal from './components/auth/LoginModal.vue'
import { useLocaleStore } from '@/stores/locale'

const { locale } = useLocaleStore()
const showLogin = ref(false) // ????????/??
</script>

<template>
  <div class="app-container">
    <!--  主体组件 -->
        <!-- 顶部红色 Header -->
        <SiteHeader @open-login="showLogin = true" />
        <!--3. 监听登录事件，打开弹窗-->
        
        <!-- 导航栏 -->
        <SiteNav />

        <!-- 主页内容 -->
        <HomeView />

        <!-- 底部页脚 -->
        <SiteFooter />

    <!-- 放置弹窗组件 -->
    <!-- 传入 show 状态，并监听 close 事件来关闭它 -->
    <LoginModal 
      :show="showLogin" 
      @close="showLogin = false"
      :lang="locale" 
    />
    <!-- :lang="locale" 可以改成动态绑定，如果你想联动 Header 的语言切换 -->
  </div>
</template>

<style>
/* 这里不需要写样式，因为在 main.css 里已经写了全局样式 */
</style>