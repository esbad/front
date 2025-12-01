<script setup>
import { ref, computed } from 'vue'
import { register } from '@/api/user.js'
import { useLocaleStore } from '@/stores/locale'

const { locale } = useLocaleStore()
const emit = defineEmits(['close', 'to-login'])

const t = computed(() => {
  const zh = locale.value === 'zh'
  return zh
    ? {
        username: '账号 / 邮箱',
        usernamePh: '设置您的账号',
        password: '密码',
        passwordPh: '设置密码',
        confirm: '确认密码',
        confirmPh: '再次输入密码',
        email: '电子邮箱（可选）',
        emailPh: '示例：zhangsan@example.com',
        submit: '立即注册',
        submitting: '注册中...',
        hasAccount: '已有账号？',
        toLogin: '直接登录',
        passwordMismatch: '两次输入的密码不一致',
        success: '注册成功，请登录',
        fail: '注册失败，请稍后再试'
      }
    : {
        username: 'Account / Email',
        usernamePh: 'Set your account',
        password: 'Password',
        passwordPh: 'Set password',
        confirm: 'Confirm Password',
        confirmPh: 'Re-enter password',
        email: 'Email (optional)',
        emailPh: 'e.g. zhangsan@example.com',
        submit: 'Sign Up',
        submitting: 'Signing up...',
        hasAccount: 'Already have an account?',
        toLogin: 'Log in',
        passwordMismatch: 'Passwords do not match',
        success: 'Registration successful, please log in',
        fail: 'Registration failed, please try again'
      }
})

const formData = ref({
  username: '',
  password: '',
  confirmPassword: '',
  email: ''
})

const isLoading = ref(false)
const errorMsg = ref('')

const handleRegister = async () => {
  errorMsg.value = ''
  if (formData.value.password !== formData.value.confirmPassword) {
    alert(t.value.passwordMismatch)
    return
  }

  try {
    isLoading.value = true
    const { data } = await register({
      username: formData.value.username,
      password: formData.value.password,
      email: formData.value.email || undefined
    })

    if (data?.code === 200) {
      alert(data?.message || t.value.success)
      emit('to-login')
    } else {
      errorMsg.value = data?.message || t.value.fail
    }
  } catch (e) {
    console.error('注册失败', e)
    errorMsg.value = t.value.fail
  } finally {
    isLoading.value = false
  }
}
</script>

<template>
  <form @submit.prevent="handleRegister" class="auth-form">
    <div class="form-group">
      <label for="reg-username">{{ t.username }}</label>
      <input id="reg-username" type="text" v-model="formData.username" 
             :placeholder="t.usernamePh" class="form-input" />
    </div>

    <div class="form-group">
      <label for="reg-password">{{ t.password }}</label>
      <input id="reg-password" type="password" v-model="formData.password"
             :placeholder="t.passwordPh" class="form-input" />
    </div>

    <div class="form-group">
      <label for="confirm-password">{{ t.confirm }}</label>
      <input id="confirm-password" type="password" v-model="formData.confirmPassword" 
             :placeholder="t.confirmPh" class="form-input" />
    </div>

    <div class="form-group">
      <label for="email">{{ t.email }}</label>
      <input id="email" type="email" v-model="formData.email" 
             :placeholder="t.emailPh" class="form-input" />
    </div>

    <div style="margin-top: 2rem;"></div>

    <button type="submit" class="submit-btn" :disabled="isLoading">
      {{ isLoading ? t.submitting : t.submit }}
    </button>

    <p v-if="errorMsg" class="error-text">{{ errorMsg }}</p>

    <div class="card-footer">
      {{ t.hasAccount }} <a href="#" @click.prevent="emit('to-login')" class="action-link">{{ t.toLogin }}</a>
    </div>
  </form>
</template>

<style scoped>
.form-group { margin-bottom: 1.5rem; }
.form-group label { display: block; font-size: 0.875rem; font-weight: 600; color: var(--stanford-black); margin-bottom: 0.5rem; }
.form-input { width: 100%; padding: 0.75rem; border: 1px solid #e5e7eb; border-radius: 4px; font-size: 1rem; color: var(--stanford-black); transition: all 0.2s; outline: none; }
.form-input:focus { border-color: var(--stanford-red); box-shadow: 0 0 0 3px rgba(140, 21, 21, 0.1); }
.action-link { color: var(--stanford-red); font-weight: 600; cursor: pointer; }
.action-link:hover { text-decoration: underline; }
.submit-btn { width: 100%; padding: 0.875rem; background-color: var(--stanford-red); color: white; font-weight: 700; font-size: 1rem; border-radius: 4px; transition: background-color 0.2s; border: none; cursor: pointer;}
.submit-btn:hover { background-color: var(--stanford-red-dark); }
.submit-btn:disabled { opacity: 0.7; cursor: not-allowed; }
.error-text { margin-top: 1rem; color: var(--stanford-red); font-size: 0.875rem; }
.card-footer { margin-top: 1.5rem; text-align: center; font-size: 0.875rem; color: var(--stanford-grey); }
</style>
