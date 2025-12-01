<template>
  <footer class="site-footer">
    <div class="container">
      
      <!-- 上半部分：链接网格 -->
      <div class="footer-grid">
        <!-- Col 1 -->
        <div class="footer-col">
          <h3>研究领域</h3>
          <ul>
            <li><a href="#">浙东唐诗之路</a></li>
            <li><a href="#">古迹归档</a></li>
            <li><a href="#">浙东文化</a></li>
            <li><a href="#">古籍修复</a></li>
          </ul>
        </div>

        <!-- Col 2 -->
        <div class="footer-col">
          <h3>资源</h3>
          <ul>
            <li><a href="#">数字图书馆</a></li>
            <li><a href="#">影像数据库</a></li>
            <li><a href="#">学术期刊</a></li>
          </ul>
        </div>

        <!-- Col 3 -->
        <div class="footer-col">
          <h3>关于我们</h3>
          <ul>
            <li><a href="#">工作室简介</a></li>
            <li><a href="#">团队成员</a></li>
            <li><a href="#">联系方式</a></li>
          </ul>
        </div>

        <!-- Col 4 -->
        <div class="footer-col">
          <h3>关注我们</h3>
          <ul>
            <li><a href="#">微信公众号：北宫南苑</a></li>
            <li><a href="#">Weibo</a></li>
            <li><a href="#">Bilibili</a></li>
          </ul>
        </div>
      </div>

      <!-- 下半部分：版权条 -->
      <div class="footer-bottom">
        <div class="copyright">
          <a href="#" class="brand">北宫南苑 <span>Studio</span></a>
          <p>中国·浙江</p>
        </div>
        <div class="legal-links">
          <a href="#">隐私政策</a>
          <a href="#">版权声明</a>
          <a href="#">无障碍访问</a>
        </div>
      </div>

    </div>
  </footer>
</template>

<style scoped>
/* 1. 整体容器 */
.site-footer {
  background-color: var(--stanford-black);
  color: var(--white);
  padding-top: 4rem;
  padding-bottom: 2rem;
  border-top: 6px solid var(--stanford-red);
  font-size: 0.875rem; /* 相当于 text-sm */
}

/* 2. 网格布局 (Grid) */
.footer-grid {
  display: grid;
  /* 手机端默认两列 */
  grid-template-columns: repeat(2, 1fr); 
  gap: 2rem;
  margin-bottom: 3rem;
}

/* 电脑端改为四列 */
@media (min-width: 768px) {
  .footer-grid {
    grid-template-columns: repeat(4, 1fr);
    gap: 3rem;
  }
}

/* 3. 每一列的样式 */
.footer-col h3 {
  font-family: var(--font-sans);
  font-weight: 700;
  font-size: 1rem;
  margin-bottom: 0.75rem;
  color: #f3f4f6; /* text-gray-100 */
}

.footer-col ul li {
  margin-bottom: 0.5rem;
}

.footer-col a {
  color: #9ca3af; /* text-gray-400 */
  transition: color 0.2s;
}

.footer-col a:hover {
  color: var(--white);
}

/* 4. 底部版权条 */
.footer-bottom {
  display: flex;
  flex-direction: column; /* 手机端垂直排列 */
  align-items: center;
  justify-content: space-between;
  padding-top: 1.5rem;
  border-top: 1px solid #374151; /* border-gray-700 */
  font-size: 0.75rem; /* text-xs */
  color: #6b7280; /* text-gray-500 */
}

@media (min-width: 768px) {
  .footer-bottom {
    flex-direction: row; /* 电脑端左右排列 */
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