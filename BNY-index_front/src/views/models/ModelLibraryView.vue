<script setup>
import { RouterLink } from 'vue-router'
</script>

<template>
  <main class="module-page">
    <section class="module-hero">
      <div class="container">
        <p class="eyebrow">Digital Assets</p>
        <h1>三维模型库</h1>
        <p class="lead">
          汇聚北宫南苑相关的地景、文物与空间三维资产，支持教学、研究与沉浸式展示。
        </p>
        <div class="cta-row">
          <button class="btn-primary" type="button">即将上线</button>
          <RouterLink to="/" class="link-ghost">返回首页</RouterLink>
        </div>
      </div>
    </section>

    <section class="module-body">
      <div class="container panel">
        <h2>正在筹备</h2>
        <p>我们正在梳理模型清单、文件标准与元数据规范，后续将按专题开放浏览与下载。</p>
        <ul class="list">
          <li>地形地貌与风景名胜的数字化模型</li>
          <li>文物、碑刻、建筑构件的高精度扫描</li>
          <li>教学/展陈可用的标准化导出（GLB/FBX/OBJ）</li>
        </ul>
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
  background: linear-gradient(135deg, #0f172a, #1e293b);
  color: #fff;
  padding: 4rem 0 3rem;
}

.eyebrow {
  text-transform: uppercase;
  letter-spacing: 0.12em;
  color: #94a3b8;
  font-weight: 700;
  margin-bottom: 0.75rem;
}

.module-hero h1 {
  font-size: clamp(32px, 5vw, 46px);
  margin: 0 0 0.75rem;
}

.lead {
  color: #e2e8f0;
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
  background: #8c1515;
  color: #fff;
  font-weight: 700;
  cursor: not-allowed;
  opacity: 0.9;
}

.link-ghost {
  color: #cbd5e1;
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
  box-shadow: 0 10px 25px -20px rgba(15, 23, 42, 0.6);
}

.panel h2 {
  margin-top: 0;
  margin-bottom: 0.75rem;
  font-size: 1.35rem;
}

.panel p {
  margin-bottom: 0.85rem;
  color: #4b5563;
  line-height: 1.6;
}

.list {
  margin: 0.5rem 0 0;
  padding-left: 1.1rem;
  color: #374151;
  line-height: 1.6;
  list-style: disc;
}

@media (max-width: 768px) {
  .cta-row { flex-direction: column; align-items: flex-start; }
}
</style>
