<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import Editor from '@/components/common/Editor.vue'
import {
  addNewsAttachment,
  createNews,
  deleteNewsAttachment,
  getNewsAttachments,
  getNewsDetail,
  updateNews,
  uploadNewsAttachment,
  uploadNewsCoverImage
} from '@/api/news'

const router = useRouter()
const route = useRoute()

const form = reactive({
  title: '',
  type: 'research',
  kicker: '',
  author: '北宫南苑团队',
  publishDate: new Date().toISOString().slice(0, 10),
  summary: '',
  coverImage: null,
  coverImageUrl: '',
  content: '',
  status: 'draft'
})

const categories = [
  { label: '项目研究', value: 'research' },
  { label: '学术交流', value: 'academic' },
  { label: '社会服务', value: 'service' },
  { label: '实地考察', value: 'field' },
  { label: '竞赛回顾', value: 'competition' }
]

const isSubmitting = ref(false)
const editingId = computed(() => route.query.id || route.params.id || '')
const isEditing = computed(() => !!editingId.value)
const attachments = ref([])
const attachmentInput = ref(null)

const normalizeDate = (value) => {
  if (!value) return ''
  if (typeof value === 'string' && value.length >= 10) return value.slice(0, 10)
  const d = new Date(value)
  if (Number.isNaN(d.getTime())) return ''
  return d.toISOString().slice(0, 10)
}

const hydrateForm = (data = {}) => {
  form.title = data.title || ''
  form.type = data.type || 'research'
  form.kicker = data.kicker || ''
  form.author = data.author || '北宫南苑团队'
  form.publishDate = normalizeDate(data.publish_date || data.date) || form.publishDate
  form.summary = data.summary || ''
  form.content = data.content || ''
  form.coverImageUrl = data.cover_image || data.hero_image || ''
  form.status = data.status === 1 ? 'published' : 'draft'
}

const fetchDetail = async () => {
  if (!isEditing.value) return
  try {
    const res = await getNewsDetail(editingId.value)
    const data = res?.data?.data || res?.data || {}
    hydrateForm(data)
  } catch (error) {
    console.error('获取新闻详情失败', error)
  }
}

const fetchAttachments = async () => {
  if (!isEditing.value) return
  try {
    const res = await getNewsAttachments(editingId.value)
    const list = res?.data?.items || res?.data?.data || res?.data?.rows || []
    attachments.value = Array.isArray(list) ? list : []
  } catch (error) {
    console.error('获取附件失败', error)
    attachments.value = []
  }
}

const goBack = () => {
  router.push('/news')
}

const handleImageUpload = async (event) => {
  const file = event.target.files[0]
  if (file) {
    form.coverImage = file
    form.coverImageUrl = URL.createObjectURL(file)
    try {
      const res = await uploadNewsCoverImage(file)
      const url = res?.data?.url || res?.data?.data?.url
      if (url) form.coverImageUrl = url
    } catch (error) {
      console.error('封面图上传失败', error)
    }
  }
}

const formatFileSize = (bytes) => {
  if (!bytes && bytes !== 0) return ''
  if (bytes < 1024) return `${bytes} B`
  const kb = bytes / 1024
  if (kb < 1024) return `${kb.toFixed(1)} KB`
  return `${(kb / 1024).toFixed(1)} MB`
}

const getFileVariant = (name = '') => {
  const lower = name.toLowerCase()
  if (lower.endsWith('.pdf')) return 'pdf'
  if (lower.endsWith('.zip')) return 'zip'
  return ''
}

const getFileTypeLabel = (variant) => {
  if (variant === 'pdf') return 'PDF'
  if (variant === 'zip') return 'ZIP'
  return 'FILE'
}

const triggerAttachmentUpload = () => {
  if (!isEditing.value) {
    alert('请先保存新闻，再添加附件')
    return
  }
  attachmentInput.value?.click()
}

const handleAttachmentUpload = async (event) => {
  const file = event.target.files[0]
  if (!file || !isEditing.value) return

  const variant = getFileVariant(file.name)
  const meta = {
    label: file.name,
    variant,
    type: getFileTypeLabel(variant),
    size: formatFileSize(file.size)
  }

  try {
    const uploadRes = await uploadNewsAttachment(file)
    const url = uploadRes?.data?.url || uploadRes?.data?.data?.url
    if (!url) throw new Error('上传未返回地址')
    const payload = { ...meta, url }
    const res = await addNewsAttachment(editingId.value, payload)
    const id = res?.data?.id || res?.data?.data?.id
    attachments.value = [...attachments.value, { ...payload, id }]
  } catch (error) {
    console.error('附件添加失败', error)
    const fallbackUrl = URL.createObjectURL(file)
    attachments.value = [...attachments.value, { ...meta, url: fallbackUrl }]
    alert('附件添加失败，已暂存本地预览')
  } finally {
    event.target.value = ''
  }
}

