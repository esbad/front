<script setup>
import { RouterLink } from 'vue-router'
</script>

<template>
  <div class="library-page">
    <header class="hero">
      <div class="hero-overlay"></div>
      <div class="hero-inner container">
        <div class="hero-brand">
          <h1>浙东唐诗之路 <span class="dot">·</span> 数字文献库</h1>
          <p>
            收录 <strong>48,931</strong> 首诗文，关联 <strong>2,500+</strong> 位诗人与
            <strong>180+</strong> 处地理坐标。
          </p>
          <div class="hero-actions">
            <select aria-label="搜索范围">
              <option>全部内容</option>
              <option>诗文标题</option>
              <option>诗人姓名</option>
              <option>名句内容</option>
            </select>
            <input type="text" placeholder="请输入关键词，如：梦游天姥、李白、剡溪..." />
            <button class="btn-primary">
              <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path stroke-linecap="round" stroke-linejoin="round" d="M21 21l-6-6m2-5a7 7 0 1 1-14 0 7 7 0 0 1 14 0z" />
              </svg>
              检索
            </button>
          </div>
        </div>
      </div>
    </header>

    <nav class="subnav">
      <div class="container subnav-inner">
        <span class="subnav-label">诗文数据库</span>
        <div class="subnav-links">
          <RouterLink to="/poems" class="subnav-link">诗文检索</RouterLink>
          <RouterLink to="/poets" class="subnav-link">诗人图谱</RouterLink>
          <RouterLink to="/quotes" class="subnav-link">名句摘录</RouterLink>
          <RouterLink to="/words" class="subnav-link">字词解析</RouterLink>
          <RouterLink to="/landscapes" class="subnav-link">风景名胜</RouterLink>
          <RouterLink to="/classics" class="subnav-link">古今典籍</RouterLink>
        </div>
      </div>
    </nav>

    <main class="content">
      <section class="section container">
        <div class="grid two-cols">
          <div class="card">
            <div class="section-head">
              <div class="marker"></div>
              <h2>每日诗文</h2>
              <RouterLink to="/poems" class="more">浏览全部 →</RouterLink>
            </div>
            <div class="card-body featured">
              <div class="poem-preview">
                <div class="vertical-text">
                  <p>海客谈瀛洲，烟涛微茫信难求。</p>
                  <p>越人语天姥，云霞明灭或可睹。</p>
                  <p>天姥连天向天横，势拔五岳掩赤城。</p>
                  <p>……</p>
                </div>
              </div>
              <div class="poem-info">
                <span class="eyebrow">Featured Poem</span>
                <h3>梦游天姥吟留别</h3>
                <p class="meta">唐 · 李白 · 七言古诗</p>
                <p class="summary">
                  此诗作于李白出翰林之后，通过梦游天姥山的奇幻描写，寄托了诗人对自由生活的向往。
                </p>
                <RouterLink to="/poems/1" class="btn-dark">阅读全文</RouterLink>
              </div>
            </div>
          </div>

          <div class="card">
            <div class="section-head">
              <h2>诗人聚焦</h2>
              <RouterLink to="/poets" class="more">图谱 →</RouterLink>
            </div>
            <div class="poet-focus">
              <div class="poet-hero">
                <div class="poet-hero-overlay"></div>
                <div class="poet-hero-text">
                  <h3>孟浩然</h3>
                  <p class="years">(689–740)</p>
                </div>
              </div>
              <p class="poet-desc">盛唐山水田园诗派代表，一生多次往来于浙东。</p>
              <div class="poet-stats">
                <div><div class="stat-value">268</div><div class="stat-label">诗文</div></div>
                <div><div class="stat-value">12</div><div class="stat-label">足迹</div></div>
              </div>
            </div>
          </div>
        </div>
      </section>

      <section class="section container">
        <div class="section-head">
          <div class="marker"></div>
          <h2>行迹 · 风景名胜</h2>
          <RouterLink to="/landscapes" class="more">查看地图 →</RouterLink>
        </div>
        <div class="grid three-cols">
          <div class="spot-card">
            <div class="spot-bg spot-1"></div>
            <div class="spot-info">
              <span class="pill">绍兴 · 新昌</span>
              <h3>天姥山</h3>
              <p>李白《梦游天姥吟留别》所吟咏之地，唐诗之路的精华所在。</p>
            </div>
          </div>
          <div class="spot-card">
            <div class="spot-bg spot-2"></div>
            <div class="spot-info">
              <span class="pill">绍兴 · 嵊州</span>
              <h3>剡溪</h3>
              <p>晋唐名士隐逸之地，山水清绝，诗韵流长。</p>
            </div>
          </div>
          <div class="spot-card">
            <div class="spot-bg spot-3"></div>
            <div class="spot-info">
              <span class="pill">绍兴 · 兰亭</span>
              <h3>兰亭</h3>
              <p>书法圣地，王羲之曲水流觞处，文人雅集之所。</p>
            </div>
          </div>
        </div>
      </section>

      <section class="section container">
        <div class="grid two-col-split">
          <div class="card">
            <div class="section-head">
              <h2>文辞推荐</h2>
              <RouterLink to="/words" class="more">字词解析 →</RouterLink>
            </div>

            <div class="word-feature">
              <div class="word-title-block">
                <div class="word-heading">
                  <h3>明月</h3>
                  <span class="pinyin">míng yuè</span>
                  <span class="word-tag">自然意象</span>
                </div>
                <div class="word-stats">
                  <div>
                    <div class="stat-label">全库频次</div>
                    <div class="stat-value red">1,204 <span class="stat-unit">次</span></div>
                  </div>
                  <div>
                    <div class="stat-label">主要情感</div>
                    <div class="stat-value">思乡 · 孤寂 · 高洁</div>
                  </div>
                </div>
              </div>

              <p class="word-desc">
                指明亮的月亮。在古诗文中，常作为思乡、怀人、高洁志向的寄托。在浙东唐诗之路中，明月常与“剡溪”、“天姥”并举，象征着诗人对清幽境界的向往。
              </p>
            </div>
          </div>

          <div class="card">
            <div class="section-head">
              <h2>名句摘录</h2>
              <RouterLink to="/quotes" class="more">更多名句 →</RouterLink>
            </div>

            <div class="quote-list">
              <div class="quote-card primary">
                <p class="quote-text">“湖月照我影，送我至剡溪。”</p>
                <div class="quote-meta"><span>梦游天姥吟留别</span><span>李白 · 唐</span></div>
              </div>
              <div class="quote-card">
                <p class="quote-text">“野旷天低树，江清月近人。”</p>
                <div class="quote-meta"><span>宿建德江</span><span>孟浩然 · 唐</span></div>
              </div>
              <div class="quote-card">
                <p class="quote-text">“此行不为鲈鱼鲙，自爱名山入剡中。”</p>
                <div class="quote-meta"><span>秋下荆门</span><span>李白 · 唐</span></div>
              </div>
            </div>
          </div>
        </div>
      </section>
    </main>

    <section class="stats">
      <div class="container">
        <div class="grid four-cols">
          <div class="stat-block">
            <div class="stat-number">48,932</div>
            <div class="stat-caption">收录诗文</div>
          </div>
          <div class="stat-block">
            <div class="stat-number">2,540</div>
            <div class="stat-caption">关联诗人</div>
          </div>
          <div class="stat-block">
            <div class="stat-number">182</div>
            <div class="stat-caption">风景名胜</div>
          </div>
          <div class="stat-block">
            <div class="stat-number">12,000+</div>
            <div class="stat-caption">解析词条</div>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<style scoped>
