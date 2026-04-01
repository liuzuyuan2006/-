# 批次化母猪卵泡发育B超影像数据库查询平台

## 项目概述

本项目是一个基于Vue3 + Spring Boot的全栈Web应用，用于展示和管理批次化母猪卵泡发育B超影像数据库。该平台由中国农业大学与北京市农林科学院畜牧兽医研究所联合团队开发，基于300多头母猪响应外源激素的卵巢精细B超影像和解剖学特征关联数据建立影像标准。

### 核心功能

- **卵泡发育数据库展示**：展示5大类母猪卵泡发育B超影像数据
- **原始数据库展示**：完整呈现原网页的所有内容和格式
- **数据查询系统**：支持按条件查询和筛选卵泡发育数据
- **图片预览功能**：支持B超影像的放大预览和对比查看

### 技术栈

**前端技术栈：**
- Vue 3.4.x - 渐进式JavaScript框架
- Element Plus 2.5.x - 基于Vue 3的组件库
- Vue Router 4.2.x - 官方路由管理器
- Vite 5.4.x - 下一代前端构建工具
- Axios - HTTP客户端

**后端技术栈：**
- Spring Boot 3.2.x - 快速应用开发框架
- Spring Data JPA - 数据访问层框架
- H2 Database - 开发环境内存数据库
- MySQL 8.x - 生产环境关系型数据库
- Maven - 项目构建工具

---

## 项目结构

```
pig-follicle-db/
├── frontend/                          # 前端项目目录
│   ├── public/                        # 静态资源目录
│   │   └── images/                    # B超影像图片资源
│   ├── src/
│   │   ├── assets/                    # 静态资源
│   │   ├── components/                # 公共组件
│   │   │   └── DatabaseCard.vue       # 数据库卡片组件
│   │   ├── router/                    # 路由配置
│   │   │   └── index.js               # 路由定义
│   │   ├── views/                     # 页面视图
│   │   │   ├── Home.vue               # 首页
│   │   │   ├── FollicleDatabase.vue   # 卵泡发育数据库
│   │   │   ├── OriginalDatabase.vue   # 原始数据库展示
│   │   │   └── SearchQuery.vue        # 数据查询页面
│   │   ├── App.vue                    # 根组件
│   │   └── main.js                    # 入口文件
│   ├── package.json                   # 依赖配置
│   └── vite.config.js                 # Vite配置
│
├── backend/                           # 后端项目目录
│   ├── src/
│   │   └── main/
│   │       ├── java/com/pigfollicle/db/
│   │       │   ├── config/            # 配置类
│   │       │   │   ├── CorsConfig.java
│   │       │   │   └── DataInitializer.java
│   │       │   ├── controller/        # 控制器层
│   │       │   │   ├── PigController.java
│   │       │   │   └── FollicleRecordController.java
│   │       │   ├── entity/            # 实体类
│   │       │   │   ├── Pig.java
│   │       │   │   ├── FollicleRecord.java
│   │       │   │   └── DatabaseCategory.java
│   │       │   ├── repository/        # 数据访问层
│   │       │   │   ├── PigRepository.java
│   │       │   │   └── FollicleRecordRepository.java
│   │       │   ├── service/           # 业务逻辑层
│   │       │   │   ├── PigService.java
│   │       │   │   └── FollicleRecordService.java
│   │       │   └── PigFollicleDbApplication.java
│   │       └── resources/
│   │           └── application.yml    # 应用配置
│   └── pom.xml                        # Maven配置
│
└── docs/                              # 项目文档目录
    ├── frontend-guide.md              # 前端开发文档
    ├── backend-api.md                 # 后端API文档
    └── deployment.md                  # 部署配置文档
```

---

## 数据库分类

平台包含以下5大类别卵泡发育数据库：

### 1. 后备母猪自然发情周期的卵泡B超影像
- **数据量**：24个发育阶段
- **周期时长**：21天完整发情周期
- **覆盖阶段**：黄体期（D1-D14）和卵泡期（D15-D21）
- **图片资源**：1_1.jpg ~ 1_21-2.jpg

### 2. 经产母猪哺乳期及断奶后自然发情的卵泡B超影像
- **哺乳期数据**：3个阶段（D7, D14, D21）
- **断奶后数据**：7个阶段（断奶D1-D7）
- **图片资源**：dn1.jpg ~ dn8.jpg

### 3. 批次化后备母猪的卵泡发育B超影像
- **数据量**：12个阶段
- **时间范围**：停喂烯丙孕素后D0-D7
- **图片资源**：hsj1.jpg ~ hsj12.jpg

### 4. 批次化经产母猪断奶后的卵泡B超影像
- **数据量**：8个阶段
- **时间范围**：断奶后D1-D5（含上午/下午/晚上）
- **图片资源**：jc1.jpg ~ jc8.jpg

