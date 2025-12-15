<template>
  <section class="classics-banner">
    <div class="classics-banner__overlay"></div>
    <div class="classics-banner__content">
      <p class="classics-banner__eyebrow">Classics & Archives</p>
      <h1 class="classics-banner__title">古今典籍</h1>
      <p class="classics-banner__lead">
        我们对《全唐诗》等传世典籍进行数字化重构，也收录了浙东文化的现代研究成果。
      </p>
    </div>
  </section>
</template>

<style scoped>
.classics-banner {
  position: relative;
  padding: 4.5rem 1.5rem 5.5rem;
  color: white;
  overflow: hidden;
  background-image: url('https://images.unsplash.com/photo-1507842217121-ad5864104f10?q=80&w=2070&auto=format&fit=crop');
  background-size: cover;
  background-position: center;
}

.classics-banner__overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(90deg, rgba(46, 45, 41, 0.95), rgba(46, 45, 41, 0.8), rgba(140, 21, 21, 0.4));
}

.classics-banner__content {
  position: relative;
  max-width: 1120px;
  margin: 0 auto;
  z-index: 1;
}

.classics-banner__eyebrow {
  color: var(--sand);
  text-transform: uppercase;
  letter-spacing: 0.15em;
  font-weight: 700;
  font-size: 0.8rem;
  margin-bottom: 0.75rem;
  display: inline-flex;
  align-items: center;
  gap: 0.4rem;
}

.classics-banner__title {
  font-family: var(--font-serif);
  font-size: 2.6rem;
  font-weight: 800;
  margin-bottom: 1rem;
  line-height: 1.2;
  text-shadow: 0 4px 10px rgba(0, 0, 0, 0.25);
}

.classics-banner__lead {
  max-width: 44rem;
  font-size: 1.05rem;
  line-height: 1.7;
  color: rgba(255, 255, 255, 0.9);
}

@media (min-width: 768px) {
  .classics-banner {
    padding: 5.5rem 2rem 6rem;
  }

  .classics-banner__title {
    font-size: 3.2rem;
  }

  .classics-banner__lead {
    font-size: 1.1rem;
  }
}
</style>
