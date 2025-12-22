<script setup>
import { computed, reactive, ref, watch } from 'vue'
import { useRouter } from 'vue-router'
import { createProject } from '@/api/projects'

const router = useRouter()
const isSubmitting = ref(false)
const fileInput = ref(null)
const attachmentFileName = ref('')

const categoryOptions = [
  { id: 'paper', label: '发表论文' },
  { id: 'award', label: '学科竞赛' },
  { id: 'exchange', label: '学术交流' },
  { id: 'project', label: '项目实践' }
]

const gradeOptions = ['2023级', '2022级', '2021级', '教师']

const form = reactive({
  category: 'paper',
  title: '',
  student_name: '',
  student_grade: '',
  publish_date: '',
  subtitle: '',
  level_tag: '',
  issue_number: '',
  doi_link: '',
  teacher: '',
  rank_info: '',
  exchange_type: '',
  project_status: '',
  role_description: '',
  all_authors: '',
  attachment_url: ''
})

const triggerFilePick = () => {
  fileInput.value?.click()
}

const handleFilePick = (event) => {
  const file = event.target.files?.[0]
  if (!file) return
  attachmentFileName.value = file.name
  event.target.value = ''
}

const dateLabel = computed(() => {
  if (form.category === 'award') return '获奖日期'
  if (form.category === 'exchange') return '参会日期'
  if (form.category === 'project') return '项目开始时间'
  return '发表日期'
})

const setCategory = (id) => {
  form.category = id
}

watch(
  () => form.category,
  () => {
    form.subtitle = ''
    form.level_tag = ''
    form.issue_number = ''
    form.doi_link = ''
    form.teacher = ''
    form.rank_info = ''
    form.exchange_type = ''
    form.project_status = ''
    form.role_description = ''
  }
)

const validateForm = () => {
  const required = [
    { key: 'title', label: '成果标题' },
    { key: 'student_name', label: '第一作者 / 负责人' },
    { key: 'student_grade', label: '年级' },
    { key: 'publish_date', label: dateLabel.value }
  ]

  if (form.category === 'paper') {
    required.push(
      { key: 'subtitle', label: '期刊名称' },
      { key: 'level_tag', label: '期刊级别' }
    )
  }

  if (form.category === 'award') {
    required.push(
      { key: 'subtitle', label: '主办单位' },
      { key: 'rank_info', label: '获奖等级' }
    )
  }

  if (form.category === 'exchange') {
    required.push(
      { key: 'subtitle', label: '会议名称 / 主办单位' },
      { key: 'exchange_type', label: '汇报形式' }
    )
  }

  if (form.category === 'project') {
    required.push(
      { key: 'subtitle', label: '项目来源 / 类型' },
      { key: 'project_status', label: '项目状态' }
    )
  }

  const missing = required.find((item) => {
    const value = form[item.key]
    return !value || (typeof value === 'string' && !value.trim())
  })

  if (missing) {
    alert(`请填写 ${missing.label}`)
    return false
  }

  return true
}

const handleSubmit = async () => {
  if (!validateForm()) return
  isSubmitting.value = true

  const payload = {
    category: form.category,
    title: form.title.trim(),
    subtitle: form.subtitle.trim(),
    level_tag: form.level_tag.trim(),
    publish_date: form.publish_date,
    student_name: form.student_name.trim(),
    student_grade: form.student_grade,
    all_authors: form.all_authors.trim(),
    attachment_url: form.attachment_url.trim(),
    issue_number: form.issue_number.trim(),
    doi_link: form.doi_link.trim(),
    teacher: form.teacher.trim(),
    rank_info: form.rank_info.trim(),
    exchange_type: form.exchange_type.trim(),
    project_status: form.project_status.trim(),
    role_description: form.role_description.trim()
  }

  try {
    await createProject(payload)
    alert('新增记录成功')
    router.push('/projects')
  } catch (error) {
    console.error('新增成果记录失败', error)
    alert('提交失败，请稍后重试')
  } finally {
    isSubmitting.value = false
  }
}

const goBack = () => {
  router.push('/projects')
}
</script>

