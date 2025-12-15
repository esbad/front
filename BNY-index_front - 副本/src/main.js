import { createApp } from 'vue'
import { createPinia } from 'pinia'
import App from './App.vue'
import './assets/main.css'
import router from './router/index.js'

const app = createApp(App)

app.use(createPinia())
app.use(router) // 使用路由
app.mount('#app')
