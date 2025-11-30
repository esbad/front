<script setup>
// 1. 引入我们写好的组件（就像准备好积木块）
// import SiteHeader from './components/layout/SiteHeader.vue'
// import SiteNav from './components/layout/SiteNav.vue'
// import SiteFooter from './components/layout/SiteFooter.vue'
import HomeView from './views/HomeView.vue'
</script>

<template>
  <div class="app-container">
    <!-- 2. 拼装组件（把积木搭起来） -->
    a
    <!-- 顶部红色 Header -->
    <!-- <SiteHeader /> -->
    
    <!-- 导航栏 -->
    <!-- <SiteNav /> -->

    <!-- 主页内容 -->
    <HomeView />

    <!-- 底部页脚 -->
    <!-- <SiteFooter /> -->
  </div>
</template>

<style>
/* 这里不需要写样式，因为我们在 main.css 里已经写了全局样式 */
</style>