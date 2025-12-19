const categoryLabels = {
  research: '项目研究',
  academic: '学术交流',
  service: '社会服务',
  competition: '竞赛回顾',
  field: '实地考察',
  featured: '精选'
}

// 静态示例数据（用于演示 / 离线 fallback）
export const newsStories = [
  {
    id: 'poetry-road',
    type: 'research',
    badge: 'AI & GIS',
    kicker: '唐诗之路 · GIS',
    title: '重走浙东唐诗之路：数字化地图发布',
    summary: '通过 GeoAI 复原 400 余位唐代诗人游历浙东的路线图，再现千年前的山水诗情。',
    cover_image: 'https://images.unsplash.com/photo-1544377193-33dcf4d68fb5?q=80&w=1932&auto=format&fit=crop',
    hero_image: 'https://images.unsplash.com/photo-1544377193-33dcf4d68fb5?q=80&w=1932&auto=format&fit=crop',
    publish_date: '2025-11-20',
    author: '北宫南苑 GIS 组',
    location: '浙江·杭州',
    cta: '阅读详情',
    cta_text: '阅读详情',
    cta_link: '/news/poetry-road',
    attachments: [
      {
        label: '完整技术研究报告.pdf',
        type: 'PDF',
        variant: 'pdf',
        size: '12.5 MB',
        url: '#'
      }
    ],
    content: '<p>正文示例：浙东唐诗之路数字化项目介绍...</p>'
  },
  {
    id: 1,
    type: 'field',
    badge: '文化保留',
    kicker: '田野考察',
    title: '石佛寺实地考察与文献整理',
    summary: '深入绍兴石佛寺，对石宕进行影像归档与园林结构数字化。',
    cover_image: '/img/主页2.jpg',
    hero_image: '/img/主页2.jpg',
    publish_date: '2025-10-15',
    author: '北宫南苑团队',
    location: '浙江·绍兴',
    cta: '查看详情',
    cta_text: '查看详情',
    cta_link: '/news/1',
    attachments: [],
    content: '<p>正文示例：石佛寺考察与整理...</p>'
  },
  {
    id: 2,
    type: 'academic',
    badge: '地方诗文',
    kicker: '口述历史',
    title: '浙东千年：诗文的博物馆',
    summary: '建立开放声音数据库，收录流失在民间的珍贵越剧唱段录音。',
    cover_image: '/img/研究3.avif',
    hero_image: '/img/研究3.avif',
    publish_date: '2025-11-08',
    author: '北宫南苑团队',
    location: '浙江·宁波',
    cta: '阅读详情',
    cta_text: '阅读详情',
    cta_link: '/news/2',
    attachments: [],
    content: '<p>正文示例：浙东诗文的声音博物馆...</p>'
  }
]

export const getCategoryLabel = (type) => categoryLabels[type] || '最新动态'

export const getNewsById = (id) =>
  newsStories.find((item) => String(item.id) === String(id)) || null

export const getNewsDetail = (id) => {
  const base = getNewsById(id) || newsStories[0]
  if (!base) return {}
  return {
    ...base,
    date: base.publish_date || base.date,
    lead: base.summary || base.description,
    hero: base.hero_image || base.cover_image,
    caption: base.caption || '',
    categoryLabel: getCategoryLabel(base.type)
  }
}

export const getNextNews = (currentId) => {
  if (!newsStories.length) return null
  const index = newsStories.findIndex((item) => String(item.id) === String(currentId))
  if (index === -1) return newsStories[0]
  return newsStories[(index + 1) % newsStories.length]
}
