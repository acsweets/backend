# 灶边记后端服务

基于Spring Boot的灶边记后端API服务，为灶边记2.0移动应用提供完整的后端支持，实现从本地菜谱管理工具到社区化智能厨房助手的升级。

📋 **[查看完整PRD文档](./PRD_BACKEND.md)**

## 技术栈

- **框架**: Spring Boot 3.2.0
- **数据库**: MySQL 8.0
- **安全**: Spring Security + JWT
- **构建工具**: Maven
- **Java版本**: 17

## 功能特性

### 已实现功能
- ✅ 用户注册/登录
- ✅ JWT身份认证
- ✅ 菜谱CRUD操作
- ✅ 菜谱搜索
- ✅ 菜谱点赞/收藏
- ✅ 热门菜谱推荐

### 待实现功能 (详见PRD文档)
- 🔄 **图片管理模块** - 图片上传、压缩、多图支持
- 🔄 **社区功能模块** - 用户关注、评论系统、内容分享
- 🔄 **智能推荐模块** - 基于食材推荐、个性化算法
- 🔄 **食材管理模块** - 食材库、过期提醒、购物清单
- 🔄 **营养分析模块** - 营养计算、健康建议
- 🔄 **消息通知模块** - 系统推送、互动通知

## 快速开始

### 环境要求
- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 安装步骤

1. **克隆项目**
   ```bash
   cd C:\project\kitchen_notes\backend
   ```

2. **配置数据库**
   - 创建MySQL数据库
   - 执行 `database_init.sql` 初始化数据库
   - 修改 `application.yml` 中的数据库连接信息

3. **安装依赖**
   ```bash
   mvn clean install
   ```

4. **启动应用**
   ```bash
   mvn spring-boot:run
   ```

5. **访问应用**
   - API地址: http://localhost:8080
   - 健康检查: http://localhost:8080/actuator/health

## API文档

### 认证相关
```
POST /api/auth/register  # 用户注册
POST /api/auth/login     # 用户登录
```

### 菜谱相关
```
GET    /api/recipes           # 获取公开菜谱列表
GET    /api/recipes/{id}      # 获取菜谱详情
POST   /api/recipes           # 创建菜谱 (需要认证)
PUT    /api/recipes/{id}      # 更新菜谱 (需要认证)
DELETE /api/recipes/{id}      # 删除菜谱 (需要认证)
GET    /api/recipes/search    # 搜索菜谱
GET    /api/recipes/trending  # 获取热门菜谱
POST   /api/recipes/{id}/like # 点赞菜谱 (需要认证)
POST   /api/recipes/{id}/collect # 收藏菜谱 (需要认证)
```

## 数据库设计

### 核心表结构
- `users` - 用户表
- `recipes` - 菜谱表
- `recipe_ingredients` - 菜谱食材表
- `recipe_steps` - 菜谱步骤表
- `recipe_likes` - 点赞表
- `recipe_collections` - 收藏表

## 配置说明

### application.yml 主要配置项
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/kitchen_notes
    username: root
    password: your_password
  
jwt:
  secret: your_jwt_secret
  expiration: 86400000  # 24小时
```

## 开发指南

### 项目结构
```
src/main/java/com/kitchennotes/
├── controller/     # 控制器层
├── service/        # 服务层
├── repository/     # 数据访问层
├── model/          # 实体模型
├── dto/            # 数据传输对象
├── config/         # 配置类
├── security/       # 安全相关
└── util/           # 工具类
```

### 代码规范
- 使用驼峰命名法
- 类名首字母大写
- 方法名和变量名首字母小写
- 常量全大写，下划线分隔

## 部署说明

### 生产环境配置
1. 修改数据库连接为生产环境
2. 更换JWT密钥
3. 配置文件上传路径
4. 设置日志级别

### Docker部署 (待完善)
```dockerfile
# Dockerfile示例
FROM openjdk:17-jdk-slim
COPY target/kitchen-notes-backend-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app.jar"]
```

## 项目文档

- 📋 [后端PRD文档](./PRD_BACKEND.md) - 完整的产品需求和功能规划
- 📊 [数据库设计](./database_init.sql) - 数据库表结构和初始数据
- 🚀 [API文档](#api文档) - RESTful API接口说明

## 贡献指南

1. Fork 项目
2. 创建功能分支
3. 提交更改
4. 推送到分支
5. 创建 Pull Request

## 许可证

MIT License

## 联系方式

如有问题，请提交 Issue 或联系开发团队。