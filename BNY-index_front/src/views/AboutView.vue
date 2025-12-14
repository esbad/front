<script setup>
const hero = {
  title: '我们的团队',
  subtitle: '    一群致力于用数字技术重现浙东文化风光、江南历史史论的的研究者、设计师与工程师。本课题组成立于2018年，在张蕊副教授的指导下，各届学者共同在风景园林理论历史研究、设计规划实地项目上留下了大量学术、社会实践的足迹。其中，浙东唐诗之路相关的研究更是层出不穷，涵盖了从风景空间分析、地理信息系统到文化属性与情感投射分析等多个领域。自2024年以来，工作室开始探索数字人文与自然语言处理的交叉领域，致力于将古典诗词、风景名胜与现代科技相结合，推动传统文化的数字化复兴。本网站旨在展示工作室的研究成果、学术动态以及团队成员的风采。将各届学者进行的研究项目融入网站体验、文旅宣传、百姓生活，让学术研究走向广大群。我们欢迎各界人士的关注、交流甚至参与网站上的风景图片贡献或诗文纠错及上传，与我们共同探索数字人文的无限可能。',
  kicker: 'Since 2018',
  image: '../public/img/关于页面工作室合照.jpg'
}

const sections = [
  {
    title: '指导教师',
    badge: { text: 'Faculty', tone: 'red' },
    members: [
      {
        name: '张蕊副教授',
        role: '工作室主任 / 硕士生导师',
        description: '主要研究方向为风景园林理论历史与遗产保护、风景园林规划与设计。课题组研究多在浙东唐诗之路的历史地理考证与数字化复原领域。主持国家社科基金重大项目。',
        avatar: '../public/img/张蕊.jpg'
      },
     
    ]
  },
  {
    title: '历届学者',
    badge: { text: 'Alumni', tone: 'gray' },
    cohorts: [
      {
        title: '2022级',
        members: [
          {
            name: '高宇',
            role: '博士',
            description: '提出基于遥感影像的古道复原方法，完成模型验证与论文发表。',
            avatar: 'https://images.unsplash.com/photo-1544723795-3fb6469f5b39?q=80&w=1974&auto=format&fit=crop'
          },
          {
            name: '沈青禾',
            role: '硕士',
            description: '负责方志文本的命名实体识别与时空标注，推进地名标准化工作。',
            avatar: 'https://images.unsplash.com/photo-1524504388940-b1c1722653e1?q=80&w=1974&auto=format&fit=crop'
          }
        ]
      },
      {
        title: '2021级',
        members: [
          {
            name: '周岚',
            role: '硕士',
            description: '负责“剡溪诗路”数字地图的用户调研与交互优化，提升公众体验。',
            avatar: 'https://images.unsplash.com/photo-1524504388940-b1c1722653e1?q=80&w=1974&auto=format&fit=crop'
          },
          {
            name: '许乐',
            role: '硕士',
            description: '构建了唐诗人物关系网络，完成初版知识图谱并发布开放接口。',
            avatar: 'https://images.unsplash.com/photo-1552374196-c4e7ffc6e126?q=80&w=1974&auto=format&fit=crop'
          }
        ]
      },
      {
        title: '2020级',
        members: [
          {
            name: '林雅',
            role: '硕士',
            description: '主导了“天姥山”三维复原项目的视觉设计，提升了成果的展示效果。',
            avatar: 'https://images.unsplash.com/photo-1544005313-94ddf0286df2?q=80&w=1976&auto=format&fit=crop'
          }
        ]
      },
      {
        title: '2019级',
        members: [
          {
            name: '陈志远',
            role: '硕士',
            description: '完成了《全唐诗》浙东部分的文本清洗与标注，构建了基础语料库。',
            avatar: 'https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?q=80&w=2070&auto=format&fit=crop'
          }
        ]
      },
      {
        title: '2018级',
        members: [
          {
            name: '王晓明',
            role: '博士',
            description: '建立了工作室首个GIS地理信息数据库，奠定了空间分析的基础。',
            avatar: 'https://images.unsplash.com/photo-1438761681033-6461ffad8d80?q=80&w=2070&auto=format&fit=crop'
          }
        ]
      }
    ]
  },
  {
    title: '在校学者',
    badge: { text: 'Current Scholars', tone: 'red' },
    cohorts: [
      {
        title: '2026级',
        members: [
          {
            name: '叶潇',
            role: '博士候选人',
            description: '研究唐代交通网络复原的时空建模，优化古道路径算法。',
            avatar: 'https://images.unsplash.com/photo-1524504388940-b1c1722653e1?q=80&w=1974&auto=format&fit=crop'
          },
          {
            name: '贺琳',
            role: '硕士',
            description: '负责古籍版面分析与版刻特征提取，提升OCR精度。',
            avatar: 'https://images.unsplash.com/photo-1508214751196-bcfd4ca60f91?q=80&w=1974&auto=format&fit=crop'
          }
        ]
      },
      {
        title: '2025级',
        members: [
          {
            name: '章可',
            role: '博士',
            description: '聚焦唐诗声韵学与语音合成，构建吟诵合成实验平台。',
            avatar: 'https://images.unsplash.com/photo-1494790108377-be9c29b29330?q=80&w=1974&auto=format&fit=crop'
          },
          {
            name: '唐一帆',
            role: '硕士',
            description: '负责诗路沿线文物三维扫描与点云清洗，完善数字档案。',
            avatar: 'https://images.unsplash.com/photo-1544723795-3fb6469f5b39?q=80&w=1974&auto=format&fit=crop'
          }
        ]
      },
      {
        title: '2024级',
        members: [
          {
            name: '孙艺心',
            role: '硕士',
            description: '主要负责：文献整理与可视化交互设计。',
            avatar: 'https://images.unsplash.com/photo-1494790108377-be9c29b29330?q=80&w=1974&auto=format&fit=crop'
          }
        ]
      },
      {
        title: '2023级',
        members: [
          {
            name: '钱梦',
            role: '硕士',
            description: '主要负责：古籍OCR识别校对与知识图谱构建。',
            avatar: 'https://images.unsplash.com/photo-1599566150163-29194dcaad36?q=80&w=1974&auto=format&fit=crop'
          },
          {
            name: '赵子龙',
            role: '博士候选人 · 组长',
            description: '主要负责：唐代驿道系统的考证与路径算法优化。',
            avatar: 'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?q=80&w=1974&auto=format&fit=crop'
          }
        ]
      }
    ]
  },
  {
    title: '网页工程师',
    badge: { text: 'Dev Team', tone: 'gray' },
    members: [
      {
        name: '周杰',
        role: 'FullStack Engineer',
        description: '负责前后端架构搭建，API接口开发以及数据库维护。',
        avatar: 'https://images.unsplash.com/photo-1519085360753-af0119f7cbe7?q=80&w=1974&auto=format&fit=crop'
      },
      {
        name: '吴雨',
        role: 'Frontend Engineer',
        description: '负责Vue3组件库开发，交互动效实现以及响应式适配。',
        avatar: 'https://images.unsplash.com/photo-1607990281513-2c110a25bd8c?q=80&w=2034&auto=format&fit=crop'
      },
   
    ]
  }
]