const removeAttachment = async (item) => {
  if (!isEditing.value) return
  if (!item?.id) {
    attachments.value = attachments.value.filter((file) => file !== item)
    return
  }
  try {
    await deleteNewsAttachment(editingId.value, item.id)
    attachments.value = attachments.value.filter((file) => file.id !== item.id)
  } catch (error) {
    console.error('附件删除失败', error)
    alert('附件删除失败')
  }
}

const submitNews = async (status) => {
  if (!form.title.trim()) return alert('请输入文章标题')
  if (!form.content || form.content === '<p><br></p>') return alert('请输入正文内容')

  isSubmitting.value = true
  form.status = status

  const payload = {
    title: form.title.trim(),
    type: form.type,
    kicker: form.kicker.trim(),
    author: form.author.trim(),
    publish_date: form.publishDate,
    summary: form.summary.trim(),
    content: form.content,
    status: status === 'published' ? 1 : 0,
    cover_image: form.coverImageUrl
  }

  try {
    if (isEditing.value) {
      await updateNews(editingId.value, payload)
    } else {
      await createNews(payload)
    }
    alert(status === 'published' ? '发布成功！' : '草稿已保存')
  } catch (error) {
    console.error('提交失败', error)
    alert('提交失败，请稍后再试')
  } finally {
    isSubmitting.value = false
  }
}

onMounted(() => {
  fetchDetail()
  fetchAttachments()
})
</script>

<template>
  <div class="editor-page">
    <header class="editor-header">
      <div class="left">
        <button class="back-btn" @click="goBack">返回列表</button>
        <h1 class="page-title">撰写新闻</h1>
      </div>
      <div class="right">
        <span class="status-indicator" v-if="form.status === 'draft'">草稿状态</span>
        <button class="btn btn-secondary" @click="submitNews('draft')" :disabled="isSubmitting">
          保存草稿
        </button>
        <button class="btn btn-primary" @click="submitNews('published')" :disabled="isSubmitting">
          {{ isSubmitting ? '发布中...' : '正式发布' }}
        </button>
      </div>
    </header>

    <div class="editor-container">
      <main class="main-content">
        <div class="form-group title-group">
          <input
            v-model="form.title"
            type="text"
            class="input-title"
            placeholder="请输入文章标题..."
          />
        </div>

        <div class="meta-row">
          <div class="form-group" style="flex: 1;">
            <label>眉题 (Kicker)</label>
            <input v-model="form.kicker" type="text" class="input-std" placeholder="例如：AI & GIS" />
          </div>
          <div class="form-group" style="flex: 2;">
            <label>作者</label>
            <input v-model="form.author" type="text" class="input-std" />
          </div>
        </div>

        <div class="form-group">
          <label>文章摘要</label>
          <textarea
            v-model="form.summary"
            class="input-textarea"
            rows="3"
            placeholder="简短介绍文章内容，将显示在列表卡片上..."
          ></textarea>
        </div>

        <div class="form-group">
          <label>正文内容</label>
          <Editor v-model="form.content" />
        </div>
      </main>

      <aside class="sidebar">
        <div class="panel">
          <h3>封面图片</h3>
          <div class="upload-box" @click="$refs.fileInput.click()">
            <img v-if="form.coverImageUrl" :src="form.coverImageUrl" class="preview-img" />
            <div v-else class="upload-placeholder">
              <span class="icon">+</span>
              <p>点击上传封面图</p>
            </div>
            <input
              ref="fileInput"
              type="file"
              accept="image/*"
              style="display: none"
              @change="handleImageUpload"
            />
          </div>
          <p class="hint">建议尺寸: 1600 x 900 px</p>
        </div>

        <div class="panel">
          <h3>发布设置</h3>
          <div class="form-group">
            <label>所属分类</label>
            <select v-model="form.type" class="input-select">
              <option v-for="cat in categories" :key="cat.value" :value="cat.value">
                {{ cat.label }}
              </option>
            </select>
          </div>
          <div class="form-group">
            <label>发布日期</label>
            <input v-model="form.publishDate" type="date" class="input-std" />
          </div>
        </div>

        <div class="panel">
          <h3>附件下载</h3>
          <button class="btn-outline-small" @click="triggerAttachmentUpload" :disabled="!isEditing">
            + 添加 PDF/ZIP 文件
          </button>
          <input
            ref="attachmentInput"
            type="file"
            accept=".pdf,.zip"
            style="display: none"
            @change="handleAttachmentUpload"
          />
          <p class="hint" v-if="!isEditing">保存后可添加附件</p>
          <ul v-if="attachments.length" class="attachment-list">
            <li v-for="file in attachments" :key="file.id || file.url || file.label" class="attachment-item">
              <div class="attachment-info">
                <span class="attachment-label">{{ file.label }}</span>
                <span class="attachment-meta">{{ file.size }}</span>
              </div>
              <button type="button" class="attachment-remove" @click="removeAttachment(file)">删除</button>
            </li>
          </ul>
          <p v-else class="hint">暂无附件</p>
        </div>
      </aside>
    </div>
  </div>
