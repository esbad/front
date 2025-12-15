<template>
  <section class="poet-banner">
    <div class="poet-banner__overlay"></div>
    <div class="poet-banner__content">
      <p class="poet-banner__eyebrow">The Great Poets</p>
      <h1 class="poet-banner__title">大唐诗人</h1>
      <p class="poet-banner__lead">
        四百余位诗人踏歌而来，在浙东山水间留下了他们的足迹与千古名篇。从李白的狂放，到杜甫的沉郁，在此寻访他们的背影。
      </p>
    </div>
  </section>
</template>

<style scoped>
.poet-banner {
  position: relative;
  padding: 4.5rem 1.5rem 5.5rem;
  color: white;
  overflow: hidden;
  background-image: url('https://images.unsplash.com/photo-1516961642265-531546e84af2?q=80&w=2070&auto=format&fit=crop');
  background-size: cover;
  background-position: center;
}

.poet-banner__overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(90deg, rgba(46, 45, 41, 0.88), rgba(46, 45, 41, 0.6), rgba(140, 21, 21, 0.8));
}

.poet-banner__content {
  position: relative;
  max-width: 1120px;
  margin: 0 auto;
  z-index: 1;
}

.poet-banner__eyebrow {
  color: var(--sand);
  text-transform: uppercase;
  letter-spacing: 0.15em;
  font-weight: 700;
  font-size: 0.8rem;
  margin-bottom: 0.75rem;
}

.poet-banner__title {
  font-family: var(--font-serif);
  font-size: 2.5rem;
  font-weight: 800;
  margin-bottom: 1rem;
  line-height: 1.2;
  text-shadow: 0 4px 10px rgba(0, 0, 0, 0.25);
}

.poet-banner__lead {
  max-width: 44rem;
  font-size: 1.05rem;
  line-height: 1.7;
  color: rgba(255, 255, 255, 0.9);
}

@media (min-width: 768px) {
  .poet-banner {
    padding: 5.5rem 2rem 6rem;
  }

  .poet-banner__title {
    font-size: 3.25rem;
  }

  .poet-banner__lead {
    font-size: 1.1rem;
  }
}
</style>
