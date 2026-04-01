# 部署配置文档

## 目录

1. [环境要求](#环境要求)
2. [开发环境部署](#开发环境部署)
3. [生产环境部署](#生产环境部署)
4. [Docker部署](#docker部署)
5. [Nginx配置](#nginx配置)
6. [数据库配置](#数据库配置)
7. [常见问题](#常见问题)

---

## 环境要求

### 基础环境

| 软件 | 版本 | 用途 |
|------|------|------|
| Node.js | 18.x+ | 前端运行环境 |
| Java | 17+ | 后端运行环境 |
| Maven | 3.8.x+ | 后端构建工具 |
| MySQL | 8.0.x | 生产数据库 |
| Nginx | 1.20.x+ | Web服务器/反向代理 |

### 系统要求

- **操作系统**：Linux (Ubuntu 20.04+ / CentOS 7+) / Windows Server 2019+
- **内存**：最低 4GB，推荐 8GB+
- **磁盘**：最低 20GB，推荐 50GB+
- **网络**：开放 80/443/8080 端口

---

## 开发环境部署

### 1. 克隆项目

```bash
git clone <repository-url>
cd pig-follicle-db
```

### 2. 后端部署

```bash
# 进入后端目录
cd backend

# 编译打包
mvn clean package -DskipTests

# 运行应用（使用H2内存数据库）
java -jar target/pig-follicle-db-1.0.0.jar

# 或使用Maven直接运行
mvn spring-boot:run
```

**访问地址：**
- API文档：http://localhost:8080/api
- H2控制台：http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:pigfollicledb`
  - User Name: `sa`
  - Password: （留空）

### 3. 前端部署

```bash
# 进入前端目录
cd frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

**访问地址：**
- 前端页面：http://localhost:3002

### 4. 开发环境架构

```
┌─────────────────┐      ┌─────────────────┐
│   浏览器        │      │   浏览器        │
│  localhost:3002 │◄────►│  localhost:8080 │
└────────┬────────┘      └────────┬────────┘
         │                        │
         │  1. 页面请求            │  3. API请求
         │  2. 静态资源            │  4. JSON响应
         ▼                        ▼
┌─────────────────────────────────────────┐
│           开发服务器                     │
│  ┌──────────────┐  ┌─────────────────┐  │
│  │  Vite Dev    │  │  Spring Boot    │  │
│  │  Server      │  │  Application    │  │
│  │  Port: 3002  │  │  Port: 8080     │  │
│  └──────────────┘  └─────────────────┘  │
│         │                    │          │
│         ▼                    ▼          │
│  ┌──────────────┐  ┌─────────────────┐  │
│  │  Vue3 App    │  │  H2 Database    │  │
│  │  (Frontend)  │  │  (In-Memory)    │  │
│  └──────────────┘  └─────────────────┘  │
└─────────────────────────────────────────┘
```

---

## 生产环境部署

### 1. 后端部署

#### 1.1 配置MySQL数据库

```bash
# 登录MySQL
mysql -u root -p

# 创建数据库
CREATE DATABASE pig_follicle_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

# 创建用户
CREATE USER 'pigdb'@'localhost' IDENTIFIED BY 'your_password';

# 授权
GRANT ALL PRIVILEGES ON pig_follicle_db.* TO 'pigdb'@'localhost';
FLUSH PRIVILEGES;
```

#### 1.2 修改配置文件

编辑 `backend/src/main/resources/application-prod.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/pig_follicle_db?useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
    driver-class-name: com.mysql.cj.jdbc.Driver
    username: pigdb
    password: your_password
  
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: false
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MySQL8Dialect

server:
  port: 8080

logging:
  level:
    com.pigfollicle.db: INFO
  file:
    name: /var/log/pig-follicle-db/application.log
```

#### 1.3 打包部署

```bash
# 进入后端目录
cd backend

# 使用生产环境配置打包
mvn clean package -DskipTests -Dspring.profiles.active=prod

# 创建部署目录
mkdir -p /opt/pig-follicle-db

# 复制JAR包
cp target/pig-follicle-db-1.0.0.jar /opt/pig-follicle-db/

# 创建启动脚本
cat > /opt/pig-follicle-db/start.sh << 'EOF'
#!/bin/bash
java -jar -Dspring.profiles.active=prod /opt/pig-follicle-db/pig-follicle-db-1.0.0.jar > /var/log/pig-follicle-db/app.log 2>&1 &
echo $! > /var/run/pig-follicle-db.pid
EOF

chmod +x /opt/pig-follicle-db/start.sh

# 创建停止脚本
cat > /opt/pig-follicle-db/stop.sh << 'EOF'
#!/bin/bash
if [ -f /var/run/pig-follicle-db.pid ]; then
    kill $(cat /var/run/pig-follicle-db.pid)
    rm /var/run/pig-follicle-db.pid
fi
EOF

chmod +x /opt/pig-follicle-db/stop.sh

# 创建systemd服务
cat > /etc/systemd/system/pig-follicle-db.service << 'EOF'
[Unit]
Description=Pig Follicle Database Backend
After=syslog.target

[Service]
User=www-data
Group=www-data
WorkingDirectory=/opt/pig-follicle-db
ExecStart=/usr/bin/java -jar -Dspring.profiles.active=prod pig-follicle-db-1.0.0.jar
SuccessExitStatus=143
Restart=always
RestartSec=10

[Install]
WantedBy=multi-user.target
EOF

# 启动服务
systemctl daemon-reload
systemctl enable pig-follicle-db
systemctl start pig-follicle-db

# 查看状态
systemctl status pig-follicle-db
```

### 2. 前端部署

#### 2.1 构建生产包

```bash
# 进入前端目录
cd frontend

# 安装依赖
npm install

# 修改生产环境API地址
# 编辑 .env.production 文件：
cat > .env.production << 'EOF'
VITE_API_BASE_URL=http://your-domain.com/api
EOF

# 构建生产包
npm run build
```

#### 2.2 部署到Nginx

```bash
# 创建部署目录
mkdir -p /var/www/pig-follicle-db

# 复制构建文件
cp -r dist/* /var/www/pig-follicle-db/

# 复制图片资源
mkdir -p /var/www/pig-follicle-db/images
cp -r public/images/* /var/www/pig-follicle-db/images/

# 设置权限
chown -R www-data:www-data /var/www/pig-follicle-db
```

### 3. 生产环境架构

```
┌─────────────────────────────────────────────────────────┐
│                      用户浏览器                          │
└──────────────────────┬──────────────────────────────────┘
                       │ HTTPS (443)
                       ▼
┌─────────────────────────────────────────────────────────┐
│                      Nginx                              │
│  ┌─────────────────────────────────────────────────┐   │
│  │  静态资源服务 (Vue3 Frontend)                    │   │
│  │  Location: /                                     │   │
│  │  Root: /var/www/pig-follicle-db                  │   │
│  └─────────────────────────────────────────────────┘   │
│  ┌─────────────────────────────────────────────────┐   │
│  │  API反向代理 (Spring Boot Backend)               │   │
│  │  Location: /api                                  │   │
│  │  Proxy Pass: http://localhost:8080               │   │
│  └─────────────────────────────────────────────────┘   │
└──────────────────────┬──────────────────────────────────┘
                       │
         ┌─────────────┴─────────────┐
         │                           │
         ▼                           ▼
┌─────────────────┐      ┌─────────────────────┐
│  Spring Boot    │      │      MySQL          │
│  Application    │◄────►│   Database          │
│  Port: 8080     │      │   Port: 3306        │
└─────────────────┘      └─────────────────────┘
```

---

## Docker部署

### 1. 创建Dockerfile

**后端Dockerfile：**

```dockerfile
# backend/Dockerfile
FROM openjdk:17-jdk-slim

WORKDIR /app

COPY target/pig-follicle-db-1.0.0.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "-Dspring.profiles.active=prod", "app.jar"]
```

**前端Dockerfile：**

```dockerfile
# frontend/Dockerfile
FROM node:18-alpine as builder

WORKDIR /app
COPY package*.json ./
RUN npm install
COPY . .
RUN npm run build

FROM nginx:alpine
COPY --from=builder /app/dist /usr/share/nginx/html
COPY nginx.conf /etc/nginx/conf.d/default.conf
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
```

### 2. 创建docker-compose.yml

```yaml
version: '3.8'

services:
  mysql:
    image: mysql:8.0
    container_name: pig-follicle-mysql
    environment:
      MYSQL_ROOT_PASSWORD: root_password
      MYSQL_DATABASE: pig_follicle_db
      MYSQL_USER: pigdb
      MYSQL_PASSWORD: your_password
    volumes:
      - mysql_data:/var/lib/mysql
    ports:
      - "3306:3306"
    networks:
      - pig-follicle-network

  backend:
    build: ./backend
    container_name: pig-follicle-backend
    environment:
      SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/pig_follicle_db?useSSL=false&serverTimezone=Asia/Shanghai
      SPRING_DATASOURCE_USERNAME: pigdb
      SPRING_DATASOURCE_PASSWORD: your_password
    ports:
      - "8080:8080"
    depends_on:
      - mysql
    networks:
      - pig-follicle-network

  frontend:
    build: ./frontend
    container_name: pig-follicle-frontend
    ports:
      - "80:80"
    depends_on:
      - backend
    networks:
      - pig-follicle-network

volumes:
  mysql_data:

networks:
  pig-follicle-network:
    driver: bridge
```

### 3. 启动Docker容器

```bash
# 构建并启动
docker-compose up -d --build

# 查看日志
docker-compose logs -f

# 停止服务
docker-compose down

# 停止并删除数据卷
docker-compose down -v
```

---

## Nginx配置

### 1. 基础配置

```nginx
# /etc/nginx/sites-available/pig-follicle-db
server {
    listen 80;
    server_name your-domain.com;
    
    # 日志配置
    access_log /var/log/nginx/pig-follicle-db.access.log;
    error_log /var/log/nginx/pig-follicle-db.error.log;

    # 前端静态资源
    location / {
        root /var/www/pig-follicle-db;
        index index.html;
        try_files $uri $uri/ /index.html;
    }

    # API反向代理
    location /api/ {
        proxy_pass http://localhost:8080/api/;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
        
        # 超时设置
        proxy_connect_timeout 60s;
        proxy_send_timeout 60s;
        proxy_read_timeout 60s;
    }

    # 图片缓存
    location /images/ {
        root /var/www/pig-follicle-db;
        expires 30d;
        add_header Cache-Control "public, immutable";
    }

    # Gzip压缩
    gzip on;
    gzip_types text/plain text/css application/json application/javascript text/xml application/xml application/xml+rss text/javascript;
}
```

### 2. HTTPS配置

```nginx
server {
    listen 80;
    server_name your-domain.com;
    return 301 https://$server_name$request_uri;
}

server {
    listen 443 ssl http2;
    server_name your-domain.com;

    # SSL证书
    ssl_certificate /etc/nginx/ssl/your-domain.com.crt;
    ssl_certificate_key /etc/nginx/ssl/your-domain.com.key;
    ssl_protocols TLSv1.2 TLSv1.3;
    ssl_ciphers HIGH:!aNULL:!MD5;

    # 其他配置与基础配置相同
    # ...
}
```

### 3. 启用配置

```bash
# 创建软链接
ln -s /etc/nginx/sites-available/pig-follicle-db /etc/nginx/sites-enabled/

# 测试配置
nginx -t

# 重载配置
systemctl reload nginx
```

---

## 数据库配置

### 1. MySQL性能优化

```ini
# /etc/mysql/mysql.conf.d/mysqld.cnf

[mysqld]
# 基础设置
character-set-server = utf8mb4
collation-server = utf8mb4_unicode_ci

# 性能优化
innodb_buffer_pool_size = 1G
innodb_log_file_size = 256M
innodb_flush_log_at_trx_commit = 2
query_cache_type = 1
query_cache_size = 64M
max_connections = 200

# 日志设置
slow_query_log = 1
slow_query_log_file = /var/log/mysql/slow.log
long_query_time = 2
```

### 2. 数据备份脚本

```bash
#!/bin/bash
# /opt/backup/backup.sh

BACKUP_DIR="/opt/backup/mysql"
DATE=$(date +%Y%m%d_%H%M%S)
DB_NAME="pig_follicle_db"
DB_USER="pigdb"
DB_PASS="your_password"

# 创建备份目录
mkdir -p $BACKUP_DIR

# 执行备份
mysqldump -u$DB_USER -p$DB_PASS $DB_NAME | gzip > $BACKUP_DIR/${DB_NAME}_${DATE}.sql.gz

# 删除7天前的备份
find $BACKUP_DIR -name "*.sql.gz" -mtime +7 -delete

# 记录日志
echo "[$DATE] Backup completed: ${DB_NAME}_${DATE}.sql.gz" >> $BACKUP_DIR/backup.log
```

**添加定时任务：**
```bash
# 每天凌晨2点执行备份
crontab -e
0 2 * * * /opt/backup/backup.sh
```

---

## 常见问题

### 1. 前端无法访问后端API

**问题现象：** 浏览器控制台显示跨域错误或404

**解决方案：**
```bash
# 1. 检查后端服务是否运行
curl http://localhost:8080/api/pigs

# 2. 检查Nginx反向代理配置
nginx -t

# 3. 检查防火墙设置
ufw allow 8080
```

### 2. 图片无法显示

**问题现象：** 页面图片显示为空白或破损图标

**解决方案：**
```bash
# 1. 检查图片目录权限
ls -la /var/www/pig-follicle-db/images/

# 2. 检查Nginx配置中的图片路径
# 确保 root 指向正确的目录

# 3. 重新复制图片资源
cp -r /path/to/images/* /var/www/pig-follicle-db/images/
chown -R www-data:www-data /var/www/pig-follicle-db/images/
```

### 3. 数据库连接失败

**问题现象：** 后端日志显示数据库连接错误

**解决方案：**
```bash
# 1. 检查MySQL服务状态
systemctl status mysql

# 2. 检查数据库配置
mysql -u pigdb -p -e "SHOW DATABASES;"

# 3. 检查网络连接
telnet localhost 3306

# 4. 检查防火墙
ufw allow 3306
```

### 4. 内存不足

**问题现象：** 应用运行缓慢或崩溃

**解决方案：**
```bash
# 1. 增加JVM内存
java -Xms512m -Xmx2g -jar app.jar

# 2. 增加交换空间
fallocate -l 2G /swapfile
chmod 600 /swapfile
mkswap /swapfile
swapon /swapfile
```

### 5. 日志查看

```bash
# 后端日志
tail -f /var/log/pig-follicle-db/application.log

# Nginx访问日志
tail -f /var/log/nginx/pig-follicle-db.access.log

# Nginx错误日志
tail -f /var/log/nginx/pig-follicle-db.error.log

# MySQL慢查询日志
tail -f /var/log/mysql/slow.log
```

---

## 监控与维护

### 1. 健康检查端点

后端提供健康检查接口：
```bash
curl http://localhost:8080/actuator/health
```

### 2. 性能监控

推荐使用以下工具：
- **Spring Boot Actuator**：应用监控
- **Prometheus + Grafana**：指标收集和可视化
- **Nginx Status**：Web服务器监控

### 3. 定期维护任务

| 任务 | 频率 | 命令/操作 |
|------|------|-----------|
| 数据库备份 | 每日 | 执行backup.sh |
| 日志清理 | 每周 | 清理30天前的日志 |
| 系统更新 | 每月 | apt update && apt upgrade |
| SSL证书续期 | 每3月 | certbot renew |
| 性能检查 | 每季度 | 检查数据库索引和慢查询 |

---

## 联系方式

如有部署问题，请联系技术支持团队。