<template>
  <main class="projects-create">
    <div class="container">
      <header class="page-header">
        <h1 class="page-title">新增成果记录</h1>
        <p class="page-desc">请根据成果类型填写详细信息，带 <span class="required">*</span> 为必填项</p>
      </header>

      <form class="form-card" @submit.prevent="handleSubmit">
        <div class="type-selector">
          <button
            v-for="option in categoryOptions"
            :key="option.id"
            type="button"
            class="type-option"
            :class="{ active: form.category === option.id }"
            @click="setCategory(option.id)"
          >
            {{ option.label }}
          </button>
        </div>

        <div class="form-section">
          <div class="form-group span-2">
            <label>成果标题 <span class="required">*</span></label>
            <input v-model="form.title" type="text" placeholder="填写论文题目、竞赛名称或项目名称" />
          </div>

          <div class="form-group">
            <label>第一作者 / 负责人 <span class="required">*</span></label>
            <input v-model="form.student_name" type="text" placeholder="输入姓名" />
          </div>

          <div class="form-group">
            <label>年级 <span class="required">*</span></label>
            <select v-model="form.student_grade">
              <option value="">选择年级</option>
              <option v-for="grade in gradeOptions" :key="grade" :value="grade">
                {{ grade }}
              </option>
            </select>
          </div>

          <div class="form-group">
            <label>{{ dateLabel }} <span class="required">*</span></label>
            <input v-model="form.publish_date" type="date" />
          </div>

          <div class="dynamic-fields" :class="{ active: form.category === 'paper' }">
            <div class="form-group">
              <label>期刊名称 <span class="required">*</span></label>
              <input v-model="form.subtitle" type="text" placeholder="例如：中国园林" />
            </div>
            <div class="form-group">
              <label>期刊级别 <span class="required">*</span></label>
              <select v-model="form.level_tag">
                <option value="">请选择</option>
                <option>北大核心</option>
                <option>CSCD</option>
                <option>SCI 一区</option>
                <option>SCI 二区</option>
                <option>普通期刊</option>
              </select>
            </div>
            <div class="form-group">
              <label>卷期号 (Issue)</label>
              <input v-model="form.issue_number" type="text" placeholder="例如：2025年第3期" />
            </div>
            <div class="form-group">
              <label>DOI 链接</label>
              <input v-model="form.doi_link" type="text" placeholder="https://doi.org/..." />
            </div>
          </div>

          <div class="dynamic-fields" :class="{ active: form.category === 'award' }">
            <div class="form-group">
              <label>主办单位 <span class="required">*</span></label>
              <input v-model="form.subtitle" type="text" placeholder="填写证书盖章单位" />
            </div>
            <div class="form-group">
              <label>获奖等级 <span class="required">*</span></label>
              <select v-model="form.rank_info">
                <option value="">请选择</option>
                <option>一等奖</option>
                <option>二等奖</option>
                <option>三等奖</option>
                <option>优秀奖</option>
              </select>
            </div>
            <div class="form-group">
              <label>级别标签</label>
              <select v-model="form.level_tag">
                <option value="">请选择</option>
                <option>国家级</option>
                <option>省部级</option>
                <option>校级</option>
              </select>
            </div>
            <div class="form-group">
              <label>指导老师</label>
              <input v-model="form.teacher" type="text" placeholder="填写指导老师姓名" />
            </div>
          </div>

          <div class="dynamic-fields" :class="{ active: form.category === 'exchange' }">
            <div class="form-group">
              <label>会议名称 / 主办单位 <span class="required">*</span></label>
              <input v-model="form.subtitle" type="text" placeholder="例如：国际文化遗产大会" />
            </div>
            <div class="form-group">
              <label>汇报形式 <span class="required">*</span></label>
              <select v-model="form.exchange_type">
                <option value="">请选择</option>
                <option>口头汇报</option>
                <option>海报展示</option>
                <option>仅参会</option>
              </select>
            </div>
          </div>

          <div class="dynamic-fields" :class="{ active: form.category === 'project' }">
            <div class="form-group">
              <label>项目来源 / 类型 <span class="required">*</span></label>
              <input v-model="form.subtitle" type="text" placeholder="例如：校企合作 / 省级课题" />
            </div>
            <div class="form-group">
              <label>项目状态 <span class="required">*</span></label>
              <select v-model="form.project_status">
                <option value="">请选择</option>
                <option>在研</option>
                <option>结题</option>
              </select>
            </div>
            <div class="form-group span-2">
              <label>个人职责</label>
              <textarea v-model="form.role_description" rows="3" placeholder="描述主要负责内容"></textarea>
            </div>
          </div>
        </div>

        <div class="form-section full-width">
          <div class="form-group">
            <label>全部作者</label>
            <textarea v-model="form.all_authors" rows="2" placeholder="完整作者列表，用逗号分隔"></textarea>
          </div>
          <div class="form-group">
            <label>附件链接</label>
            <input v-model="form.attachment_url" type="text" placeholder="PDF/证书/PPT 的在线链接" />
          </div>
          <div class="upload-area" @click="triggerFilePick">
            <div class="upload-icon">
              <svg viewBox="0 0 24 24" aria-hidden="true">
                <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4" />
                <polyline points="7 10 12 15 17 10" />
                <line x1="12" y1="15" x2="12" y2="3" />
              </svg>
            </div>
            <div class="upload-text">
              {{ attachmentFileName ? `已选择：${attachmentFileName}` : '点击选择本地附件' }}
            </div>
            <div class="upload-hint">本地文件不会上传，请先上传到文件服务器后填写链接</div>
            <input
              ref="fileInput"
              type="file"
              accept=".pdf,.ppt,.pptx,.zip"
              style="display: none"
              @change="handleFilePick"
            />
          </div>
        </div>

        <div class="form-actions">
          <button type="button" class="btn btn-cancel" @click="goBack">取消</button>
          <button type="submit" class="btn btn-submit" :disabled="isSubmitting">
            {{ isSubmitting ? '提交中...' : '提交保存' }}
          </button>
        </div>
      </form>
    </div>
  </main>