### 5. 批次化后备母猪卵泡B超影像与解剖学特征的对比
- **对比类型**：7种卵泡类型
- **展示方式**：B超影像 + 解剖学特征并排对比
- **图片资源**：jp1.jpg ~ jp7.jpg, b_pic1.jpg ~ b_pic8.jpg

---

## 安装与配置

### 环境要求

- **Node.js**：18.x 或更高版本
- **Java**：17 或更高版本
- **Maven**：3.8.x 或更高版本
- **MySQL**：8.0.x（生产环境）

### 前端安装

```bash
# 进入前端目录
cd frontend

# 安装依赖
npm install

# 开发环境启动
npm run dev

# 生产环境构建
npm run build
```

### 后端安装

```bash
# 进入后端目录
cd backend

# 编译打包
mvn clean package

# 运行应用
java -jar target/pig-follicle-db-1.0.0.jar
```

### 配置文件

**前端配置**（vite.config.js）：
```javascript
export default defineConfig({
  server: {
    port: 3002,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true
      }
    }
  }
})
```

**后端配置**（application.yml）：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/pig_follicle_db
    username: root
    password: your_password
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true

server:
  port: 8080
```

---

## 运行逻辑

### 前端运行流程

1. **应用启动**：Vite开发服务器启动，加载Vue应用
2. **路由初始化**：Vue Router根据URL匹配对应组件
3. **数据加载**：组件挂载时通过Axios调用后端API获取数据
4. **页面渲染**：Element Plus组件渲染数据和图片
5. **用户交互**：响应用户点击、筛选、预览等操作

### 后端运行流程

1. **应用启动**：Spring Boot加载配置，初始化数据源
2. **数据初始化**：DataInitializer检查并插入默认数据
3. **请求处理**：Controller接收HTTP请求，调用Service层
4. **业务处理**：Service层处理业务逻辑，调用Repository
5. **数据访问**：Repository通过JPA操作数据库
6. **响应返回**：Controller封装数据返回JSON响应

---

## 交互逻辑

### 页面导航

```
首页 (/) 
  ├── 卵泡发育数据库 (/follicle) - 卡片式展示
  ├── 原始数据库展示 (/original) - 完整原网页内容
  └── 数据查询 (/search) - 条件筛选查询
```

### 数据展示交互

**卵泡发育数据库页面：**
- 左侧分类列表点击切换数据库类别
- 右侧展示选中类别的所有阶段数据
- 每个阶段卡片包含：阶段名称、图片、描述、卵泡直径
- 图片支持点击放大预览

**原始数据库展示页面：**
- 顶部标签页切换5大数据库类别
- 每个类别展示完整的阶段数据表格
- 解剖学对比展示左右并排图片
- 底部展示定时输精技术介绍

**数据查询页面：**
- 表单输入查询条件（母猪编号、日期范围等）
- 点击查询按钮发送请求
- 表格展示查询结果
- 支持分页和排序

---

## API接口

### 母猪管理接口

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/pigs | 获取所有母猪列表 |
| GET | /api/pigs/{id} | 根据ID获取母猪详情 |
| POST | /api/pigs | 创建新母猪记录 |
| PUT | /api/pigs/{id} | 更新母猪信息 |
| DELETE | /api/pigs/{id} | 删除母猪记录 |

### 卵泡记录接口

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/follicle-records | 获取所有卵泡记录 |
| GET | /api/follicle-records/{id} | 根据ID获取记录详情 |
| GET | /api/follicle-records/pig/{pigId} | 获取指定母猪的所有记录 |
| GET | /api/follicle-records/category/{category} | 按类别查询记录 |
| POST | /api/follicle-records | 创建新记录 |
| PUT | /api/follicle-records/{id} | 更新记录 |
| DELETE | /api/follicle-records/{id} | 删除记录 |

---

## 开发规范

### 前端开发规范

- 使用Composition API编写组件
- 组件名使用大驼峰命名法
- Props使用defineProps定义，添加类型验证
- 样式使用scoped属性限制作用域
- 图片资源统一存放在public/images目录

### 后端开发规范

- 分层架构：Controller -> Service -> Repository
- 实体类使用JPA注解映射数据库表
- 使用Lombok简化代码
- API返回统一使用ResponseEntity封装
- 异常处理使用全局异常处理器

---

## 部署说明

### 开发环境部署

1. 启动后端服务（端口8080）
2. 启动前端开发服务器（端口3002）
3. 访问 http://localhost:3002

### 生产环境部署

1. 前端构建：`npm run build`
2. 将dist目录部署到Nginx
3. 后端打包：`mvn clean package`
4. 部署JAR包到服务器
5. 配置Nginx反向代理到后端服务

---

## 联系方式

- **项目主页**：http://www.batch-pig-follicle.cn
- **技术支持**：中国农业大学 & 北京市农林科学院畜牧兽医研究所
- **资助项目**："十三五"、"十四五"国家重点研发计划

---

## 许可证

本项目仅供学术研究使用，未经授权不得用于商业用途。
