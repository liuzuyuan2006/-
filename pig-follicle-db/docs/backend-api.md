# 后端API文档

## 目录

1. [项目架构](#项目架构)
2. [实体类说明](#实体类说明)
3. [API接口详解](#api接口详解)
4. [数据库设计](#数据库设计)
5. [业务逻辑](#业务逻辑)
6. [配置说明](#配置说明)

---

## 项目架构

### 分层架构

```
┌─────────────────────────────────────┐
│         Controller 层               │  ← 接收请求，返回响应
│    (PigController,                  │
│     FollicleRecordController)       │
├─────────────────────────────────────┤
│          Service 层                 │  ← 业务逻辑处理
│    (PigService,                     │
│     FollicleRecordService)          │
├─────────────────────────────────────┤
│         Repository 层               │  ← 数据访问
│    (PigRepository,                  │
│     FollicleRecordRepository)       │
├─────────────────────────────────────┤
│           Entity 层                 │  ← 数据模型
│    (Pig, FollicleRecord,            │
│     DatabaseCategory)               │
└─────────────────────────────────────┘
```

### 技术栈

| 技术 | 版本 | 用途 |
|------|------|------|
| Spring Boot | 3.2.x | 应用框架 |
| Spring Data JPA | 3.2.x | 数据访问 |
| H2 Database | 2.x | 开发数据库 |
| MySQL | 8.x | 生产数据库 |
| Lombok | 1.18.x | 代码简化 |
| Maven | 3.8.x | 构建工具 |

---

## 实体类说明

### 1. Pig（母猪实体）

**类路径：** `com.pigfollicle.db.entity.Pig`

**字段说明：**

| 字段名 | 类型 | 约束 | 说明 |
|--------|------|------|------|
| id | Long | PK, Auto | 主键ID |
| pigNo | String | Not Null, Unique | 母猪编号 |
| breed | String | - | 品种 |
| birthDate | LocalDate | - | 出生日期 |
| parity | Integer | - | 胎次 |
| category | String | - | 类别（后备/经产） |
| status | String | - | 状态 |
| createTime | LocalDateTime | Auto | 创建时间 |
| updateTime | LocalDateTime | Auto | 更新时间 |

**代码示例：**
```java
@Entity
@Table(name = "pigs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String pigNo;
    
    private String breed;
    private LocalDate birthDate;
    private Integer parity;
    private String category;
    private String status;
    
    @Column(name = "create_time")
    private LocalDateTime createTime;
    
    @Column(name = "update_time")
    private LocalDateTime updateTime;
    
    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
        updateTime = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }
}
```

---

### 2. FollicleRecord（卵泡记录实体）

**类路径：** `com.pigfollicle.db.entity.FollicleRecord`

**字段说明：**

| 字段名 | 类型 | 约束 | 说明 |
|--------|------|------|------|
| id | Long | PK, Auto | 主键ID |
| pigId | Long | FK | 母猪ID |
| category | String | Not Null | 数据库类别 |
| stage | String | Not Null | 发育阶段 |
| stageName | String | - | 阶段名称 |
| follicleSize | String | - | 卵泡直径 |
| description | String | - | 描述 |
| imageUrl | String | - | 图片URL |
| checkDate | LocalDate | - | 检查日期 |
| checkTime | String | - | 检查时间（上午/下午/晚上） |
| notes | String | - | 备注 |
| createTime | LocalDateTime | Auto | 创建时间 |

**关联关系：**
```java
@ManyToOne
@JoinColumn(name = "pig_id", insertable = false, updatable = false)
private Pig pig;
```

---

### 3. DatabaseCategory（数据库类别枚举）

**类路径：** `com.pigfollicle.db.entity.DatabaseCategory`

**类别定义：**

| 代码 | 名称 | 说明 |
|------|------|------|
| NATURAL_CYCLE | 后备母猪自然发情周期 | 21天完整周期 |
| LACTATION_WEANING | 经产母猪哺乳期及断奶后 | 哺乳期+断奶后 |
| BATCH_GILT | 批次化后备母猪 | 停喂烯丙孕素后 |
| BATCH_SOW | 批次化经产母猪断奶后 | 断奶后批次化处理 |
| COMPARISON | 卵泡影像与解剖学对比 | B超与解剖对比 |

---

## API接口详解

### 基础信息

- **基础URL**：`http://localhost:8080/api`
- **数据格式**：JSON
- **字符编码**：UTF-8

### 响应格式

**成功响应：**
```json
{
  "code": 200,
  "message": "success",
  "data": { }
}
```

**错误响应：**
```json
{
  "code": 500,
  "message": "错误信息",
  "data": null
}
```

---

### 母猪管理接口

#### 1. 获取所有母猪列表

**请求信息：**
- **URL**：`/pigs`
- **方法**：GET
- **参数**：无

**响应示例：**
```json
[
  {
    "id": 1,
    "pigNo": "P001",
    "breed": "长白",
    "birthDate": "2023-01-15",
    "parity": 2,
    "category": "经产",
    "status": "正常",
    "createTime": "2024-01-01T10:00:00"
  },
  {
    "id": 2,
    "pigNo": "P002",
    "breed": "大白",
    "birthDate": "2023-03-20",
    "parity": 0,
    "category": "后备",
    "status": "正常",
    "createTime": "2024-01-02T10:00:00"
  }
]
```

**业务逻辑：**
```java
@GetMapping
public ResponseEntity<List<Pig>> getAllPigs() {
    return ResponseEntity.ok(pigService.findAll());
}
```

---

#### 2. 根据ID获取母猪详情

**请求信息：**
- **URL**：`/pigs/{id}`
- **方法**：GET
- **参数**：
  - `id` (Path Variable): 母猪ID

**响应示例：**
```json
{
  "id": 1,
  "pigNo": "P001",
  "breed": "长白",
  "birthDate": "2023-01-15",
  "parity": 2,
  "category": "经产",
  "status": "正常",
  "createTime": "2024-01-01T10:00:00",
  "updateTime": "2024-01-01T10:00:00"
}
```

**业务逻辑：**
```java
@GetMapping("/{id}")
public ResponseEntity<Pig> getPigById(@PathVariable Long id) {
    return pigService.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
}
```

---

#### 3. 创建母猪记录

**请求信息：**
- **URL**：`/pigs`
- **方法**：POST
- **Content-Type**：application/json

**请求体：**
```json
{
  "pigNo": "P003",
  "breed": "杜洛克",
  "birthDate": "2023-06-01",
  "parity": 0,
  "category": "后备",
  "status": "正常"
}
```

**响应示例：**
```json
{
  "id": 3,
  "pigNo": "P003",
  "breed": "杜洛克",
  "birthDate": "2023-06-01",
  "parity": 0,
  "category": "后备",
  "status": "正常",
  "createTime": "2024-01-10T14:30:00",
  "updateTime": "2024-01-10T14:30:00"
}
```

**业务逻辑：**
```java
@PostMapping
public ResponseEntity<Pig> createPig(@RequestBody Pig pig) {
    return ResponseEntity.ok(pigService.save(pig));
}
```

---

#### 4. 更新母猪信息

**请求信息：**
- **URL**：`/pigs/{id}`
- **方法**：PUT
- **参数**：
  - `id` (Path Variable): 母猪ID

**请求体：**
```json
{
  "pigNo": "P001",
  "breed": "长白",
  "parity": 3,
  "status": "妊娠"
}
```

**响应示例：**
```json
{
  "id": 1,
  "pigNo": "P001",
  "breed": "长白",
  "parity": 3,
  "status": "妊娠",
  "updateTime": "2024-01-10T15:00:00"
}
```

---

#### 5. 删除母猪记录

**请求信息：**
- **URL**：`/pigs/{id}`
- **方法**：DELETE
- **参数**：
  - `id` (Path Variable): 母猪ID

**响应：** HTTP 204 No Content

---

### 卵泡记录接口

#### 1. 获取所有卵泡记录

**请求信息：**
- **URL**：`/follicle-records`
- **方法**：GET

**响应示例：**
```json
[
  {
    "id": 1,
    "pigId": 1,
    "category": "NATURAL_CYCLE",
    "stage": "D5",
    "stageName": "发情周期第5天",
    "follicleSize": "6-7mm",
    "description": "优势卵泡继续发育",
    "imageUrl": "/images/1_5.jpg",
    "checkDate": "2024-01-05",
    "checkTime": "上午"
  }
]
```

---

#### 2. 根据ID获取记录详情

**请求信息：**
- **URL**：`/follicle-records/{id}`
- **方法**：GET

---

#### 3. 获取指定母猪的所有记录

**请求信息：**
- **URL**：`/follicle-records/pig/{pigId}`
- **方法**：GET
- **参数**：
  - `pigId` (Path Variable): 母猪ID

**业务逻辑：**
```java
@GetMapping("/pig/{pigId}")
public ResponseEntity<List<FollicleRecord>> getRecordsByPigId(@PathVariable Long pigId) {
    return ResponseEntity.ok(follicleRecordService.findByPigId(pigId));
}
```

---

#### 4. 按类别查询记录

**请求信息：**
- **URL**：`/follicle-records/category/{category}`
- **方法**：GET
- **参数**：
  - `category` (Path Variable): 类别代码

**类别代码说明：**
- `NATURAL_CYCLE` - 后备母猪自然发情周期
- `LACTATION_WEANING` - 经产母猪哺乳期及断奶后
- `BATCH_GILT` - 批次化后备母猪
- `BATCH_SOW` - 批次化经产母猪断奶后
- `COMPARISON` - 卵泡影像与解剖学对比

**响应示例：**
```json
[
  {
    "id": 1,
    "pigId": 1,
    "category": "NATURAL_CYCLE",
    "stage": "D1",
    "stageName": "发情周期第1天",
    "follicleSize": "-",
    "description": "成熟卵泡破裂排卵，黄体开始形成",
    "imageUrl": "/images/1_1.jpg",
    "checkDate": "2024-01-01",
    "checkTime": "上午"
  },
  {
    "id": 2,
    "pigId": 1,
    "category": "NATURAL_CYCLE",
    "stage": "D2",
    "stageName": "发情周期第2天",
    "follicleSize": "-",
    "description": "黄体内液体减少，黄体开始发育",
    "imageUrl": "/images/1_2.jpg",
    "checkDate": "2024-01-02",
    "checkTime": "上午"
  }
]
```

---

#### 5. 创建卵泡记录

**请求信息：**
- **URL**：`/follicle-records`
- **方法**：POST

**请求体：**
```json
{
  "pigId": 1,
  "category": "NATURAL_CYCLE",
  "stage": "D10",
  "stageName": "发情周期第10天",
  "follicleSize": "3-4mm",
  "description": "小卵泡继续发育",
  "imageUrl": "/images/1_10.jpg",
  "checkDate": "2024-01-10",
  "checkTime": "上午",
  "notes": "正常发育"
}
```

---

#### 6. 更新卵泡记录

**请求信息：**
- **URL**：`/follicle-records/{id}`
- **方法**：PUT

---

#### 7. 删除卵泡记录

**请求信息：**
- **URL**：`/follicle-records/{id}`
- **方法**：DELETE

---

## 数据库设计

### 表结构

#### pigs（母猪表）

```sql
CREATE TABLE pigs (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    pig_no VARCHAR(50) NOT NULL UNIQUE COMMENT '母猪编号',
    breed VARCHAR(50) COMMENT '品种',
    birth_date DATE COMMENT '出生日期',
    parity INT COMMENT '胎次',
    category VARCHAR(50) COMMENT '类别',
    status VARCHAR(50) COMMENT '状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_pig_no (pig_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='母猪信息表';
```

#### follicle_records（卵泡记录表）

```sql
CREATE TABLE follicle_records (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    pig_id BIGINT NOT NULL COMMENT '母猪ID',
    category VARCHAR(100) NOT NULL COMMENT '数据库类别',
    stage VARCHAR(50) NOT NULL COMMENT '发育阶段',
    stage_name VARCHAR(100) COMMENT '阶段名称',
    follicle_size VARCHAR(50) COMMENT '卵泡直径',
    description TEXT COMMENT '描述',
    image_url VARCHAR(500) COMMENT '图片URL',
    check_date DATE COMMENT '检查日期',
    check_time VARCHAR(20) COMMENT '检查时间',
    notes TEXT COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (pig_id) REFERENCES pigs(id),
    INDEX idx_pig_id (pig_id),
    INDEX idx_category (category),
    INDEX idx_stage (stage)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='卵泡发育记录表';
```

### ER图

```
┌─────────────┐         ┌─────────────────────┐
│    pigs     │         │  follicle_records   │
├─────────────┤         ├─────────────────────┤
│ PK id       │◄───────│ FK pig_id           │
│    pig_no   │   1:N   │    category         │
│    breed    │         │    stage            │
│    parity   │         │    follicle_size    │
│    ...      │         │    image_url        │
└─────────────┘         │    ...              │
                        └─────────────────────┘
```

---

## 业务逻辑

### 数据初始化

**DataInitializer.java**

应用启动时自动执行，检查数据库是否为空，如果为空则插入默认数据。

```java
@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private PigRepository pigRepository;
    
    @Autowired
    private FollicleRecordRepository follicleRecordRepository;
    
    @Override
    public void run(String... args) {
        // 检查是否已有数据
        if (pigRepository.count() == 0) {
            // 初始化示例母猪数据
            initSamplePigs();
        }
        
        if (follicleRecordRepository.count() == 0) {
            // 初始化示例卵泡记录
            initSampleRecords();
        }
    }
}
```

### 服务层逻辑

#### PigService

```java
@Service
public class PigService {
    
    @Autowired
    private PigRepository pigRepository;
    
    public List<Pig> findAll() {
        return pigRepository.findAll();
    }
    
    public Optional<Pig> findById(Long id) {
        return pigRepository.findById(id);
    }
    
    public Pig save(Pig pig) {
        return pigRepository.save(pig);
    }
    
    public void deleteById(Long id) {
        pigRepository.deleteById(id);
    }
}
```

#### FollicleRecordService

```java
@Service
public class FollicleRecordService {
    
    @Autowired
    private FollicleRecordRepository recordRepository;
    
    public List<FollicleRecord> findAll() {
        return recordRepository.findAll();
    }
    
    public List<FollicleRecord> findByPigId(Long pigId) {
        return recordRepository.findByPigId(pigId);
    }
    
    public List<FollicleRecord> findByCategory(String category) {
        return recordRepository.findByCategory(category);
    }
    
    public FollicleRecord save(FollicleRecord record) {
        return recordRepository.save(record);
    }
}
```

---

## 配置说明

### application.yml

```yaml
spring:
  application:
    name: pig-follicle-db
  
  # 数据源配置
  datasource:
    # H2内存数据库（开发环境）
    url: jdbc:h2:mem:pigfollicledb
    driver-class-name: org.h2.Driver
    username: sa
    password: 
    
    # MySQL配置（生产环境）
    # url: jdbc:mysql://localhost:3306/pig_follicle_db?useSSL=false&serverTimezone=UTC
    # driver-class-name: com.mysql.cj.jdbc.Driver
    # username: root
    # password: your_password
  
  # JPA配置
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.H2Dialect
        # dialect: org.hibernate.dialect.MySQL8Dialect
        format_sql: true
  
  # H2控制台（开发环境）
  h2:
    console:
      enabled: true
      path: /h2-console

# 服务器配置
server:
  port: 8080
  servlet:
    context-path: /

# 日志配置
logging:
  level:
    com.pigfollicle.db: DEBUG
    org.springframework.web: INFO
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"
```

### CORS配置

```java
@Configuration
public class CorsConfig {
    
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                    .allowedOrigins("http://localhost:3002")
                    .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                    .allowedHeaders("*")
                    .allowCredentials(true);
            }
        };
    }
}
```

---

## 异常处理

### 全局异常处理器

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleEntityNotFound(EntityNotFoundException e) {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 404);
        response.put("message", e.getMessage());
        response.put("data", null);
        return ResponseEntity.status(404).body(response);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGenericException(Exception e) {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 500);
        response.put("message", "服务器内部错误");
        response.put("data", null);
        return ResponseEntity.status(500).body(response);
    }
}
```

---

## 测试示例

### 使用curl测试API

```bash
# 获取所有母猪
curl http://localhost:8080/api/pigs

# 创建母猪
curl -X POST http://localhost:8080/api/pigs \
  -H "Content-Type: application/json" \
  -d '{"pigNo":"P001","breed":"长白","parity":2}'

# 获取卵泡记录
curl http://localhost:8080/api/follicle-records/category/NATURAL_CYCLE

# 创建卵泡记录
curl -X POST http://localhost:8080/api/follicle-records \
  -H "Content-Type: application/json" \
  -d '{
    "pigId": 1,
    "category": "NATURAL_CYCLE",
    "stage": "D5",
    "follicleSize": "6-7mm",
    "description": "优势卵泡继续发育"
  }'
```
