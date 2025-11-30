import { createApp } from 'vue'
import App from './App.vue'

// ⚠️ 重点：引入我们之前写好的全局样式
// 这一步非常关键，没有它，你的 CSS 变量（比如 var(--stanford-red)）就不会生效
import './assets/main.css'

// 创建 Vue 应用实例
const app = createApp(App)

// 挂载到 index.html 里的 <div id="app"></div> 节点上
app.mount('#app')
