import { ref, computed, onMounted, onBeforeUnmount, onUpdated, nextTick } from 'vue'

/**
 * Adaptive sticky behavior: whichever column is shorter sticks, the taller scrolls.
 * @param {number} offset top offset in px
 */
export function useAdaptiveSticky(offset = 88) {
  const mainRef = ref(null)
  const sideRef = ref(null)
  const stickLeft = ref(false)

  const measure = () => {
    const mainEl = mainRef.value
    const sideEl = sideRef.value
    if (!mainEl || !sideEl) return
    const mainH = mainEl.getBoundingClientRect().height
    const sideH = sideEl.getBoundingClientRect().height
    stickLeft.value = mainH > 0 && sideH > 0 && mainH < sideH
  }

  const handleResize = () => nextTick(() => measure())

  onMounted(() => {
    nextTick(() => measure())
    window.addEventListener('resize', handleResize)
    // handle late-loading content
    setTimeout(() => measure(), 200)
  })

  onBeforeUnmount(() => {
    window.removeEventListener('resize', handleResize)
  })

  onUpdated(() => measure())

  const leftStickyStyle = computed(() =>
    stickLeft.value ? { position: 'sticky', top: `${offset}px`, alignSelf: 'start' } : {}
  )
  const rightStickyStyle = computed(() =>
    !stickLeft.value ? { position: 'sticky', top: `${offset}px`, alignSelf: 'start' } : {}
  )

  return {
    mainRef,
    sideRef,
    stickLeft,
    leftStickyStyle,
    rightStickyStyle,
    measure
  }
}
