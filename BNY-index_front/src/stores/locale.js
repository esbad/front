import { ref, computed } from 'vue'

// Simple global locale store
const locale = ref('zh') // 'zh' | 'en'

const langLabel = computed(() => (locale.value === 'zh' ? 'EN' : '中文'))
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