const hasCohorts = (section) => Array.isArray(section.cohorts)
</script>

<template>
  <div class="about-page">
    <section class="hero">
      <div class="hero-image" :style="{ backgroundImage: `url(${hero.image})` }"></div>
      <div class="hero-overlay">
        <div class="container hero-content">
          <p class="hero-kicker">{{ hero.kicker }}</p>
          <h1 class="hero-title">{{ hero.title }}</h1>
          <p class="hero-subtitle">{{ hero.subtitle }}</p>
        </div>
      </div>
    </section>

    <main class="container content">
      <section
        v-for="section in sections"
        :key="section.title"
        class="section-block"
      >
        <div class="section-header">
          <h2 class="section-title">{{ section.title }}</h2>
          <span
            class="badge"
            :class="section.badge.tone === 'red' ? 'badge-red' : 'badge-gray'"
          >
            {{ section.badge.text }}
          </span>
        </div>

        <template v-if="hasCohorts(section)">
          <div class="cohort-scroll">
            <div
              v-for="cohort in section.cohorts"
              :key="cohort.title"
              class="cohort-block"
            >
              <div class="cohort-header">
                <span class="cohort-title">{{ cohort.title }}</span>
              </div>
              <div class="card-grid cohort-grid">
                <article
                  v-for="member in cohort.members"
                  :key="member.name"
                  class="member-card"
                >
                  <div class="member-avatar">
                    <img :src="member.avatar" :alt="member.name" loading="lazy" />
                  </div>
                  <div class="member-info">
                    <h3 class="member-name">{{ member.name }}</h3>
                    <p class="member-role">{{ member.role }}</p>
                    <p class="member-desc">{{ member.description }}</p>
                  </div>
                </article>
              </div>
            </div>
          </div>
        </template>
        <template v-else>
          <div class="card-grid">
            <article
              v-for="member in section.members"
              :key="member.name"
              class="member-card"
            >
              <div class="member-avatar">
                <img :src="member.avatar" :alt="member.name" loading="lazy" />
              </div>
              <div class="member-info">
                <h3 class="member-name">{{ member.name }}</h3>
                <p class="member-role">{{ member.role }}</p>
                <p class="member-desc">{{ member.description }}</p>
              </div>
            </article>
          </div>
        </template>
      </section>
    </main>
  </div>
</template>

<style scoped>
.about-page {
  background-color: #f9f9f7;
}

.hero {
  position: relative;
  height: clamp(320px, 50vw, 500px);
  overflow: hidden;
}

