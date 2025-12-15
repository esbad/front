<template>
  <section class="poem-banner">
    <div class="poem-banner__overlay"></div>
    <div class="poem-banner__content">
      <p class="poem-banner__eyebrow">Digital Library</p>
      <h1 class="poem-banner__title">诗文典藏</h1>
      <p class="poem-banner__lead">
        收录两千余首浙东唐诗之路相关诗作，以数字化的形式重现千年前的山水诗情与人文风貌。
      </p>
    </div>
  </section>
</template>

<style scoped>
.poem-banner {
  position: relative;
  padding: 4.5rem 1.5rem 5.5rem;
  color: white;
  overflow: hidden;
  background-image: url('https://images.unsplash.com/photo-1519681393784-d120267933ba?q=80&w=2070&auto=format&fit=crop');
  background-size: cover;
  background-position: center;
}

.poem-banner__overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(90deg, rgba(140, 21, 21, 0.92), rgba(46, 45, 41, 0.88));
}

.poem-banner__content {
  position: relative;
  max-width: 1120px;
  margin: 0 auto;
  z-index: 1;
}

.poem-banner__eyebrow {
  color: var(--sand);
  text-transform: uppercase;
  letter-spacing: 0.15em;
  font-weight: 700;
  font-size: 0.8rem;
  margin-bottom: 0.75rem;
}

.poem-banner__title {
  font-family: var(--font-serif);
  font-size: 2.5rem;
  font-weight: 800;
  margin-bottom: 1rem;
  line-height: 1.2;
  text-shadow: 0 4px 10px rgba(0, 0, 0, 0.25);
}

.poem-banner__lead {
  max-width: 40rem;
  font-size: 1.05rem;
  line-height: 1.7;
  color: rgba(255, 255, 255, 0.9);
}

@media (min-width: 768px) {
  .poem-banner {
    padding: 5.5rem 2rem 6rem;
  }

  .poem-banner__title {
    font-size: 3.25rem;
  }

  .poem-banner__lead {
    font-size: 1.1rem;
  }
}
</style>
