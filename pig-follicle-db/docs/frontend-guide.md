# 前端开发文档

## 目录

1. [项目架构](#项目架构)
2. [页面功能详解](#页面功能详解)
3. [组件说明](#组件说明)
4. [路由配置](#路由配置)
5. [状态管理](#状态管理)
6. [样式规范](#样式规范)

---

## 项目架构

### 技术选型

| 技术 | 版本 | 用途 |
|------|------|------|
| Vue | 3.4.x | 前端框架 |
| Element Plus | 2.5.x | UI组件库 |
| Vue Router | 4.2.x | 路由管理 |
| Vite | 5.4.x | 构建工具 |
| Axios | 1.6.x | HTTP请求 |

### 目录结构

```
frontend/src/
├── assets/              # 静态资源
│   └── vue.svg
├── components/          # 公共组件
│   └── DatabaseCard.vue # 数据库卡片组件
├── router/              # 路由配置
│   └── index.js
├── views/               # 页面视图
│   ├── Home.vue         # 首页
│   ├── FollicleDatabase.vue  # 卵泡发育数据库
│   ├── OriginalDatabase.vue  # 原始数据库展示
│   └── SearchQuery.vue  # 数据查询
├── App.vue              # 根组件
└── main.js              # 入口文件
```

---

## 页面功能详解

### 1. 首页 (Home.vue)

**功能描述：**
平台入口页面，展示数据库概况和快速导航。

**主要内容：**
- 平台标题和简介
- 数据库分类卡片展示（5大类别）
- 快速入口按钮
- 技术特点和优势介绍
- 底部统计信息

**交互逻辑：**
- 点击分类卡片跳转到对应数据库页面
- 点击"进入数据库"按钮跳转到卵泡发育数据库
- 点击"数据查询"按钮跳转到查询页面

**数据结构：**
```javascript
const categories = [
  {
    id: 1,
    title: '后备母猪自然发情周期',
    description: '展示21天完整发情周期的卵泡发育过程',
    icon: 'Calendar',
    count: 24
  },
  // ... 其他分类
]
```

---

### 2. 卵泡发育数据库 (FollicleDatabase.vue)

**功能描述：**
核心数据展示页面，以卡片形式展示各发育阶段的B超影像。

**页面布局：**
```
┌─────────────────────────────────────────────┐
│  标题区域：批次化母猪卵泡发育B超影像数据库          │
├──────────────┬──────────────────────────────┤
│              │                              │
│  左侧分类    │      右侧内容区域             │
│  导航列表    │                              │
│              │  ┌────────────────────────┐  │
│  • 分类1     │  │  类别介绍文本           │  │
│  • 分类2     │  └────────────────────────┘  │
│  • 分类3     │                              │
│  • 分类4     │  ┌─────┐ ┌─────┐ ┌─────┐    │
│  • 分类5     │  │卡片1│ │卡片2│ │卡片3│    │
│              │  └─────┘ └─────┘ └─────┘    │
│              │                              │
│              │  ┌─────┐ ┌─────┐ ┌─────┐    │
│              │  │卡片4│ │卡片5│ │卡片6│    │
│              │  └─────┘ └─────┘ └─────┘    │
│              │                              │
└──────────────┴──────────────────────────────┘
```

**核心功能：**
1. **分类切换**：左侧列表点击切换不同数据库类别
2. **数据展示**：右侧网格布局展示阶段卡片
3. **图片预览**：点击卡片图片放大查看
4. **响应式布局**：自适应不同屏幕尺寸

**数据结构：**
```javascript
const databaseData = {
  '1': {
    title: '后备母猪自然发情周期的卵泡B超影像',
    intro: '到达初情期的后备母猪...',
    data: [
      {
        stage: 'D1',
        description: '成熟卵泡破裂排卵...',
        follicleSize: '-',
        image: '/images/1_1.jpg'
      },
      // ... 更多阶段
    ]
  }
  // ... 其他分类
}
```

**交互流程：**
```
用户点击左侧分类
    ↓
触发 selectCategory(categoryId)
    ↓
更新 currentCategory
    ↓
根据 categoryId 获取对应数据
    ↓
重新渲染右侧内容区域
    ↓
展示该分类下的所有阶段卡片
```

---

### 3. 原始数据库展示 (OriginalDatabase.vue)

**功能描述：**
完整复刻原网页内容和格式，提供传统的数据展示方式。

**页面结构：**
```
┌─────────────────────────────────────────────┐
│  标题：批次化母猪卵泡发育B超影像数据库            │
├─────────────────────────────────────────────┤
│  引言部分（项目背景介绍）                        │
├─────────────────────────────────────────────┤
│  标签导航栏：                                  │
│  [分类1] [分类2] [分类3] [分类4] [分类5]       │
├─────────────────────────────────────────────┤
│  内容区域（根据选中标签显示不同内容）：            │
│                                              │
│  分类标题                                     │
│  分类描述                                     │
│                                              │
│  阶段1    阶段2    阶段3    阶段4             │
│  [图片]   [图片]   [图片]   [图片]            │
│  描述     描述     描述     描述              │
│                                              │
│  阶段5    阶段6    阶段7    阶段8             │
│  [图片]   [图片]   [图片]   [图片]            │
│  描述     描述     描述     描述              │
│                                              │
├─────────────────────────────────────────────┤
│  定时输精技术介绍部分                          │
└─────────────────────────────────────────────┘
```

**核心功能：**
1. **标签切换**：顶部标签栏切换5大数据库类别
2. **完整展示**：展示每个类别的所有阶段数据
3. **对比展示**：解剖学对比类别左右并排展示
4. **技术介绍**：底部展示定时输精技术说明

**数据结构：**
```javascript
const sections = [
  { title: '后备母猪自然发情周期' },
  { title: '经产母猪哺乳期及断奶后' },
  { title: '批次化后备母猪' },
  { title: '批次化经产母猪断奶后' },
  { title: '卵泡影像与解剖学对比' }
]

const naturalCycleData = [
  { stage: 'D1', description: '...', image: '/images/1_1.jpg' },
  // ...
]

const comparisonData = [
  {
    type: '中小卵泡',
    description: '...',
    ultrasoundImage: '/images/jp1.jpg',
    anatomyImage: '/images/b_pic1.jpg'
  },
  // ...
]
```

**交互流程：**
```
用户点击顶部标签
    ↓
触发 activeSection = index
    ↓
Vue条件渲染显示对应template
    ↓
展示该分类的完整数据
    ↓
用户点击图片
    ↓
Element Plus Image组件放大预览
```

---

### 4. 数据查询 (SearchQuery.vue)

**功能描述：**
提供数据检索功能，支持多条件组合查询。

**页面布局：**
```
┌─────────────────────────────────────────────┐
│  标题：数据查询                                │
├─────────────────────────────────────────────┤
│  查询条件区域：                                │
│  ┌─────────────┐ ┌─────────────┐             │
│  │ 母猪编号    │ │ 数据库类别  │             │
│  └─────────────┘ └─────────────┘             │
│  ┌─────────────┐ ┌─────────────┐             │
│  │ 开始日期    │ │ 结束日期    │             │
│  └─────────────┘ └─────────────┘             │
│  ┌─────────────┐                             │
│  │ 卵泡直径范围 │                             │
│  └─────────────┘                             │
│           [重置] [查询]                       │
├─────────────────────────────────────────────┤
│  查询结果表格：                                │
│  ┌────┬────────┬────────┬──────┬────────┐   │
│  │编号│母猪编号│发育阶段│卵泡直径│检查日期│   │
│  ├────┼────────┼────────┼──────┼────────┤   │
│  │ 1  │ P001   │ D5     │ 6mm  │ ...    │   │
│  │ 2  │ P002   │ D6     │ 7mm  │ ...    │   │
│  └────┴────────┴────────┴──────┴────────┘   │
│           [上一页] 第1页/共5页 [下一页]        │
└─────────────────────────────────────────────┘
```

**核心功能：**
1. **条件筛选**：支持母猪编号、类别、日期、直径范围筛选
2. **表格展示**：分页展示查询结果
3. **操作按钮**：查看详情、编辑、删除
4. **数据导出**：支持导出Excel

---

## 组件说明

### DatabaseCard.vue

**用途：**
展示单个卵泡发育阶段的卡片组件。

**Props：**
```javascript
{
  stage: String,        // 阶段名称，如 "D1"
  description: String,  // 阶段描述
  follicleSize: String, // 卵泡直径，如 "6-7mm"
  image: String         // 图片路径
}
```

**使用示例：**
```vue
<template>
  <DatabaseCard
    stage="D5"
    description="优势卵泡继续发育"
    follicleSize="6-7mm"
    image="/images/1_5.jpg"
  />
</template>
```

**样式特点：**
- 圆角卡片设计
- 悬浮阴影效果
- 图片自适应容器
- 文字信息清晰展示

---

## 路由配置

### 路由定义

```javascript
// router/index.js
const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home,
    meta: { title: '首页' }
  },
  {
    path: '/follicle',
    name: 'FollicleDatabase',
    component: FollicleDatabase,
    meta: { title: '卵泡发育数据库' }
  },
  {
    path: '/original',
    name: 'OriginalDatabase',
    component: OriginalDatabase,
    meta: { title: '原始数据库展示' }
  },
  {
    path: '/search',
    name: 'SearchQuery',
    component: SearchQuery,
    meta: { title: '数据查询' }
  }
]
```

### 导航守卫

```javascript
router.beforeEach((to, from, next) => {
  if (to.meta.title) {
    document.title = to.meta.title + ' - 批次化母猪卵泡发育B超影像数据库'
  }
  next()
})
```

---

## 状态管理

### 当前状态方案

本项目采用组件内部状态管理，未使用Pinia或Vuex。

**状态分布：**
- 每个页面组件管理自己的数据状态
- 通过props向子组件传递数据
- 通过事件向父组件通信

### 状态示例

```javascript
// FollicleDatabase.vue
const currentCategory = ref('1')  // 当前选中的分类
const loading = ref(false)         // 加载状态

// OriginalDatabase.vue
const activeSection = ref(0)       // 当前激活的标签页
```

---

## 样式规范

### 颜色规范

```css
:root {
  /* 主题色 */
  --primary-color: #667eea;
  --secondary-color: #764ba2;
  
  /* 文字颜色 */
  --text-primary: #303133;
  --text-regular: #606266;
  --text-secondary: #909399;
  
  /* 背景颜色 */
  --bg-primary: #ffffff;
  --bg-secondary: #f5f7fa;
  
  /* 边框颜色 */
  --border-color: #e4e7ed;
}
```

### 布局规范

**容器宽度：**
- 最大宽度：1400px
- 居中显示：margin: 0 auto
- 内边距：padding: 20px

**响应式断点：**
```css
/* 移动端 */
@media (max-width: 768px) {
  /* 单列布局 */
}

/* 平板 */
@media (min-width: 769px) and (max-width: 1024px) {
  /* 两列布局 */
}

/* 桌面 */
@media (min-width: 1025px) {
  /* 多列布局 */
}
```

### 组件样式

**卡片样式：**
```css
.stage-card {
  background: #f5f7fa;
  border-radius: 8px;
  overflow: hidden;
  transition: transform 0.3s, box-shadow 0.3s;
}

.stage-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 24px rgba(0,0,0,0.15);
}
```

**按钮样式：**
```css
.nav-tab.active {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
}
```

---

## API调用示例

### 获取母猪列表

```javascript
import axios from 'axios'

const getPigs = async () => {
  try {
    const response = await axios.get('/api/pigs')
    return response.data
  } catch (error) {
    console.error('获取母猪列表失败:', error)
    throw error
  }
}
```

### 获取卵泡记录

```javascript
const getFollicleRecords = async (category) => {
  try {
    const response = await axios.get(`/api/follicle-records/category/${category}`)
    return response.data
  } catch (error) {
    console.error('获取卵泡记录失败:', error)
    throw error
  }
}
```

---

## 开发注意事项

1. **图片路径**：所有图片存放在 `public/images/` 目录，引用时使用 `/images/xxx.jpg`
2. **跨域配置**：开发环境已配置代理，生产环境需要Nginx反向代理
3. **组件复用**：DatabaseCard组件可在多个页面复用
4. **性能优化**：大数据列表使用虚拟滚动或分页加载
5. **错误处理**：API调用需要添加try-catch错误处理
