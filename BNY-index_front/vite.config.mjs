import { fileURLToPath, URL } from 'node:url'
import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url))
    }
  },
  optimizeDeps: {
    exclude: ['@wangeditor/editor-for-vue']
  },
  server: {
    proxy: {
      '/api': {
        target: 'http://192.168.19.121:8080',
        changeOrigin: true
        // rewrite: (path) => path.replace(/^\\/api/, '')
      }
    }
  }
})
