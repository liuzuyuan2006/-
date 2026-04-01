# 批次化母猪卵泡发育B超影像数据库查询平台 - 前端

基于 Vue3 + Element Plus 开发的猪发情数据库查询平台前端项目。

## 技术栈

- **Vue 3** - 渐进式 JavaScript 框架
- **Vue Router 4** - 官方路由管理器
- **Element Plus** - 基于 Vue 3 的组件库
- **Vite** - 下一代前端构建工具
- **Sass** - CSS 预处理器

## 项目结构

```
frontend/
├── public/                 # 静态资源
├── src/
│   ├── assets/            # 资源文件（图片、样式等）
│   ├── components/        # 公共组件
│   ├── router/            # 路由配置
│   ├── views/             # 页面视图
│   │   ├── Home.vue       # 首页
│   │   ├── FollicleDatabase.vue  # 卵泡发育数据库
│   │   └── SearchQuery.vue       # 数据查询
│   ├── App.vue            # 根组件
│   └── main.js            # 入口文件
├── index.html             # HTML 模板
├── package.json           # 项目依赖
├── vite.config.js         # Vite 配置
└── README.md              # 项目说明
```

## 功能模块

### 1. 首页 (Home)
- 平台介绍和欢迎信息
- 功能模块快捷入口
- 数据库概览统计
- 数据库分类时间线展示

### 2. 卵泡发育数据库 (FollicleDatabase)
- 五大数据库分类导航：
  - 后备母猪自然发情周期
  - 经产母猪哺乳期及断奶后
  - 批次化后备母猪
  - 批次化经产母猪断奶后
  - 卵泡影像与解剖学对比
- 详细的卵泡发育阶段数据表格
- 卵泡直径可视化标签
- 数据详情弹窗展示

### 3. 数据查询 (SearchQuery)
- 多维度查询条件：
  - 数据库类型筛选
  - 发育阶段筛选
  - 卵泡直径范围筛选
  - 关键词搜索
- 查询结果分页展示
- 数据对比功能（最多4条）
- 数据导出功能

## 安装和运行

### 安装依赖

```bash
cd frontend
npm install
```

### 开发环境运行

```bash
npm run dev
```

访问 http://localhost:3000

### 生产环境构建

```bash
npm run build
```

构建后的文件位于 `dist` 目录。

## 后端接口配置

在 `vite.config.js` 中配置代理：

```javascript
server: {
  proxy: {
    '/api': {
      target: 'http://localhost:8080',  // Spring Boot 后端地址
      changeOrigin: true,
      rewrite: (path) => path.replace(/^\/api/, '')
    }
  }
}
```

## 数据说明

当前版本使用模拟数据展示，后续可对接 Spring Boot 后端 API 获取真实数据。

数据库包含以下分类：
1. **后备母猪自然发情周期** - D1-D21 完整发情周期数据
2. **经产母猪哺乳期及断奶后** - 哺乳期和断奶期卵泡发育数据
3. **批次化后备母猪** - 停喂烯丙孕素后的卵泡发育数据
4. **批次化经产母猪断奶后** - 批次化处理后的卵泡发育数据
5. **卵泡影像与解剖学对比** - B超影像与解剖学特征对比数据

## 浏览器支持

- Chrome >= 80
- Firefox >= 75
- Safari >= 13
- Edge >= 80

## 开发团队

基于中国农业大学与北京市农林科学院畜牧兽医研究所联合团队的研究数据开发。
