<template>
  <section class="landscape-banner">
    <div class="landscape-banner__overlay"></div>
    <div class="landscape-banner__content">
      <p class="landscape-banner__eyebrow">Scenery & Geography</p>
      <h1 class="landscape-banner__title">浙东胜景</h1>
      <p class="landscape-banner__lead">
        循着唐诗的韵律，重访天姥的云霞与剡溪的清波。每一处山水，都藏着一段千年的吟唱。
      </p>
    </div>
  </section>
</template>

<style scoped>
.landscape-banner {
  position: relative;
  padding: 4.5rem 1.5rem 5.5rem;
  color: white;
  overflow: hidden;
  background-image: url('https://images.unsplash.com/photo-1506744038136-46273834b3fb?q=80&w=2070&auto=format&fit=crop');
  background-size: cover;
  background-position: center;
}

.landscape-banner__overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, rgba(0, 0, 0, 0.45), rgba(0, 0, 0, 0.1), rgba(0, 0, 0, 0.55));
}

.landscape-banner__content {
  position: relative;
  max-width: 1120px;
  margin: 0 auto;
  z-index: 1;
  text-align: left;
}

.landscape-banner__eyebrow {
  color: var(--sand);
  text-transform: uppercase;
  letter-spacing: 0.15em;
  font-weight: 700;
  font-size: 0.8rem;
  margin-bottom: 0.75rem;
}

.landscape-banner__title {
  font-family: var(--font-serif);
  font-size: 2.8rem;
  font-weight: 800;
  margin-bottom: 1rem;
  line-height: 1.2;
  text-shadow: 0 4px 10px rgba(0, 0, 0, 0.25);
}

.landscape-banner__lead {
  max-width: 44rem;
  font-size: 1.05rem;
  line-height: 1.7;
  color: rgba(255, 255, 255, 0.9);
}

@media (min-width: 768px) {
  .landscape-banner {
    padding: 5.5rem 2rem 6rem;
  }

  .landscape-banner__title {
    font-size: 3.3rem;
  }

  .landscape-banner__lead {
    font-size: 1.1rem;
  }
}
</style>
