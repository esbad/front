import { ref, computed } from 'vue'

// Simple global locale store
const locale = ref('zh') // 'zh' | 'en'

// 在英文界面只显示图标，不再显示“中文”文字
const langLabel = computed(() => (locale.value === 'zh' ? 'Eng' : '中文'))
const isZh = computed(() => locale.value === 'zh')

const toggleLocale = () => {
  locale.value = locale.value === 'zh' ? 'en' : 'zh'
}

export function useLocaleStore() {
  return {
    locale,
    isZh,
    langLabel,
    toggleLocale
  }
}
