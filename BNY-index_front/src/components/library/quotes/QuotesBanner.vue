<template>
  <section class="quotes-banner">
    <div class="quotes-banner__overlay"></div>
    <div class="quotes-banner__content">
      <h1 class="quotes-banner__title">名句典藏</h1>
      <p class="quotes-banner__subtitle">Selected Quotes & Wisdom</p>
      <div class="quotes-banner__line"></div>
    </div>
  </section>
</template>

<style scoped>
.quotes-banner {
  position: relative;
  padding: 4.5rem 1.5rem 5.5rem;
  color: white;
  overflow: hidden;
  background-image: url('https://images.unsplash.com/photo-1515096788709-a3cf4ce0a4a6?q=80&w=1975&auto=format&fit=crop');
  background-size: cover;
  background-position: center;
}

.quotes-banner__overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(0deg, rgba(0, 0, 0, 0.75), rgba(0, 0, 0, 0.35));
}

.quotes-banner__content {
  position: relative;
  max-width: 1120px;
  margin: 0 auto;
  z-index: 1;
  text-align: center;
}

.quotes-banner__title {
  font-family: "Ma Shan Zheng", cursive;
  font-size: 3.5rem;
  margin-bottom: 0.75rem;
  text-shadow: 0 4px 10px rgba(0, 0, 0, 0.3);
}

.quotes-banner__subtitle {
  font-family: var(--font-serif);
  font-size: 1.2rem;
  letter-spacing: 0.16em;
  text-transform: uppercase;
  color: #e5e7eb;
}

.quotes-banner__line {
  width: 48px;
  height: 4px;
  background: var(--stanford-red);
  margin: 1.25rem auto 0;
}

@media (min-width: 768px) {
  .quotes-banner {
    padding: 5.5rem 2rem 6rem;
  }
  .quotes-banner__title { font-size: 4.25rem; }
  .quotes-banner__subtitle { font-size: 1.3rem; }
}
</style>