</template>

<style scoped>
.editor-page {
  background: #f5f7fa;
  min-height: 100vh;
  color: #333;
}

.editor-header {
  background: #fff;
  height: 64px;
  padding: 0 30px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 1px solid #e0e0e0;
  position: sticky;
  top: 0;
  z-index: 100;
}

.left,
.right {
  display: flex;
  align-items: center;
  gap: 15px;
}

.page-title {
  margin: 0;
  font-size: 1.2rem;
  font-weight: 700;
}

.back-btn {
  border: none;
  background: none;
  cursor: pointer;
  color: #666;
}

.editor-container {
  max-width: 1400px;
  margin: 30px auto;
  padding: 0 20px;
  display: flex;
  gap: 30px;
  align-items: flex-start;
}

.main-content {
  flex: 1;
  background: #fff;
  padding: 40px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
  min-height: 80vh;
}

.sidebar {
  width: 320px;
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.form-group {
  margin-bottom: 20px;
}

label {
  display: block;
  font-size: 0.9rem;
  font-weight: 600;
  color: #555;
  margin-bottom: 8px;
}

.input-title {
  width: 100%;
  font-size: 2rem;
  font-weight: 700;
  border: none;
  outline: none;
  padding: 10px 0;
  margin-bottom: 20px;
  border-bottom: 1px solid #eee;
}

.input-title::placeholder {
  color: #ccc;
}

.input-std,
.input-select,
.input-textarea {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 0.95rem;
  transition: border-color 0.2s;
}

.input-std:focus,
.input-select:focus,
.input-textarea:focus {
  border-color: #8c1515;
  outline: none;
}

.meta-row {
  display: flex;
  gap: 20px;
}

.panel {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.03);
}

.panel h3 {
  margin-top: 0;
  font-size: 1rem;
  margin-bottom: 15px;
  border-bottom: 1px solid #eee;
  padding-bottom: 10px;
}

.upload-box {
  width: 100%;
  aspect-ratio: 16/9;
  background: #f8f8f8;
  border: 2px dashed #ddd;
  border-radius: 4px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  overflow: hidden;
  position: relative;
  transition: border-color 0.2s;
}

.upload-box:hover {
  border-color: #8c1515;
}

.preview-img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.upload-placeholder {
  text-align: center;
  color: #999;
}

.upload-placeholder .icon {
  font-size: 2rem;
  display: block;
}

.hint {
  font-size: 0.8rem;
  color: #999;
  margin-top: 5px;
}

.btn {
  padding: 8px 20px;
  border-radius: 4px;
  font-weight: 600;
  cursor: pointer;
  border: none;
}

.btn-primary {
  background: #8c1515;
  color: #fff;
}

.btn-primary:hover {
  background: #7a1212;
}

.btn-secondary {
  background: #eee;
  color: #333;
}

.btn-secondary:hover {
  background: #e0e0e0;
}

.btn-outline-small {
  width: 100%;
  padding: 8px;
  border: 1px dashed #ccc;
  background: none;
  color: #666;
  cursor: pointer;
}

.btn-outline-small:hover {
  border-color: #8c1515;
  color: #8c1515;
}

.attachment-list {
  margin-top: 12px;
  display: flex;
  flex-direction: column;
  gap: 8px;
  padding: 0;
  list-style: none;
}

.attachment-item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 10px;
  padding: 8px 10px;
  border: 1px solid #eee;
  border-radius: 6px;
  background: #fafafa;
}

.attachment-info {
  display: flex;
  align-items: center;
  gap: 8px;
  flex-wrap: wrap;
}

.attachment-label {
  font-size: 0.9rem;
  color: #333;
}

.attachment-meta {
  font-size: 0.8rem;
  color: #999;
}

.attachment-remove {
  border: none;
  background: none;
  color: #8c1515;
  font-size: 0.85rem;
  cursor: pointer;
}

.attachment-remove:hover {
  text-decoration: underline;
}

.status-indicator {
  color: #999;
  font-size: 0.9rem;
}
</style>