.hero-image {
  position: absolute;
  inset: 0;
  background-size: cover;
  background-position: center;
  transform: scale(1.02);
}

.hero-overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(to top, rgba(46, 45, 41, 0.9) 0%, rgba(46, 45, 41, 0.25) 100%);
  display: flex;
  align-items: flex-end;
  padding-bottom: clamp(1.5rem, 3vw, 3.5rem);
}

.hero-content {
  color: white;
  display: flex;
  flex-direction: column;
  gap: 0.75rem;
  max-width: min(1320px, 95%);
  margin-left: clamp(1.25rem, 6vw, 4rem);
  margin-right: auto;
  transform: translateY(8%);
}

.hero-kicker {
  letter-spacing: 0.2em;
  text-transform: uppercase;
  font-size: 0.75rem;
  font-weight: 800;
  color: rgba(255, 255, 255, 0.8);
}

.hero-title {
  font-family: var(--font-serif);
  font-size: clamp(2.25rem, 4vw, 3.75rem);
  font-weight: 800;
  letter-spacing: -0.03em;
}

.hero-subtitle {
  font-family: var(--font-serif);
  font-size: clamp(0.8rem, 1.2vw, 1.4rem);
  max-width: 140ch;
  color: rgba(255, 255, 255, 0.9);
  line-height: 1.7;
}

.content {
  padding-top: clamp(2rem, 3vw, 3rem);
  padding-bottom: clamp(2rem, 3vw, 3rem);
  display: flex;
  flex-direction: column;
  gap: clamp(2rem, 3vw, 3.5rem);
}

.section-block {
  padding: 0 0 clamp(2rem, 3vw, 3rem);
  border-bottom: 1px solid #e5e7eb;
}

.section-header {
  display: flex;
  align-items: center;
  gap: 0.75rem;
  padding-bottom: 0.75rem;
  margin-bottom: 1.75rem;
}

.section-title {
  font-family: var(--font-serif);
  font-size: 1.75rem;
  font-weight: 800;
  color: var(--stanford-black);
}

.badge {
  display: inline-flex;
  align-items: center;
  gap: 0.4rem;
  padding: 0.25rem 0.6rem;
  border-radius: 999px;
  font-size: 0.7rem;
  font-weight: 800;
  letter-spacing: 0.08em;
  text-transform: uppercase;
}

.badge-red {
  background-color: #fef2f2;
  color: var(--stanford-red);
}

.badge-gray {
  background-color: #f3f4f6;
  color: #4b5563;
}

.card-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 2rem 3rem;
}

.cohort-grid {
  grid-template-columns: repeat(3, minmax(0, 1fr));
}

.cohort-scroll {
  max-height: 380px;
  overflow-y: auto;
  padding-right: 0.6rem;
}

.cohort-scroll::-webkit-scrollbar {
  width: 10px;
}

.cohort-scroll::-webkit-scrollbar-track {
  background: #f1f5f9;
  border-radius: 999px;
}

.cohort-scroll::-webkit-scrollbar-thumb {
  background: rgba(140, 21, 21, 0.35);
  border-radius: 999px;
}

.cohort-scroll::-webkit-scrollbar-thumb:hover {
  background: rgba(140, 21, 21, 0.55);
}

.cohort-block + .cohort-block {
  margin-top: 1.25rem;
  padding-top: 1.25rem;
  border-top: 1px solid #e5e7eb;
}

.cohort-header {
  margin-bottom: 0.75rem;
}

.cohort-title {
  font-family: var(--font-serif);
  font-size: 1rem;
  font-weight: 800;
  color: var(--stanford-black);
  letter-spacing: 0.05em;
}

.member-card {
  display: flex;
  gap: 1rem;
  align-items: center;
  padding-right: 1rem;
}

.member-avatar {
  width: 5rem;
  height: 5rem;
  flex-shrink: 0;
  border-radius: 9999px;
  overflow: hidden;
  background-color: #e5e7eb;
}

.member-avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: all 0.5s ease;
}

.member-info {
  display: flex;
  flex-direction: column;
  gap: 0.4rem;
}

.member-name {
  font-family: var(--font-serif);
  font-size: 1.25rem;
  font-weight: 800;
  color: var(--stanford-black);
}

.member-role {
  font-size: 0.82rem;
  font-weight: 800;
  letter-spacing: 0.05em;
  text-transform: uppercase;
  color: var(--stanford-red);
}

.member-desc {
  font-family: var(--font-serif);
  font-size: 0.95rem;
  color: #4b5563;
  line-height: 1.6;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

@media (max-width: 1023px) {
  .cohort-grid {
    grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
  }

  .cohort-scroll {
    max-height: none;
  }
}

@media (max-width: 768px) {
  .section-header {
    align-items: flex-start;
    flex-direction: column;
  }

  .member-card {
    align-items: center;
  }
}

.section-block:last-child {
  border-bottom: none;
}
</style>
