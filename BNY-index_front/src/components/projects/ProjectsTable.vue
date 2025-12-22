<script setup>
const props = defineProps({
  tabs: {
    type: Array,
    default: () => []
  },
  records: {
    type: Array,
    default: () => []
  },
  activeTab: {
    type: String,
    default: ''
  },
  searchKeyword: {
    type: String,
    default: ''
  }
})

const emit = defineEmits(['update:activeTab', 'update:searchKeyword'])

const setActive = (tabId) => {
  emit('update:activeTab', tabId)
}

const updateSearch = (event) => {
  emit('update:searchKeyword', event.target.value)
}
</script>

<template>
  <section class="projects-table">
    <div class="container projects-container">
      <div class="projects-panel">
        <div class="toolbar">
          <div class="tabs">
            <button
              v-for="tab in props.tabs"
              :key="tab.id"
              type="button"
              class="tab-btn"
              :class="{ active: tab.id === props.activeTab }"
              @click="setActive(tab.id)"
            >
              {{ tab.label }}
            </button>
          </div>
          <div class="search-container">
            <svg class="search-icon" viewBox="0 0 24 24" aria-hidden="true">
              <circle cx="11" cy="11" r="8" />
              <line x1="21" y1="21" x2="16.65" y2="16.65" />
            </svg>
            <input
              type="text"
              class="search-input"
              placeholder="搜索标题、期刊、作者..."
              aria-label="搜索成果"
              :value="props.searchKeyword"
              @input="updateSearch"
            />
          </div>
        </div>

        <div class="table-wrapper">
          <table>
            <thead>
              <tr>
                <th style="width: 40%">成果标题 / 期刊</th>
                <th style="width: 15%">级别类型</th>
                <th style="width: 15%">发表日期</th>
                <th style="width: 20%">作者信息</th>
                <th style="width: 10%; text-align: right;">操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-if="!props.records.length">
                <td colspan="5" class="empty-cell">暂无数据</td>
              </tr>
              <tr v-for="record in props.records" :key="record.id">
                <td>
                  <div class="cell-main">{{ record.title }}</div>
                  <div class="cell-sub">{{ record.journal }}</div>
                </td>
                <td>
                  <span class="badge" :class="record.badgeClass">{{ record.badge }}</span>
                </td>
                <td>{{ record.date }}</td>
                <td>
                  <div class="avatar-group">
                    <div class="avatar-circle">{{ record.authorInitial }}</div>
                    <span>{{ record.author }}</span>
                  </div>
                </td>
                <td class="align-right">
                  <button class="btn-link" type="button">详情</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </section>
</template>

<style scoped>
.projects-table {
  padding-bottom: 3.5rem;
}

.projects-container {
  max-width: 1280px;
}

.projects-panel {
  background: var(--projects-bg-surface);
  border: 1px solid var(--projects-border);
  border-radius: 12px;
  box-shadow: 0 1px 3px rgba(16, 24, 40, 0.05);
  overflow: hidden;
}

.toolbar {
  padding: 20px 24px;
  border-bottom: 1px solid var(--projects-border);
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 1rem;
  flex-wrap: wrap;
}

.tabs {
  display: inline-flex;
  background: #f2f4f7;
  padding: 4px;
  border-radius: 8px;
  gap: 4px;
  flex-wrap: wrap;
}

.tab-btn {
  padding: 8px 16px;
  font-size: 0.85rem;
  font-weight: 600;
  color: #667085;
  border-radius: 6px;
  transition: all 0.2s ease;
  background: transparent;
}

.tab-btn.active {
  background: #fff;
  color: var(--projects-text-main);
  box-shadow: 0 1px 3px rgba(16, 24, 40, 0.1);
}

.search-container {
  position: relative;
  flex: 1;
  max-width: 320px;
  min-width: 220px;
}

.search-input {
  width: 100%;
  height: 40px;
  padding-left: 36px;
  padding-right: 12px;
  border: 1px solid #d0d5dd;
  border-radius: 8px;
  font-size: 0.9rem;
  outline: none;
  transition: border-color 0.2s ease;
}

.search-input:focus {
  border-color: var(--projects-primary);
}

.search-icon {
  position: absolute;
  left: 10px;
  top: 50%;
  transform: translateY(-50%);
  width: 16px;
  height: 16px;
  color: #98a2b3;
  fill: none;
  stroke: currentColor;
  stroke-width: 2;
  stroke-linecap: round;
  stroke-linejoin: round;
}

.table-wrapper {
  overflow-x: auto;
}

table {
  width: 100%;
  border-collapse: collapse;
  min-width: 760px;
}

th {
  text-align: left;
  padding: 16px 24px;
  background: #f9fafb;
  color: var(--projects-text-secondary);
  font-size: 0.75rem;
  font-weight: 600;
  text-transform: uppercase;
  letter-spacing: 0.05em;
  border-bottom: 1px solid var(--projects-border);
}

td {
  padding: 20px 24px;
  border-bottom: 1px solid var(--projects-border);
  color: var(--projects-text-secondary);
  vertical-align: middle;
}

tr:last-child td {
  border-bottom: none;
}

tr:hover td {
  background: #fafafa;
}

.cell-main {
  font-family: var(--font-serif);
  font-size: 1.05rem;
  color: var(--projects-text-main);
  font-weight: 600;
  margin-bottom: 4px;
}

.cell-sub {
  font-size: 0.85rem;
  color: #667085;
}

.badge {
  display: inline-flex;
  align-items: center;
  padding: 4px 10px;
  border-radius: 16px;
  font-size: 0.75rem;
  font-weight: 600;
  line-height: 1;
}

.badge--red {
  background: #fef3f2;
  color: #b42318;
  border: 1px solid #fecdca;
}

.badge--blue {
  background: #eff8ff;
  color: #175cd3;
  border: 1px solid #b2ddff;
}

.badge--gray {
  background: #f2f4f7;
  color: #344054;
  border: 1px solid #e4e7ec;
}

.avatar-group {
  display: flex;
  align-items: center;
  gap: 8px;
}

.avatar-circle {
  width: 28px;
  height: 28px;
  border-radius: 50%;
  background: #f2f4f7;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 0.75rem;
  font-weight: 600;
  color: #475467;
  border: 1px solid #fff;
  box-shadow: 0 0 0 1px #e4e7ec;
}

.btn-link {
  color: #475467;
  font-weight: 600;
  font-size: 0.85rem;
}

.btn-link:hover {
  color: var(--projects-primary);
  text-decoration: underline;
}

.align-right {
  text-align: right;
}

.empty-cell {
  text-align: center;
  color: var(--projects-text-tertiary);
  padding: 2rem 1.5rem;
}

@media (max-width: 768px) {
  .search-container {
    max-width: 100%;
  }
}
</style>