:root {
  --stanford-red: #8c1515;
  --stanford-black: #2e2d29;
  --stanford-grey: #4d4f53;
  --paper-bg: #f9f9f7;
  --font-serif: 'Source Serif 4', 'Noto Serif SC', serif;
  --font-sans: 'Source Sans 3', 'Noto Sans SC', system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
}

.library-page {
  font-family: var(--font-sans);
  color: var(--stanford-black);
  background: #fff;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 1.25rem;
}

.hero {
  position: relative;
  background: #121212 url('https://images.unsplash.com/photo-1470246973918-29a93221c455?q=80&w=2070&auto=format&fit=crop')
    center/cover no-repeat;
  padding: 4rem 0;
  color: #fff;
  overflow: hidden;
}

.hero-overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, rgba(18, 18, 18, 0.85), rgba(18, 18, 18, 0.65));
}

.hero-inner {
  position: relative;
  z-index: 1;
}

.hero-brand h1 {
  font-family: var(--font-serif);
  font-size: clamp(32px, 4vw, 46px);
  font-weight: 900;
  margin-bottom: 1rem;
}

.hero-brand .dot {
  color: var(--stanford-red);
  font-weight: 700;
}

.hero-brand p {
  color: #e5e7eb;
  font-size: 1rem;
  line-height: 1.6;
  margin-bottom: 1.5rem;
}

.hero-brand strong {
  color: #fff;
}

.hero-actions {
  display: flex;
  gap: 0.75rem;
  align-items: center;
  background: rgba(255, 255, 255, 0.05);
  padding: 0.75rem;
  border-radius: 6px;
  backdrop-filter: blur(6px);
}

.hero-actions select,
.hero-actions input {
  background: rgba(255, 255, 255, 0.1);
  color: #fff;
  border: 1px solid rgba(255, 255, 255, 0.2);
  padding: 0.65rem 0.85rem;
  border-radius: 4px;
  outline: none;
}

.hero-actions input {
  flex: 1;
  min-width: 280px;
}

