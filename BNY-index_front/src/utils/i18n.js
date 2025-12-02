import { useLocaleStore } from '@/stores/locale'

const dict = {
  zh: {
    common: {
      home: '首页',
      poems: '诗文',
      poemArchive: '诗文典藏',
      quotesArchive: '名句典藏',
      poetsArchive: '诗人索引',
      classicsArchive: '古今典籍',
      landscapes: '浙东胜景',
      viewCountUnit: '次浏览',
      loadMorePoems: '加载更多诗文...',
      viewMore: '查看更多',
      tags: '分类标签',
      keywords: '本诗关键词索引',
      like: '点赞',
      liked: '已点赞',
      collect: '收藏',
      collected: '已收藏',
      copy: '复制',
      copySuccess: '已复制诗文',
      copyFail: '复制失败，请手动复制',
      report: '纠错反馈',
      loading: '加载中...',
      noData: '暂无数据'
    },
    poem: {
      createdAtLabel: '创作于：',
      notes: '注释笺注',
      background: '写作背景',
      relatedSpots: '相关景点'
    },
    poet: {
      bio: '生平事迹',
      style: '文学风格',
      works: '代表作品',
      viewAllWorks: '查看收录的全部 {count} 首作品',
      tags: '标签'
    },
    classics: {
      summary: '典籍提要',
      featured: '收录名篇',
      featuredNote: '精选展示',
      searchFull: '全文检索',
      downloadCatalog: '目录下载',
      morePoems: '加载更多诗文...',
      edition: '版本档案',
      contributors: '本集收录名家',
      meta: {
        year: '成书年代',
        volumes: '卷数',
        poetCount: '收录诗人',
        poemCount: '收录诗作',
        versionType: '版本类型',
        institute: '收藏机构',
        font: '字体',
        status: '状态'
      }
    }
  },
  en: {
    common: {
      home: 'Home',
      poems: 'Poems',
      poemArchive: 'Poem Archive',
      quotesArchive: 'Quotes Archive',
      poetsArchive: 'Poets',
      classicsArchive: 'Classics',
      landscapes: 'Landscapes',
      viewCountUnit: 'views',
      loadMorePoems: 'Load more poems...',
      viewMore: 'View more',
      tags: 'Tags',
      keywords: 'Keywords',
      like: 'Like',
      liked: 'Liked',
      collect: 'Collect',
      collected: 'Collected',
      copy: 'Copy',
      copySuccess: 'Poem copied',
      copyFail: 'Copy failed, please copy manually',
      report: 'Report issue',
      loading: 'Loading...',
      noData: 'No data'
    },
    poem: {
      createdAtLabel: 'Written at: ',
      notes: 'Notes & Commentary',
      background: 'Background',
      relatedSpots: 'Related Spots'
    },
    poet: {
      bio: 'Biography',
      style: 'Literary Style',
      works: 'Representative Works',
      viewAllWorks: 'View all {count} works',
      tags: 'Tags'
    },
    classics: {
      summary: 'Summary',
      featured: 'Featured Poems',
      featuredNote: 'Selected highlights',
      searchFull: 'Full-text Search',
      downloadCatalog: 'Download Catalog',
      morePoems: 'Load more poems...',
      edition: 'Edition Profile',
      contributors: 'Contributing Poets',
      meta: {
        year: 'Year',
        volumes: 'Volumes',
        poetCount: 'Poets Included',
        poemCount: 'Poems Included',
        versionType: 'Edition',
        institute: 'Institution',
        font: 'Type',
        status: 'Status'
      }
    }
  }
}

function get(obj, path, fallback) {
  const parts = path.split('.')
  let cur = obj
  for (const p of parts) {
    if (cur && Object.prototype.hasOwnProperty.call(cur, p)) {
      cur = cur[p]
    } else {
      return fallback
    }
  }
  return cur ?? fallback
}

export function useI18n() {
  const { locale } = useLocaleStore()

  const t = (key, fallback = '') => {
    const currentDict = dict[locale.value] || dict.zh
    return get(currentDict, key, fallback || get(dict.zh, key, key))
  }

  return { t, locale }
}
