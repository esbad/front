<script setup>
import { ref, computed } from 'vue'
import LoginForm from './LoginForm.vue'
import RegisterForm from './RegisterForm.vue'

const props = defineProps({
  show: { type: Boolean, default: false },
  lang: { type: String, default: 'zh' }
})

const emit = defineEmits(['close'])

const isZh = computed(() => props.lang === 'zh')

// 默认显示登录组件，使用字符串引用
const currentView = ref('LoginForm')

// 切换视图的函数
const switchView = (viewName) => {
  currentView.value = viewName
}

// 关闭弹窗时重置回登录界面，体验更好
const handleClose = () => {
  emit('close')
  setTimeout(() => {
    currentView.value = 'LoginForm'
  }, 300)
}

// 组件映射对象，用于 <component :is>
const views = {
  LoginForm,
  RegisterForm
}
</script>

<template>
  <Teleport to="body">
    <div v-if="show" class="modal-overlay" @click.self="handleClose">
      <div class="login-card">
        <button class="close-btn btn-icon" @click="handleClose">×</button>

        <div class="card-header">
          <h2 class="brand-title">北宫南苑</h2>
          <p class="sub-title">
            {{ isZh ? '欢迎回到浙东文化研究工作室' : 'Welcome to NPSG Digital Humanities' }}
          </p>
        </div>

        <Transition name="fade" mode="out-in">
          <component 
            :is="views[currentView]" 
            :lang="lang"
            @close="handleClose"
            @to-register="switchView('RegisterForm')"
            @to-login="switchView('LoginForm')"
          />
        </Transition>

      </div>
    </div>
  </Teleport>
</template>

<style scoped>
/* 这里保留容器的样式 */
.modal-overlay {
  position: fixed;
  inset: 0;
  background: rgba(0, 0, 0, 0.55);
  backdrop-filter: blur(4px);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 1.5rem;
  z-index: 2000;
}

.login-card {
  position: relative;
  background: var(--white);
  width: 100%;
  max-width: 420px;
  /* 建议给一个最小高度，防止从登录切到注册时卡片高度轻微跳动 */
  min-height: 520px; 
  padding: 3rem 2.5rem;
  box-shadow: 0 20px 25px -5px rgba(0, 0, 0, 0.2), 0 10px 10px -5px rgba(0, 0, 0, 0.1);
  border-top: 4px solid var(--stanford-red);
  border-radius: 4px;
  /* 布局控制 */
  display: flex;
  flex-direction: column;
}

.close-btn {
  position: absolute;
  top: 0.75rem;
  right: 0.75rem;
  font-size: 1.25rem;
  color: var(--stanford-grey);
  background-color: transparent;
}

.close-btn:hover {
  color: var(--stanford-black);
  background-color: transparent;
}

.card-header {
  text-align: center;
  margin-bottom: 2rem;
}

.brand-title {
  font-family: var(--font-serif);
  font-size: 2rem;
  font-weight: 700;
  color: var(--stanford-black);
  margin-bottom: 0.5rem;
  letter-spacing: -0.05em;
}

.sub-title {
  color: var(--stanford-grey);
  font-size: 0.875rem;
}

/* 简单的淡入淡出动画 */
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.2s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>
