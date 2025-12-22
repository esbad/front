<script setup>
import { ref, watch } from 'vue'
import { useRouter } from 'vue-router'
import ProjectsHeader from '@/components/projects/ProjectsHeader.vue'
import ProjectsStats from '@/components/projects/ProjectsStats.vue'
import ProjectsTable from '@/components/projects/ProjectsTable.vue'
import { getProjectsList, importProjectsExcel } from '@/api/projects'

const router = useRouter()

const stats = [
  {
    id: 'paper',
    label: '发表论文',
    value: '42',
    trend: '↑ 5 篇',
    desc: '较去年增长',
    icon: 'paper'
  },
  {
    id: 'award',
    label: '学科竞赛',
    value: '18',
    desc: '国家级 8 项 / 省部级 10 项',
    icon: 'trophy'
  },
  {
    id: 'exchange',
    label: '学术交流',
    value: '25',
    desc: '累计参与人次',
    icon: 'globe'
  },
  {
    id: 'project',
    label: '项目实践',
    value: '12',
    desc: '在研 3 项 / 结题 9 项',
    icon: 'layers'
  }
]

const tabs = [
  { id: 'paper', label: '发表论文' },
  { id: 'award', label: '学科竞赛获奖' },
  { id: 'exchange', label: '学术交流' },
  { id: 'project', label: '项目实践' }
]

const fallbackRecords = [
  {
    id: 1,
    title: '基于 NLP 的浙东唐诗之路时空情感分析',
    journal: '中国园林 · 2025年第3期',
    badge: '北大核心',
    badgeClass: 'badge--blue',
    date: '2025-01-15',
    author: '张三 (23级)',
    authorInitial: '张'
  },
  {
    id: 2,
    title: '数字化技术在古建修缮中的应用研究',
    journal: 'Landscape and Urban Planning',
    badge: 'SCI 一区',
    badgeClass: 'badge--red',
    date: '2024-11-20',
    author: '李四 (22级)',
    authorInitial: '李'
  },
  {
    id: 3,
    title: '江南园林理水手法的参数化解析',
    journal: '风景园林 · 2024年第9期',
    badge: 'CSCD',
    badgeClass: 'badge--blue',
    date: '2024-09-05',
    author: '王五 (23级)',
    authorInitial: '王'
  }
]

const activeTab = ref(tabs[0]?.id || 'paper')
const searchKeyword = ref('')
const records = ref([...fallbackRecords])
const importInput = ref(null)
const isImporting = ref(false)

const badgeClassMap = {
  paper: 'badge--blue',
  award: 'badge--red',
  exchange: 'badge--gray',
  project: 'badge--gray'
}

const mapRecord = (item = {}) => {
  const category = item.category || item.type || ''
  const authorName = item.student_name || item.studentName || item.author || ''
  const authorGrade = item.student_grade || item.studentGrade
  const author = authorName ? `${authorName}${authorGrade ? ` (${authorGrade})` : ''}` : '未署名'
  const badge = item.level_tag || item.rank_info || item.project_status || item.exchange_type || item.badge || '--'

  return {
    id: item.id || item._id || `${item.title}-${item.publish_date || item.date || ''}`,
    title: item.title || '',
    journal: item.subtitle || item.issue_number || item.journal || item.source || '',
    badge,
    badgeClass: badgeClassMap[category] || 'badge--gray',
    date: item.publish_date || item.date || '',
    author,
    authorInitial: authorName ? authorName.slice(0, 1) : '—'
  }
}

const pickList = (res) => {
  const payload = res?.data?.data ?? res?.data ?? {}
  if (Array.isArray(payload)) return payload
  return payload.items || payload.rows || payload.list || payload.data || []
}

const fetchProjects = async () => {
  const params = { page: 1, page_size: 50 }
  if (activeTab.value) params.category = activeTab.value
  if (searchKeyword.value.trim()) params.keyword = searchKeyword.value.trim()
  try {
    const res = await getProjectsList(params)
    const list = pickList(res)
    const mapped = Array.isArray(list) ? list.map(mapRecord) : []
    records.value = mapped.length ? mapped : [...fallbackRecords]
  } catch (error) {
    console.error('获取成果项目列表失败', error)
    records.value = [...fallbackRecords]
  }
}

const triggerImport = () => {
  if (isImporting.value) return
  importInput.value?.click()
}

const handleImport = async (event) => {
  const file = event.target.files?.[0]
  if (!file) return
  isImporting.value = true
  try {
    const res = await importProjectsExcel(file)
    const data = res?.data?.data || res?.data || {}
    const success = data.success ?? data.data?.success ?? 0
    const failed = data.failed ?? data.data?.failed ?? 0
    alert(`导入完成：成功 ${success} 条，失败 ${failed} 条`)
    await fetchProjects()
  } catch (error) {
    console.error('导入 Excel 失败', error)
    alert('导入失败，请检查文件格式')
  } finally {
    isImporting.value = false
    event.target.value = ''
  }
}

const handleCreate = () => {
  router.push('/projects/create')
}

watch([activeTab, searchKeyword], fetchProjects, { immediate: true })
</script>

<template>
  <main class="projects-page">
    <ProjectsHeader @import="triggerImport" @create="handleCreate" />
    <div class="projects-breadcrumb-wrap">
      <div class="container projects-container">
        <nav class="projects-breadcrumb">
          <RouterLink to="/">首页</RouterLink>
          <span>/</span>
          <span class="current">成果项目库</span>
        </nav>
      </div>
    </div>
    <input
      ref="importInput"
      type="file"
      accept=".xlsx,.xls"
      style="display: none"
      @change="handleImport"
    />
    <ProjectsStats :stats="stats" />
    <ProjectsTable
      :tabs="tabs"
      :records="records"
      :active-tab="activeTab"
      :search-keyword="searchKeyword"
      @update:activeTab="activeTab = $event"
      @update:searchKeyword="searchKeyword = $event"
    />
  </main>
</template>

<style scoped>
.projects-page {
  --projects-primary: #781010;
  --projects-primary-hover: #5a0c0c;
  --projects-bg-body: #f9fafb;
  --projects-bg-surface: #ffffff;
  --projects-border: #eaecf0;
  --projects-text-main: #101828;
  --projects-text-secondary: #475467;
  --projects-text-tertiary: #98a2b3;

  background-color: var(--projects-bg-body);
  color: var(--projects-text-main);
  min-height: 100vh;
  padding-bottom: 3.5rem;
}

.projects-container {
  max-width: 1280px;
}

.projects-breadcrumb-wrap {
  padding: 0.5rem 0 1.5rem;
}

.projects-breadcrumb {
  display: flex;
  align-items: center;
  gap: 0.45rem;
  font-size: 0.95rem;
  color: #6b7280;
}

.projects-breadcrumb a {
  color: #6b7280;
  text-decoration: none;
}

.projects-breadcrumb a:hover {
  color: var(--projects-primary);
}

.projects-breadcrumb .current {
  color: var(--projects-text-main);
  font-weight: 800;
}
</style>
