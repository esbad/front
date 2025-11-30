<script setup>
// 1. 引入我们分拆好的两个"首页独有"的组件
import HeroSlider from '../components/home/HeroSlider.vue'
// import ContentSection from '../components/home/ContentSection.vue'
</script>

<template>
  <main>
    <!-- 2. 放置轮播图组件 -->
    <HeroSlider />

    <!-- 3. 放置文章列表组件 -->
    <!-- <ContentSection /> -->
  </main>
</template>