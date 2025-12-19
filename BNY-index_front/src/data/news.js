const categoryLabels = {
  research: '项目研究',
  academic: '学术交流',
  service: '社会服务',
  competition: '竞赛回顾',
  field: '实地考察',
  featured: '精选'
}

export const newsStories = [
  {
    id: 'poetry-road',
    type: 'research',
    badge: 'AI & GIS',
    status: '已发布',
    title: '重走浙东唐诗之路：数字化时空地图正式发布',
    description: '400 余位唐代诗人游历路线数字化，GeoAI 与历史考据结合的时空地图上线。',
    date: '2025年11月20日',
    year: '2025',
    image:
      'https://images.unsplash.com/photo-1544377193-33dcf4d68fb5?q=80&w=1932&auto=format&fit=crop',
    tags: ['数字人文', 'GIS'],
    cta: '阅读详情',
    location: '浙江·杭州',
    author: '北宫南苑 GIS 组'
  },
  {
    id: 1,
    type: 'field',
    badge: '文化保留',
    status: '进行中',
    title: '石佛寺实地考察与文献整理',
    description:
      '北宫南苑团队深入经兴石佛寺，对石窟进行影像归档与园林结构数字化，探人工开采与自然景观的共生关系。',
    date: '2025年10月5日',
    year: '2025',
    image: '/img/主页3.jpg',
    tags: ['田野调查', 'GIS'],
    cta: '查看详情 →',
    location: '浙江·绍兴'
  },
  {
    id: 2,
    type: 'service',
    badge: '地方诗文 · 口述历史',
    status: '进行中',
    title: '浙东千年：声音博物馆计划启动',
    description:
      '我们正在建立一个开放的声音数据库，收录流失在民间的珍贵越剧唱段录音及方言吟诵的唐诗作品。',
    date: '2025年11月8日',
    year: '2025',
    image:
      'https://images.unsplash.com/photo-1516546453855-7d0904f36aa8?q=80&w=2070&auto=format&fit=crop',
    tags: ['声纹采集', '口述历史'],
    cta: '查看详情 →',
    location: '浙江·宁波'
  },
  {
    id: 3,
    type: 'academic',
    badge: '学术会议',
    status: '进行中',
    title: '2025 数字人文与区域文化研讨会',
    description:
      '邀请来自斯坦福大学、浙江大学的学者，共同探讨 AI 技术在古籍修复与文化遗产传播中的应用前景。',
    date: '2025年9月20日',
    year: '2025',
    image:
      'https://images.unsplash.com/photo-1531403009284-440f080d1e12?q=80&w=2070&auto=format&fit=crop',
    tags: ['学术会议', 'AI'],
    cta: '查看详情 →',
    location: '浙江·杭州'
  },
  {
    id: 4,
    type: 'research',
    badge: '建筑扫描',
    status: '进行中',
    title: '宁波天一阁藏书楼的三维点云重建',
    description:
      '运用 LiDAR 技术对亚洲最古老的藏书楼进行毫米级精度的三维存档，为古建修缮提供数据支撑。',
    date: '2025年8月2日',
    year: '2025',
    image:
      'https://images.unsplash.com/photo-1542129524-77c84462945d?q=80&w=2070&auto=format&fit=crop',
    tags: ['LiDAR', '文化遗产'],
    cta: '查看详情 →',
    location: '浙江·宁波'
  },
  {
    id: 5,
    type: 'research',
    badge: '学术发表',
    status: '已结项',
    title: '《浙东唐诗之路文化遗产图录》正式出版',
    description:
      '历时两年的编撰工作完成，系统梳理了诗路沿线的 450 处文化遗存，由中华书局出版发行。',
    date: '2025年7月10日',
    year: '2025',
    image:
      'https://images.unsplash.com/photo-1544377193-33dcf4d68fb5?q=80&w=1932&auto=format&fit=crop',
    tags: ['园林史', '出版物'],
    cta: '阅读样章 →',
    location: '浙江·杭州'
  },
  {
    id: 6,
    type: 'competition',
    badge: '学生作品',
    status: '筹备中',
    title: '暑期实践：寻找消失的古渡口',
    description:
      '2025 年暑期社会实践团队深入姚江流域，寻访了 12 个废弃的古渡口遗址，采集了大量口述史。',
    date: '2025年7月5日',
    year: '2025',
    image:
      'https://images.unsplash.com/photo-1516975080664-ed2fc6a32937?q=80&w=2070&auto=format&fit=crop',
    tags: ['学生实践', '口述史'],
    cta: '查看详情 →',
    location: '浙江·余姚'
  }
]

