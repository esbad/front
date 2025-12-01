<script setup>
import { ref, computed } from 'vue'
import { login } from '@/api/user.js'
import { useLocaleStore } from '@/stores/locale'
import { useUserStore } from '@/stores/user.js'

const emit = defineEmits(['close', 'to-register'])
const userStore = useUserStore()
const { locale } = useLocaleStore()

const t = computed(() => {
  const zh = locale.value === 'zh'
  return zh
    ? {
        username: '账号 / 邮箱',
        usernamePh: '请输入您的账号',
        password: '密码',
        passwordPh: '请输入您的密码',
        remember: '记住我',
        forgot: '忘记密码?',
        login: '登录',
        loggingIn: '登录中...',
        register: '注册',
        noAccount: '还没有账号？',
        success: '登录成功',
        fail: '登录失败，请检查账号或密码',
        networkFail: '登录失败，请检查网络或稍后再试'
      }
    : {
        username: 'Account / Email',
        usernamePh: 'Enter your account',
        password: 'Password',
        passwordPh: 'Enter your password',
        remember: 'Remember me',
        forgot: 'Forgot password?',
        login: 'Sign In',
        loggingIn: 'Signing in...',
        register: 'Register',
        noAccount: 'No account yet?',
        success: 'Login success',
        fail: 'Login failed, please check your credentials',
        networkFail: 'Login failed, please try again'
      }
})

const formData = ref({
  username: '',
  password: '',
  rememberMe: false
})

const isLoading = ref(false)
const errorMsg = ref('')
const successMsg = ref('')

const handleLogin = async () => {
  errorMsg.value = ''
  successMsg.value = ''
  try {
    isLoading.value = true
    const { data } = await login({
      username: formData.value.username.trim(),
      password: formData.value.password,
      rememberMe: formData.value.rememberMe
    })

    if (data?.code === 200) {
      const token = data?.data?.token || ''
      const userInfo = data?.data?.userInfo || {}
      userStore.setLoginState(token, userInfo)
      successMsg.value = data?.message || t.value.success
      setTimeout(() => emit('close'), 300)
    } else {
      errorMsg.value = data?.message || t.value.fail
    }
  } catch (error) {
    console.error('登录失败:', error)
    errorMsg.value = t.value.networkFail
  } finally {
    isLoading.value = false
  }
}
</script>

<template>
  <form @submit.prevent="handleLogin" class="auth-form">
    <div class="form-group">
      <label for="username">{{ t.username }}</label>
      <input
        id="username"
        type="text"
        v-model="formData.username"
        :placeholder="t.usernamePh"
        class="form-input"
      />
    </div>

    <div class="form-group">
      <label for="password">{{ t.password }}</label>
      <input
        id="password"
        type="password"
        v-model="formData.password"
        :placeholder="t.passwordPh"
        class="form-input"
      />
    </div>

    <div class="form-actions">
      <label class="checkbox-label">
        <input type="checkbox" v-model="formData.rememberMe" />
        <span>{{ t.remember }}</span>
      </label>
      <a href="#" class="forgot-link">{{ t.forgot }}</a>
    </div>

    <button type="submit" class="submit-btn" :disabled="isLoading">
      {{ isLoading ? t.loggingIn : t.login }}
    </button>

    <p v-if="successMsg" class="success-text">{{ successMsg }}</p>
    <p v-if="errorMsg" class="error-text">{{ errorMsg }}</p>

    <div class="card-footer">
      {{ t.noAccount }}
      <a href="#" @click.prevent="emit('to-register')" class="action-link">{{ t.register }}</a>
    </div>
  </form>
</template>

<style scoped>
.form-group { margin-bottom: 1.5rem; }
.form-group label { display: block; font-size: 0.875rem; font-weight: 600; color: var(--stanford-black); margin-bottom: 0.5rem; }
.form-input { width: 100%; padding: 0.75rem; border: 1px solid #e5e7eb; border-radius: 4px; font-size: 1rem; color: var(--stanford-black); transition: all 0.2s; outline: none; }
.form-input:focus { border-color: var(--stanford-red); box-shadow: 0 0 0 3px rgba(140, 21, 21, 0.1); }
.form-actions { display: flex; justify-content: space-between; align-items: center; margin-bottom: 2rem; font-size: 0.875rem; }
.checkbox-label { display: flex; align-items: center; gap: 0.5rem; cursor: pointer; color: var(--stanford-grey); }
.forgot-link, .action-link { color: var(--stanford-red); font-weight: 600; cursor: pointer; }
.forgot-link:hover, .action-link:hover { text-decoration: underline; }
.submit-btn { width: 100%; padding: 0.875rem; background-color: var(--stanford-red); color: white; font-weight: 700; font-size: 1rem; border-radius: 4px; transition: background-color 0.2s; border: none; cursor: pointer;}
.submit-btn:hover { background-color: var(--stanford-red-dark); }
.submit-btn:disabled { opacity: 0.7; cursor: not-allowed; }
.success-text { margin-top: 1rem; color: var(--palo-alto); font-size: 0.875rem; }
.error-text { margin-top: 1rem; color: var(--stanford-red); font-size: 0.875rem; }
.card-footer { margin-top: 1.5rem; text-align: center; font-size: 0.875rem; color: var(--stanford-grey); }
</style>
