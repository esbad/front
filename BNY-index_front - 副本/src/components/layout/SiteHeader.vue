<script setup>
import { computed } from 'vue'
import { useLocaleStore } from '@/stores/locale'
import { useUserStore } from '@/stores/user.js'
import { useRouter } from 'vue-router'

const { locale, langLabel, toggleLocale } = useLocaleStore()
const userStore = useUserStore()
const router = useRouter()
const emit = defineEmits(['open-login'])

const defaultAvatar = 'https://example.com/avatar.jpg'

const displayName = computed(() => {
  const info = userStore.userInfo || {}
  return info.username || info.name || info.email || '用户'
})

const goUserCenter = () => {
  if (!userStore.isLoggedIn) {
    emit('open-login')
    return
  }
  router.push({ name: 'user-center' })
}
</script>

<template>
  <header class="site-header">
    <div class="container header-inner">
      <RouterLink to="/" class="logo-link group">
        <div class="logo-text-group">
          <span class="logo-main-text">北宫</span>
          <span class="logo-main-text -mt-1">南苑</span>
        </div>
        <div class="logo-sub-group">
          <template v-if="locale === 'zh'">
            <span class="logo-sub-text">浙东文化</span>
            <span class="logo-sub-text">研究工作室</span>
          </template>
          <template v-else>
            <span class="logo-sub-text">Zhedong Culture</span>
            <span class="logo-sub-text">Research Studio</span>
          </template>
          <span class="logo-en-text">North Palace South Garden</span>
        </div>
      </RouterLink>

      <div class="utility-links">
        <div class="links-group" :class="{ 'links-zh': locale === 'zh' }">
          <template v-if="locale === 'zh'">
            <a href="#">学生</a>
            <a href="#">教师</a>
            <a href="#">学院</a>
            <a href="#">公众号</a>
            <template v-if="!userStore.isLoggedIn">
              <span
                @click="$emit('open-login')"
                class="cursor-pointer"
              >
                登录
              </span>
            </template>
            <template v-else>
              <div class="avatar-wrapper" :title="`欢迎，${displayName}`" @click="goUserCenter">
                <img :src="userStore.userInfo?.avatar || defaultAvatar" alt="avatar" />
              </div>
            </template>
          </template>
          <template v-else>
            <a href="#">Students</a>
            <a href="#">Faculty</a>
            <a href="#">Schools</a>
            <a href="#">WeChat</a>
            <template v-if="!userStore.isLoggedIn">
              <span
                @click="$emit('open-login')"
                class="cursor-pointer"
              >
                Login
              </span>
            </template>
            <template v-else>
              <div class="avatar-wrapper" :title="`Welcome, ${displayName}`" @click="goUserCenter">
                <img :src="userStore.userInfo?.avatar || defaultAvatar" alt="avatar" />
              </div>
            </template>
          </template>
        </div>

        <button @click="toggleLocale" class="lang-btn">
          <!-- <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 5h12M9 3v2m1.048 9.5A18.022 18.022 0 016.412 9m6.088 9h7M11 21l5-10 5 10M12.751 5C11.783 10.77 8.07 15.61 3 18.129"></path></svg> -->
          <span>{{ langLabel }}</span>
        </button>
      </div>
    </div>
  </header>
</template>

<style scoped>
.site-header {
  background-color: var(--stanford-red);
  color: var(--white);
  box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1);
  position: relative;
  z-index: 50;
}

.site-header .container {
  max-width: var(--container-width);
  width: 100%;
  padding-left: clamp(0.5rem, 0.5vw, 2.5rem);
  padding-right: clamp(0.5rem, 0.5vw, 2.5rem);
}

.header-inner {
  display: flex;
  flex-direction: column;
  justify-content: space-between;
  align-items: center;
  height: var(--header-height-mobile);
  gap: 0.5rem;
}

.logo-link {
  display: flex;
  align-items: center;
  height: 100%;
}

.logo-text-group {
  display: flex;
  flex-direction: column;
  justify-content: center;
  line-height: 1;
  border-right: 1px solid rgba(255, 255, 255, 0.4);
  padding-right: 0.75rem;
  margin-right: 0.75rem;
}

.logo-main-text {
  font-family: var(--font-serif);
  font-weight: 900;
  font-size: 1.25rem;
  letter-spacing: -0.05em;
  transform: scaleY(1.1);
}

.-mt-1 { margin-top: -0.25rem; }

.logo-sub-group {
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.logo-sub-text {
  font-size: 0.625rem;
  font-weight: 700;
  text-transform: uppercase;
  line-height: 1.1;
  letter-spacing: 0.05em;
}

.logo-en-text {
  display: none;
  font-size: 8px;
  font-weight: 300;
  opacity: 0.8;
  margin-top: 2px;
}

.utility-links {
  display: flex;
  align-items: center;
  font-size: 1.2rem;
  font-weight: 500;
  opacity: 0.95;
}

.links-group {
  display: flex;
  gap: 0.5rem;
  height: 100%;
  align-items: center;
}

.links-group a,
.links-group span {
  position: relative;
  display: flex;
  align-items: center;
  height: 100%;
  padding: 0 0.7rem;
  border-radius: 4px;
  transition: color 0.25s ease;
}

.links-group a::after,
.links-group span::after {
  content: '';
  position: absolute;
  left: 50%;
  top: -1rem;
  width: 0;
  height: 3px;
  background: var(--white);
  transition: width 0.25s ease, left 0.25s ease;
}

.links-group a:hover,
.links-group span:hover {
  color: white;
}

.links-group a:hover::after,
.links-group span:hover::after {
  width: 100%;
  left: 0;
}

.avatar-wrapper {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  overflow: hidden;
  border: 2px solid rgba(255, 255, 255, 0.7);
  cursor: pointer;
}

.avatar-wrapper img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  display: block;
}

.lang-btn {
  display: flex;
  align-items: center;
  gap: 0.25rem;
  margin-left: 0.75rem;
  padding: 0.125rem 0.5rem;
  border: 1px solid rgba(255, 255, 255, 0.3);
  border-radius: 0.25rem;
  font-size: 0.6rem;
  text-transform: uppercase;
  color: white;
  transition: background-color 0.2s;
}

.lang-btn:hover {
  background-color: rgba(255, 255, 255, 0.1);
}

@media (min-width: 768px) {
  .header-inner {
    flex-direction: row;
    height: var(--header-height-desktop);
    gap: 0;
  }

  .logo-main-text { font-size: 1.5rem; }
  .logo-sub-text { font-size: 0.85rem; }
  .logo-en-text { display: block; }

  .utility-links { font-size: 0.875rem; }
  .links-group { gap: 1.25rem; }
  .lang-btn { font-size: 0.75rem; }
}
</style>