const detailExtras = {
  'poetry-road': {
    kicker: 'AI & GIS · 数字人文',
    category: '项目研究',
    author: '北宫南苑 GIS 组',
    location: '浙江·杭州',
    date: '2025年11月20日',
    hero:
      'https://images.unsplash.com/photo-1544377193-33dcf4d68fb5?q=80&w=1932&auto=format&fit=crop',
    caption: '图 1：浙东唐诗之路 - 数字化时空演变可视化大屏界面预览',
    lead:
      '历时三年的数据采集与算法模型构建，工作室成功复原了 400 余位唐代诗人游历浙东的路线图。该项目结合了 GeoAI 技术与历史文献考据，首次以动态可视化的形式再现了千年前的山水诗情。',
    body: [
      {
        type: 'p',
        text: '浙东唐诗之路是唐代诗人往来频繁、对唐诗发展产生重大影响的山水人文旅游线路。这条路不仅是一条地理通道，更是一条文化长廊。然而，随着时代的变迁与现代化进程，许多古道、古迹已淹没在荒烟蔓草之中，亟待数字化抢救。'
      },
      {
        type: 'h2',
        text: '01. 核心技术：NLP 与历史地理编码'
      },
      {
        type: 'p',
        text: '本项目采用了自然语言处理 (NLP) 技术对《全唐诗》进行深度挖掘。传统的人工考据耗时耗力，我们开发了基于深度学习的地名实体识别模型，从约 4500 首与浙东相关的诗歌中，自动化提取了地名实体。'
      },
      {
        type: 'p',
        text: '为了解决“古今地名对照”的难题，团队建立了一个包含 12,000 条数据的历史地理字典。例如，将诗中的“越州”、“会稽”统一映射为现代的地理坐标范围，确保了空间数据的准确性。'
      },
      {
        type: 'blockquote',
        text: '“如果不将这些诗句放回到它们诞生的地理空间中去，我们就无法真正理解诗人面对山水时的心境。时空地图，就是连接古今的桥梁。”'
      },
      {
        type: 'p',
        text: '在数据可视化的呈现上，我们放弃了传统的静态地图，转而使用 WebGL 技术开发了三维时空漫游系统。用户可以拖动时间轴，看到不同年份（如盛唐天宝年间 vs 中唐大和年间）诗人活动热力图的动态变化，直观感受历史的脉搏。'
      }
    ],
    attachments: [
      {
        type: 'PDF',
        variant: 'pdf',
        label: '完整技术研究报告.pdf',
        size: '12.5 MB',
        meta: '技术文档',
        href: '#'
      },
      {
        type: 'ZIP',
        variant: 'zip',
        label: 'GIS 矢量数据集 (Shapefile).zip',
        size: '450 MB',
        meta: '空间数据',
        href: '#'
      }
    ],
    nextId: 1
  }
}

export const getCategoryLabel = (type) => categoryLabels[type] || '最新动态'

export const getNewsById = (id) =>
  newsStories.find((item) => String(item.id) === String(id)) || null

export const getNewsDetail = (id) => {
  const base = getNewsById(id) || newsStories[0]
  const extra = detailExtras[String(id)] || detailExtras[String(base?.id)] || {}
  const fallbackBody = [
    {
      type: 'p',
      text: base?.description || '暂无正文内容。'
    }
  ]

  return {
    id: base?.id || id,
    kicker: extra.kicker || base?.badge || '最新动态',
    categoryLabel: extra.category || getCategoryLabel(base?.type),
    title: extra.title || base?.title || '新闻详情',
    date: extra.date || base?.date || '',
    author: extra.author || base?.author || '北宫南苑',
    location: extra.location || base?.location || '',
    hero: extra.hero || base?.image || '',
    caption: extra.caption || base?.title || '',
    lead: extra.lead || base?.description || '',
    body: extra.body && extra.body.length ? extra.body : fallbackBody,
    attachments: extra.attachments || [],
    tags: base?.tags || [],
    nextId: extra.nextId || null
  }
}

export const getNextNews = (currentId) => {
  if (!newsStories.length) return null
  const index = newsStories.findIndex((item) => String(item.id) === String(currentId))
  if (index === -1) return newsStories[0]
  return newsStories[(index + 1) % newsStories.length]
}
