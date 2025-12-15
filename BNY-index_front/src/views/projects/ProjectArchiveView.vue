<script setup>
import { RouterLink } from 'vue-router'
</script>

<template>
  <main class="module-page">
    <section class="module-hero">
      <div class="container">
        <p class="eyebrow">Archive</p>
        <h1>往届项目库</h1>
        <p class="lead">
          汇总历届课题、展览与共创项目，沉淀方法论、数据资产与优秀成果，便于检索与复用。
        </p>
        <div class="cta-row">
          <button class="btn-primary" type="button">整理中</button>
          <RouterLink to="/" class="link-ghost">返回首页</RouterLink>
        </div>
      </div>
    </section>

    <section class="module-body">
      <div class="container panel">
        <h2>即将开放的栏目</h2>
        <ul class="list">
          <li>年度项目总览（摘要、时间线、参与人员、成果链接）</li>
          <li>数据与素材下载（图片、音视频、矢量、模型）</li>
          <li>方法与工具沉淀（流程、模板、脚本、数据规范）</li>
        </ul>
        <p class="note">如需历史资料，请联系管理员或前往管理后台。</p>
      </div>
    </section>
  </main>
</template>

<style scoped>
.module-page {
  background: #f8fafc;
  color: #1f2937;
  min-height: 60vh;
}

.container {
  max-width: 1100px;
  margin: 0 auto;
  padding: 0 1.25rem;
}

.module-hero {
  background: linear-gradient(135deg, #8c1515, #b4232a);
  color: #fff;
  padding: 4rem 0 3rem;
}

.eyebrow {
  text-transform: uppercase;
  letter-spacing: 0.12em;
  color: #fed7d7;
  font-weight: 700;
  margin-bottom: 0.75rem;
}

.module-hero h1 {
  font-size: clamp(32px, 5vw, 46px);
  margin: 0 0 0.75rem;
}

.lead {
  color: #ffe4e6;
  max-width: 640px;
  line-height: 1.7;
  margin-bottom: 1.2rem;
}

.cta-row {
  display: flex;
  gap: 1rem;
  align-items: center;
}

.btn-primary {
  display: inline-flex;
  align-items: center;
  padding: 0.85rem 1.25rem;
  border-radius: 8px;
  border: none;
  background: rgba(255, 255, 255, 0.12);
  color: #fff;
  font-weight: 700;
  cursor: not-allowed;
}

.link-ghost {
  color: #ffe4e6;
  font-weight: 700;
}

.module-body {
  padding: 2.5rem 0 3.5rem;
}

.panel {
  background: #fff;
  border: 1px solid #e5e7eb;
  border-radius: 10px;
  padding: 1.75rem;
  box-shadow: 0 10px 25px -20px rgba(0, 0, 0, 0.35);
}

.panel h2 {
  margin-top: 0;
  margin-bottom: 0.75rem;
  font-size: 1.35rem;
}

.list {
  margin: 0.5rem 0 1rem;
  padding-left: 1.1rem;
  color: #374151;
  line-height: 1.6;
  list-style: disc;
}

.note {
  margin: 0;
  color: #4b5563;
}

@media (max-width: 768px) {
  .cta-row { flex-direction: column; align-items: flex-start; }
}
</style>
