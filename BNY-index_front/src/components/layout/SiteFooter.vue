<script setup>
import { computed } from 'vue'
import { useLocaleStore } from '@/stores/locale'

const { locale } = useLocaleStore()

const t = computed(() => {
  const zh = locale.value === 'zh'
  return zh
    ? {
        columns: [
          {
            title: '研究领域',
            links: ['浙东唐诗之路', '古迹归档', '浙东文化', '古籍修复']
          },
          {
            title: '资源',
            links: ['数字图书馆', '影像数据库', '学术期刊']
          },
          {
            title: '关于我们',
            links: ['工作室简介', '团队成员', '联系方式']
          },
          {
            title: '关注我们',
            links: ['微信公众号：北宫南苑', 'Weibo', 'Bilibili']
          }
        ],
        location: '中国·浙江',
        legal: ['隐私政策', '版权声明', '无障碍访问']
      }
    : {
        columns: [
          {
            title: 'Research',
            links: ['Tang Poetry Route', 'Heritage Archive', 'Eastern Zhejiang Culture', 'Classics Restoration']
          },
          {
            title: 'Resources',
            links: ['Digital Library', 'Media Database', 'Academic Journals']
          },
          {
            title: 'About',
            links: ['Studio Profile', 'Team', 'Contact']
          },
          {
            title: 'Follow Us',
            links: ['WeChat: BGY Studio', 'Weibo', 'Bilibili']
          }
        ],
        location: 'Zhejiang, China',
        legal: ['Privacy', 'Copyright', 'Accessibility']
      }
})
</script>

<template>
  <footer class="site-footer">
    <div class="container">
      <div class="footer-grid">
        <div class="footer-col" v-for="(col, idx) in t.columns" :key="idx">
          <h3>{{ col.title }}</h3>
          <ul>
            <li v-for="link in col.links" :key="link"><a href="#">{{ link }}</a></li>
          </ul>
        </div>
      </div>

      <div class="footer-bottom">
        <div class="copyright">
          <a href="#" class="brand">北宫南苑 <span>Studio</span></a>
          <p>{{ t.location }}</p>
        </div>
        <div class="legal-links">
          <a v-for="item in t.legal" :key="item" href="#">{{ item }}</a>
        </div>
      </div>
    </div>
  </footer>
</template>

<style scoped>
.site-footer {
  background-color: var(--stanford-black);
  color: var(--white);
  padding-top: 4rem;
  padding-bottom: 2rem;
  border-top: 6px solid var(--stanford-red);
  font-size: 0.875rem;
}

.footer-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 2rem;
  margin-bottom: 3rem;
}

@media (min-width: 768px) {
  .footer-grid {
    grid-template-columns: repeat(4, 1fr);
    gap: 3rem;
  }
}

.footer-col h3 {
  font-family: var(--font-sans);
  font-weight: 700;
  font-size: 1rem;
  margin-bottom: 0.75rem;
  color: #f3f4f6;
}

.footer-col ul li {
  margin-bottom: 0.5rem;
}

.footer-col a {
  color: #9ca3af;
  transition: color 0.2s;
}

.footer-col a:hover {
  color: var(--white);
}

.footer-bottom {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: space-between;
  padding-top: 1.5rem;
  border-top: 1px solid #374151;
  font-size: 0.75rem;
  color: #6b7280;
}

@media (min-width: 768px) {
  .footer-bottom {
    flex-direction: row;
  }
}

.copyright {
  text-align: center;
  margin-bottom: 1rem;
}

@media (min-width: 768px) {
  .copyright {
    text-align: left;
    margin-bottom: 0;
  }
}

.brand {
  font-family: var(--font-serif);
  font-size: 1.125rem;
  font-weight: 700;
  color: var(--white);
  letter-spacing: 0.025em;
  display: block;
}

.brand span {
  color: var(--stanford-red);
}

.copyright p {
  margin-top: 0.25rem;
  opacity: 0.7;
}

.legal-links {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 1rem;
}

.legal-links a:hover {
  color: var(--white);
}
</style>