.hero-actions input::placeholder {
  color: #cbd5e1;
}

.btn-primary {
  display: inline-flex;
  align-items: center;
  gap: 0.35rem;
  background: var(--stanford-red);
  color: #fff;
  border: none;
  border-radius: 4px;
  padding: 0.7rem 1.1rem;
  font-weight: 700;
  cursor: pointer;
  transition: background 0.2s ease;
}

.btn-primary:hover {
  background: #741111;
}

.subnav {
  border-bottom: 1px solid #e5e7eb;
  background: #fff;
  position: sticky;
  top: 0;
  z-index: 10;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04);
}

.subnav-inner {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 64px;
}

.subnav-label {
  font-weight: 800;
  color: var(--stanford-red);
  letter-spacing: 0.08em;
}

.subnav-links {
  display: flex;
  gap: 1rem;
}

.subnav-link {
  color: var(--stanford-black);
  font-weight: 600;
  text-decoration: none;
  padding-bottom: 4px;
  border-bottom: 2px solid transparent;
  transition: color 0.2s ease, border-color 0.2s ease;
}

.subnav-link:hover {
  color: var(--stanford-red);
  border-color: var(--stanford-red);
}

.content {
  background: #fff;
}

.section {
  padding: 2.5rem 0;
}

.grid {
  display: grid;
  gap: 1.5rem;
}

.two-cols {
  grid-template-columns: repeat(2, minmax(0, 1fr));
}

.three-cols {
  grid-template-columns: repeat(3, minmax(0, 1fr));
}

.four-cols {
  grid-template-columns: repeat(4, minmax(0, 1fr));
}

.two-col-split {
  grid-template-columns: repeat(2, minmax(0, 1fr));
}

.card {
  background: #fff;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  padding: 1.25rem;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.section-head {
  display: flex;
  align-items: center;
  gap: 0.75rem;
  margin-bottom: 1rem;
  padding-bottom: 0.5rem;
  border-bottom: 1px solid #e5e7eb;
}

.section-head .marker {
  width: 6px;
  height: 24px;
  background: var(--stanford-red);
}

.section-head h2 {
  font-family: var(--font-serif);
  font-size: 1.2rem;
  font-weight: 800;
  margin: 0;
}

.more {
  margin-left: auto;
  color: var(--stanford-red);
  font-weight: 700;
  font-size: 0.9rem;
  text-decoration: none;
}

.more:hover {
  text-decoration: underline;
}

.card-body.featured {
  display: grid;
  grid-template-columns: 1fr 1.1fr;
  gap: 1.2rem;
}

.poem-preview {
  background: var(--paper-bg);
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  padding: 1rem;
}

.vertical-text {
  writing-mode: vertical-rl;
  text-orientation: mixed;
  letter-spacing: 0.18em;
  font-family: var(--font-serif);
  line-height: 1.6;
}

.poem-info .eyebrow {
  color: var(--stanford-red);
  font-size: 0.75rem;
  letter-spacing: 0.08em;
  text-transform: uppercase;
}

.poem-info h3 {
  margin: 0.3rem 0;
  font-family: var(--font-serif);
  font-size: 1.6rem;
}

.poem-info .meta {
  color: #6b7280;
  margin-bottom: 0.75rem;
}

.summary {
  color: #4b5563;
  line-height: 1.6;
  margin-bottom: 1rem;
}

.btn-dark {
  display: inline-flex;
  padding: 0.55rem 0.95rem;
  background: var(--stanford-black);
  color: #fff;
  text-decoration: none;
  font-weight: 700;
  border-radius: 4px;
}

.poet-focus {
  background: #0f172a;
  color: #fff;
  border-radius: 6px;
  overflow: hidden;
  position: relative;
}

.poet-hero {
  position: relative;
  height: 180px;
  background: url('https://images.unsplash.com/photo-1526487222108-7a56133df716?q=80&w=1887&auto=format&fit=crop')
    center/cover no-repeat;
}

.poet-hero-overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, rgba(0, 0, 0, 0.1), rgba(0, 0, 0, 0.65));
}

.poet-hero-text {
  position: absolute;
  bottom: 12px;
  left: 14px;
}

.poet-hero-text h3 {
  margin: 0;
  font-family: var(--font-serif);
  font-size: 1.4rem;
  color: #fff;
}

.poet-hero-text .years {
  margin: 0;
  color: #e5e7eb;
}

.poet-desc {
  margin: 0.85rem 1rem 0.5rem;
  color: #e5e7eb;
}

.poet-stats {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 1rem;
  padding: 0.75rem 1rem 1.1rem;
}

.stat-value {
  font-size: 1.3rem;
  font-weight: 800;
}

.stat-label {
  color: #9ca3af;
  font-size: 0.85rem;
}

.spot-card {
  position: relative;
  border-radius: 6px;
  overflow: hidden;
  min-height: 240px;
  color: #fff;
}