</template>

<style scoped>
.projects-create {
  --primary: #781010;
  --primary-hover: #5a0c0c;
  --bg-body: #f9fafb;
  --bg-surface: #ffffff;
  --border: #d0d5dd;
  --text-main: #101828;
  --text-secondary: #344054;
  --text-placeholder: #667085;

  background-color: var(--bg-body);
  color: var(--text-main);
  min-height: 100vh;
  padding: 2.5rem 1.5rem 3.5rem;
}

.container {
  width: 100%;
  max-width: 800px;
  margin: 0 auto;
}

.page-header {
  margin-bottom: 32px;
  text-align: center;
}

.page-title {
  font-family: var(--font-serif);
  font-size: 2rem;
  font-weight: 700;
  color: var(--text-main);
  margin-bottom: 8px;
}

.page-desc {
  color: var(--text-placeholder);
  font-size: 0.95rem;
}

.form-card {
  background: var(--bg-surface);
  border: 1px solid #eaecf0;
  border-radius: 12px;
  box-shadow: 0 1px 3px rgba(16, 24, 40, 0.05);
  padding: 32px 40px;
}

.type-selector {
  display: flex;
  background: #f2f4f7;
  padding: 4px;
  border-radius: 8px;
  margin-bottom: 32px;
  gap: 4px;
  flex-wrap: wrap;
}

.type-option {
  flex: 1 1 120px;
  text-align: center;
  padding: 10px;
  font-size: 0.9rem;
  font-weight: 600;
  color: #667085;
  cursor: pointer;
  border-radius: 6px;
  background: transparent;
  transition: all 0.2s;
}

.type-option.active {
  background: white;
  color: var(--primary);
  box-shadow: 0 1px 2px rgba(16, 24, 40, 0.1);
}

.form-section {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 24px;
  margin-bottom: 32px;
  padding-bottom: 32px;
  border-bottom: 1px solid #eaecf0;
}

.form-section.full-width {
  grid-template-columns: 1fr;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.form-group.span-2 {
  grid-column: span 2;
}

label {
  font-size: 0.85rem;
  font-weight: 500;
  color: var(--text-secondary);
}

.required {
  color: var(--primary);
  margin-left: 2px;
}

input,
select,
textarea {
  height: 44px;
  padding: 0 14px;
  border: 1px solid var(--border);
  border-radius: 8px;
  font-size: 0.95rem;
  color: var(--text-main);
  background: white;
  outline: none;
  transition: border-color 0.2s, box-shadow 0.2s;
  font-family: inherit;
}

textarea {
  height: auto;
  padding: 12px 14px;
  resize: vertical;
}

input:focus,
select:focus,
textarea:focus {
  border-color: var(--primary);
  box-shadow: 0 0 0 3px rgba(120, 16, 16, 0.1);
}

input::placeholder,
textarea::placeholder {
  color: #98a2b3;
}

.dynamic-fields {
  display: none;
}

.dynamic-fields.active {
  display: contents;
}

.upload-area {
  border: 2px dashed #eaecf0;
  border-radius: 12px;
  padding: 28px;
  text-align: center;
  cursor: pointer;
  transition: all 0.2s;
  background: #fafafa;
}

.upload-area:hover {
  border-color: var(--primary);
  background: #fffbfb;
}

.upload-icon {
  width: 40px;
  height: 40px;
  background: #f2f4f7;
  border-radius: 50%;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  color: #475467;
  margin: 0 auto 12px;
}

.upload-icon svg {
  width: 20px;
  height: 20px;
  fill: none;
  stroke: currentColor;
  stroke-width: 2;
  stroke-linecap: round;
  stroke-linejoin: round;
}

.upload-text {
  font-size: 0.9rem;
  color: var(--text-secondary);
  font-weight: 600;
}

.upload-hint {
  font-size: 0.8rem;
  color: var(--text-placeholder);
  margin-top: 6px;
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  margin-top: 20px;
}

.btn {
  height: 44px;
  padding: 0 24px;
  border-radius: 8px;
  font-weight: 600;
  font-size: 0.95rem;
  cursor: pointer;
  border: 1px solid transparent;
  transition: all 0.2s;
}

.btn-cancel {
  background: white;
  border-color: #d0d5dd;
  color: #344054;
}

.btn-cancel:hover {
  background: #f9fafb;
}

.btn-submit {
  background: var(--primary);
  color: white;
  box-shadow: 0 1px 2px rgba(16, 24, 40, 0.05);
}

.btn-submit:hover {
  background: var(--primary-hover);
}

.btn-submit:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}

@media (max-width: 768px) {
  .form-card {
    padding: 24px;
  }

  .form-section {
    grid-template-columns: 1fr;
  }

  .form-group.span-2 {
    grid-column: span 1;
  }
}
</style>
