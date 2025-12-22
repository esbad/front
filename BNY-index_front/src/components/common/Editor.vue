<script setup>
import '@wangeditor/editor/dist/css/style.css'
import { onBeforeUnmount, onMounted, ref, shallowRef, watch } from 'vue'
import { Editor, Toolbar } from '@wangeditor/editor-for-vue'
import { uploadNewsContentImage } from '@/api/news'

const props = defineProps({
  modelValue: {
    type: String,
    default: ''
  }
})

const emit = defineEmits(['update:modelValue'])

const editorRef = shallowRef()
const valueHtml = ref('')

onMounted(() => {
  valueHtml.value = props.modelValue
})

watch(
  () => props.modelValue,
  (val) => {
    if (val !== valueHtml.value) valueHtml.value = val
  }
)

const handleChange = (editor) => {
  emit('update:modelValue', editor.getHtml())
}

const toolbarConfig = {}
const editorConfig = {
  placeholder: '请输入正文内容...',
  MENU_CONF: {}
}

editorConfig.MENU_CONF['uploadImage'] = {
  async customUpload(file, insertFn) {
    console.log('用户选择了图片:', file)
    try {
      const res = await uploadNewsContentImage(file)
      const url = res?.data?.url || res?.data?.data?.url
      if (url) {
        insertFn(url, '图片', url)
        return
      }
    } catch (error) {
      console.error('正文图片上传失败', error)
    }
    const fallbackUrl = URL.createObjectURL(file)
    insertFn(fallbackUrl, '图片', fallbackUrl)
  }
}

onBeforeUnmount(() => {
  const editor = editorRef.value
  if (editor == null) return
  editor.destroy()
})

const handleCreated = (editor) => {
  editorRef.value = editor
}
</script>

<template>
  <div class="editor-wrapper">
    <Toolbar
      style="border-bottom: 1px solid #e0e0e0"
      :editor="editorRef"
      :defaultConfig="toolbarConfig"
      :mode="'default'"
    />
    <Editor
      style="height: 500px; overflow-y: hidden;"
      v-model="valueHtml"
      :defaultConfig="editorConfig"
      :mode="'default'"
      @onCreated="handleCreated"
      @onChange="handleChange"
    />
  </div>
</template>

<style scoped>
.editor-wrapper {
  border: 1px solid #e0e0e0;
  border-radius: 4px;
  background-color: #fff;
  z-index: 100;
}
</style>