.spot-bg {
  position: absolute;
  inset: 0;
  background-size: cover;
  background-position: center;
  transition: transform 0.4s ease;
}

.spot-card:hover .spot-bg {
  transform: scale(1.05);
}

.spot-1 {
  background-image: url('https://images.unsplash.com/photo-1541417904950-b855846fe074?q=80&w=1887&auto=format&fit=crop');
}
.spot-2 {
  background-image: url('https://images.unsplash.com/photo-1523537443698-5c1c6c1cda4f?q=80&w=1887&auto=format&fit=crop');
}
.spot-3 {
  background-image: url('https://images.unsplash.com/photo-1545048702-3a88030f60e5?q=80&w=1887&auto=format&fit=crop');
}

.spot-info {
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, rgba(0, 0, 0, 0.68), transparent 40%, rgba(0, 0, 0, 0.85));
  padding: 1rem;
  display: flex;
  flex-direction: column;
  justify-content: flex-end;
  gap: 0.3rem;
}

.pill {
  align-self: flex-start;
  background: rgba(255, 255, 255, 0.12);
  border: 1px solid rgba(255, 255, 255, 0.2);
  border-radius: 999px;
  padding: 0.25rem 0.65rem;
  font-weight: 700;
  font-size: 0.8rem;
}

.spot-info h3 {
  font-family: var(--font-serif);
  margin: 0;
  font-size: 1.4rem;
}

.spot-info p {
  margin: 0;
  color: #e5e7eb;
  line-height: 1.5;
}

.word-feature {
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  padding: 1.1rem;
  background: #fff;
}

.word-title-block {
  display: flex;
  flex-direction: column;
  gap: 0.6rem;
  margin-bottom: 0.5rem;
}

.word-heading {
  display: flex;
  align-items: center;
  gap: 0.75rem;
}

.word-heading h3 {
  font-family: var(--font-serif);
  font-size: 2.2rem;
  margin: 0;
}

.pinyin {
  color: #9ca3af;
  font-size: 1rem;
}

.word-tag {
  margin-left: auto;
  background: #fef2f2;
  color: var(--stanford-red);
  border: 1px solid #fecaca;
  padding: 0.25rem 0.6rem;
  border-radius: 999px;
  font-size: 0.85rem;
  font-weight: 700;
}

.word-stats {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 0.8rem;
  margin-bottom: 0.75rem;
}

.stat-unit {
  font-size: 0.8rem;
  color: #9ca3af;
  font-weight: 500;
}

.stat-value.red {
  color: var(--stanford-red);
}

.word-desc {
  color: #4b5563;
  line-height: 1.7;
  font-size: 0.98rem;
}

.quote-list {
  display: flex;
  flex-direction: column;
  gap: 0.75rem;
}

.quote-card {
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  padding: 0.9rem;
  background: #fff;
  transition: box-shadow 0.2s ease, border-color 0.2s ease;
}
.quote-card.primary {
  border-left: 4px solid var(--stanford-red);
}
.quote-card:hover {
  border-color: var(--stanford-red);
  box-shadow: 0 10px 18px -14px rgba(0, 0, 0, 0.18);
}

.quote-text {
  font-family: var(--font-serif);
  font-size: 1.05rem;
  color: var(--stanford-black);
  margin-bottom: 0.5rem;
}

.quote-meta {
  display: flex;
  justify-content: space-between;
  color: #6b7280;
  font-size: 0.85rem;
}

.stats {
  background: #f9fafb;
  border-top: 1px solid #e5e7eb;
  border-bottom: 1px solid #e5e7eb;
  padding: 2.5rem 0;
}

.stat-block {
  text-align: center;
}

.stat-number {
  font-family: var(--font-serif);
  font-size: 2.2rem;
  font-weight: 900;
  color: var(--stanford-black);
  margin-bottom: 0.25rem;
}

.stat-caption {
  font-size: 0.75rem;
  letter-spacing: 0.08em;
  color: #9ca3af;
  text-transform: uppercase;
}

@media (max-width: 1024px) {
  .two-cols { grid-template-columns: 1fr; }
  .three-cols { grid-template-columns: repeat(2, minmax(0, 1fr)); }
  .featured { grid-template-columns: 1fr; }
  .two-col-split { grid-template-columns: 1fr; }
}

@media (max-width: 768px) {
  .three-cols { grid-template-columns: 1fr; }
  .four-cols { grid-template-columns: repeat(2, minmax(0, 1fr)); }
  .hero-actions { flex-direction: column; align-items: stretch; }
  .hero-actions input { width: 100%; }
  .subnav-inner { flex-direction: column; align-items: flex-start; height: auto; padding: 0.75rem 0; }
  .subnav-links { width: 100%; gap: 0.75rem; flex-wrap: wrap; }
}
</style>
