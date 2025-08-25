# 灶边记后端开发指南

## 🚀 快速开始

### VS Code 调试配置

项目已配置完整的 VS Code 开发环境，包含多种启动配置：

#### 启动配置说明

1. **Kitchen Notes - Development** 🔧
   - 开发环境配置
   - 端口: 8080
   - Profile: dev
   - 内存: 256MB-512MB
   - 详细日志输出

2. **Kitchen Notes - Production** 🚀
   - 生产环境配置
   - 端口: 8080
   - Profile: prod
   - 内存: 512MB-1024MB
   - 优化的日志级别

3. **Kitchen Notes - Test** 🧪
   - 测试环境配置
   - 端口: 8081
   - Profile: test
   - 内存: 128MB-256MB
   - 独立测试数据库

4. **Kitchen Notes - Debug** 🐛
   - 调试环境配置
   - 详细的 SQL 日志
   - DEBUG 级别日志
   - 适合问题排查

### 环境配置文件

#### application-dev.yml (开发环境)
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/kitchen_notes
  jpa:
    show-sql: true
logging:
  level:
    com.kitchennotes: DEBUG
```

#### application-prod.yml (生产环境)
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/kitchen_notes_prod
    hikari:
      maximum-pool-size: 20
logging:
  level:
    com.kitchennotes: INFO
  file:
    name: ./logs/kitchen-notes.log
```

#### application-test.yml (测试环境)
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/kitchen_notes_test
  jpa:
    hibernate:
      ddl-auto: create-drop
jwt:
  expiration: 3600000 # 1 hour
```

## 🛠️ 开发工具配置

### VS Code 任务 (Ctrl+Shift+P -> Tasks: Run Task)

- **Maven: Clean** - 清理项目
- **Maven: Compile** - 编译项目
- **Maven: Test** - 运行测试
- **Maven: Package** - 打包项目
- **Spring Boot: Run** - 运行应用
- **Spring Boot: Run Dev** - 开发模式运行
- **Database: Initialize** - 初始化数据库

### 调试步骤

1. **启动调试**
   - 按 `F5` 或点击调试按钮
   - 选择对应的启动配置
   - 应用将在调试模式下启动

2. **设置断点**
   - 在代码行号左侧点击设置断点
   - 支持条件断点和日志断点

3. **调试控制**
   - `F10` - 单步跳过
   - `F11` - 单步进入
   - `Shift+F11` - 单步跳出
   - `F5` - 继续执行

## 📊 环境变量配置

### 开发环境
```bash
SPRING_PROFILES_ACTIVE=dev
DB_USERNAME=root
DB_PASSWORD=password
```

### 生产环境
```bash
SPRING_PROFILES_ACTIVE=prod
DB_USERNAME=your_db_user
DB_PASSWORD=your_db_password
JWT_SECRET=your_jwt_secret
FILE_UPLOAD_DIR=/var/uploads/images/
```

## 🗄️ 数据库配置

### 开发数据库
```sql
CREATE DATABASE kitchen_notes;
```

### 测试数据库
```sql
CREATE DATABASE kitchen_notes_test;
```

### 生产数据库
```sql
CREATE DATABASE kitchen_notes_prod;
```

## 📝 日志配置

### 日志级别
- **TRACE** - 最详细的日志信息
- **DEBUG** - 调试信息
- **INFO** - 一般信息
- **WARN** - 警告信息
- **ERROR** - 错误信息

### 日志文件位置
- 开发环境: 控制台输出
- 生产环境: `./logs/kitchen-notes.log`
- 测试环境: 控制台输出

## 🔧 常用开发命令

### Maven 命令
```bash
# 清理项目
mvn clean

# 编译项目
mvn compile

# 运行测试
mvn test

# 打包项目
mvn package

# 运行应用
mvn spring-boot:run

# 指定 profile 运行
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### 数据库操作
```bash
# 连接数据库
mysql -u root -p

# 导入初始化脚本
mysql -u root -p < database_init.sql

# 备份数据库
mysqldump -u root -p kitchen_notes > backup.sql
```

## 🧪 测试指南

### 单元测试
```bash
# 运行所有测试
mvn test

# 运行特定测试类
mvn test -Dtest=UserServiceTest

# 运行特定测试方法
mvn test -Dtest=UserServiceTest#testCreateUser
```

### API 测试
使用 Postman 或 curl 测试 API：

```bash
# 用户注册
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"test","email":"test@example.com","password":"123456"}'

# 用户登录
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"test","password":"123456"}'
```

## 🚨 故障排查

### 常见问题

1. **数据库连接失败**
   - 检查 MySQL 服务是否启动
   - 验证数据库连接配置
   - 确认数据库用户权限

2. **端口占用**
   - 检查端口是否被占用: `netstat -ano | findstr :8080`
   - 修改配置文件中的端口号

3. **JWT 认证失败**
   - 检查 JWT 密钥配置
   - 验证 Token 是否过期
   - 确认请求头格式正确

4. **文件上传失败**
   - 检查上传目录权限
   - 验证文件大小限制
   - 确认磁盘空间充足

### 调试技巧

1. **启用 SQL 日志**
   ```yaml
   logging:
     level:
       org.hibernate.SQL: DEBUG
       org.hibernate.type.descriptor.sql.BasicBinder: TRACE
   ```

2. **启用安全日志**
   ```yaml
   logging:
     level:
       org.springframework.security: DEBUG
   ```

3. **查看应用健康状态**
   ```bash
   curl http://localhost:8080/actuator/health
   ```

## 📚 开发规范

### 代码规范
- 使用 Google Java Style Guide
- 类名使用 PascalCase
- 方法名和变量名使用 camelCase
- 常量使用 UPPER_SNAKE_CASE

### 提交规范
```
feat: 添加用户注册功能
fix: 修复菜谱搜索bug
docs: 更新API文档
style: 代码格式化
refactor: 重构推荐算法
test: 添加单元测试
chore: 更新依赖版本
```

### 分支规范
- `main` - 主分支
- `develop` - 开发分支
- `feature/xxx` - 功能分支
- `hotfix/xxx` - 热修复分支

## 🔄 持续集成

### GitHub Actions (待配置)
```yaml
name: CI/CD Pipeline
on:
  push:
    branches: [ main, develop ]
  pull_request:
    branches: [ main ]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
    - uses: actions/checkout@v2
    - name: Set up JDK 17
      uses: actions/setup-java@v2
      with:
        java-version: '17'
    - name: Run tests
      run: mvn test
```

---

*本开发指南将随着项目发展持续更新*