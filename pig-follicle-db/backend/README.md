# 批次化母猪卵泡发育B超影像数据库 - 后端

基于 Spring Boot 3.x 开发的猪发情数据库查询平台后端服务。

## 技术栈

- **Spring Boot 3.2.0** - 应用框架
- **Spring Data JPA** - 数据持久层
- **H2 Database** - 开发测试数据库
- **MySQL** - 生产环境数据库
- **Lombok** - 代码简化工具
- **Maven** - 项目构建工具

## 项目结构

```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/pigfollicle/db/
│   │   │   ├── config/          # 配置类
│   │   │   ├── controller/      # REST API控制器
│   │   │   ├── entity/          # 数据库实体类
│   │   │   ├── repository/      # 数据访问层
│   │   │   ├── service/         # 业务逻辑层
│   │   │   └── PigFollicleDbApplication.java  # 启动类
│   │   └── resources/
│   │       └── application.yml  # 应用配置
│   └── test/                    # 测试代码
├── pom.xml                      # Maven配置
└── README.md                    # 项目说明
```

## 实体类说明

### 1. Pig (母猪信息)
- `id` - 主键ID
- `pigNumber` - 母猪编号
- `pigType` - 母猪类型 (1-后备母猪, 2-经产母猪)
- `breed` - 品种
- `ageOrParity` - 日龄/胎次
- `weight` - 体重
- `backfatThickness` - 背膘厚度
- `createTime` - 创建时间
- `remark` - 备注

### 2. FollicleRecord (卵泡发育记录)
- `id` - 主键ID
- `pig` - 关联的母猪
- `databaseType` - 数据库类型 (1-5)
- `developmentStage` - 发育阶段
- `leftFollicleCount/Diameter` - 左侧卵泡数量/直径
- `rightFollicleCount/Diameter` - 右侧卵泡数量/直径
- `dominantFollicleDiameter/Count` - 优势卵泡直径/数量
- `corpusLuteumCount` - 黄体数量
- `ovaryLength/Width/Thickness` - 卵巢大小
- `ultrasoundImagePath` - B超影像路径
- `anatomyImagePath` - 解剖学照片路径
- `ovaryMorphology` - 卵巢形态描述
- `follicleMorphology` - 卵泡形态描述

### 3. DatabaseCategory (数据库分类)
- `id` - 主键ID
- `categoryCode` - 分类编码 (1-5)
- `categoryName` - 分类名称
- `description` - 描述
- `recordCount` - 记录数量
- `pigCount` - 母猪数量

## API 接口

### 母猪管理 (/api/pigs)
- `GET /api/pigs` - 获取所有母猪
- `GET /api/pigs/{id}` - 根据ID获取母猪
- `GET /api/pigs/number/{pigNumber}` - 根据编号获取母猪
- `GET /api/pigs/type/{pigType}` - 根据类型获取母猪
- `GET /api/pigs/search?keyword=xxx` - 搜索母猪
- `POST /api/pigs` - 创建母猪
- `PUT /api/pigs/{id}` - 更新母猪
- `DELETE /api/pigs/{id}` - 删除母猪
- `GET /api/pigs/stats/count` - 获取统计信息

### 卵泡记录管理 (/api/follicle-records)
- `GET /api/follicle-records` - 获取所有记录
- `GET /api/follicle-records/{id}` - 根据ID获取记录
- `GET /api/follicle-records/pig/{pigId}` - 根据母猪ID获取记录
- `GET /api/follicle-records/database-type/{databaseType}` - 根据类型获取记录
- `GET /api/follicle-records/search` - 多条件搜索
- `POST /api/follicle-records` - 创建记录
- `POST /api/follicle-records/batch` - 批量创建记录
- `PUT /api/follicle-records/{id}` - 更新记录
- `DELETE /api/follicle-records/{id}` - 删除记录
- `GET /api/follicle-records/stats/count` - 获取统计信息

### 数据库分类管理 (/api/categories)
- `GET /api/categories` - 获取所有分类
- `GET /api/categories/{id}` - 根据ID获取分类
- `GET /api/categories/code/{categoryCode}` - 根据编码获取分类
- `POST /api/categories` - 创建分类
- `PUT /api/categories/{id}` - 更新分类
- `DELETE /api/categories/{id}` - 删除分类
- `POST /api/categories/init` - 初始化默认分类

## 运行方式

### 开发环境

```bash
cd backend
mvn spring-boot:run
```

或

```bash
mvn clean package
java -jar target/db-backend-1.0.0.jar
```

### 生产环境

```bash
mvn clean package -P prod
java -jar -Dspring.profiles.active=prod target/db-backend-1.0.0.jar
```

## 数据库配置

### 开发环境 (H2)
- 内存数据库，自动创建表结构
- H2控制台: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:pigfollicledb`
- 用户名: `sa`
- 密码: (空)

### 生产环境 (MySQL)
修改 `application.yml` 中的数据库连接配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/pigfollicledb?useSSL=false&serverTimezone=Asia/Shanghai
    username: your_username
    password: your_password
```

## 前端对接

前端项目已配置代理，开发时可直接访问：
- 前端: http://localhost:3000
- 后端: http://localhost:8080

所有API接口已配置CORS跨域支持。

## 数据初始化

应用启动时会自动初始化数据库分类数据：
1. 后备母猪自然发情周期
2. 经产母猪哺乳期及断奶后
3. 批次化后备母猪
4. 批次化经产母猪断奶后
5. 卵泡影像与解剖学对比

## 开发团队

基于中国农业大学与北京市农林科学院畜牧兽医研究所联合团队的研究数据开发。
