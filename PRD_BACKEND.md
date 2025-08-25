# 灶边记后端服务 - 产品需求文档 (PRD)

## 项目概述

### 产品定位
灶边记后端服务是一个基于Spring Boot的RESTful API服务，为灶边记2.0移动应用提供完整的后端支持，实现从本地菜谱管理工具到社区化智能厨房助手的升级。

### 核心价值
- 提供稳定可靠的API服务
- 支持用户管理和身份认证
- 实现菜谱的全生命周期管理
- 构建社区化分享平台
- 提供智能推荐算法支持

## 技术架构

### 技术栈
- **框架**: Spring Boot 3.2.0
- **数据库**: MySQL 8.0
- **安全**: Spring Security + JWT
- **构建工具**: Maven
- **Java版本**: 17

### 系统架构
```
Frontend (Flutter) 
    ↓ HTTP/HTTPS
Backend API (Spring Boot)
    ↓ JDBC
Database (MySQL)
    ↓ 
File Storage (Local/Cloud)
```

## 功能模块

### 🟢 已实现功能 (V1.0)

#### 1. 用户管理模块
- **用户注册**: 支持用户名、邮箱注册
- **用户登录**: JWT身份认证
- **用户信息**: 基础用户资料管理

**API接口**:
```
POST /api/auth/register  # 用户注册
POST /api/auth/login     # 用户登录
```

#### 2. 菜谱管理模块
- **菜谱CRUD**: 创建、读取、更新、删除菜谱
- **菜谱搜索**: 基于标题和描述的关键词搜索
- **菜谱分类**: 支持标签分类
- **菜谱互动**: 点赞、收藏功能

**API接口**:
```
GET    /api/recipes           # 获取公开菜谱列表
GET    /api/recipes/{id}      # 获取菜谱详情
POST   /api/recipes           # 创建菜谱
PUT    /api/recipes/{id}      # 更新菜谱
DELETE /api/recipes/{id}      # 删除菜谱
GET    /api/recipes/search    # 搜索菜谱
GET    /api/recipes/trending  # 获取热门菜谱
POST   /api/recipes/{id}/like # 点赞菜谱
POST   /api/recipes/{id}/collect # 收藏菜谱
```

#### 3. 数据模型
- **用户模型**: 用户基础信息、统计数据
- **菜谱模型**: 菜谱详情、食材、步骤
- **关联模型**: 点赞、收藏关系

### 🟡 待实现功能 (V2.0)

#### 1. 图片管理模块 🔄
**优先级**: P0

**功能描述**:
- 图片上传和存储
- 图片压缩和优化
- 多图片支持
- 图片访问权限控制

**待开发API**:
```
POST   /api/upload/image      # 上传图片
GET    /api/images/{id}       # 获取图片
DELETE /api/images/{id}       # 删除图片
POST   /api/images/compress   # 压缩图片
```

**技术实现**:
- 本地文件存储 + 云存储备份
- 图片格式转换和压缩
- CDN加速支持

#### 2. 社区功能模块 🔄
**优先级**: P0

**功能描述**:
- 用户关注系统
- 评论系统
- 菜谱分享机制
- 社区内容审核

**待开发API**:
```
POST   /api/users/follow      # 关注用户
DELETE /api/users/follow      # 取消关注
GET    /api/users/{id}/followers # 获取粉丝列表
GET    /api/users/{id}/following # 获取关注列表

POST   /api/recipes/{id}/comments    # 发表评论
GET    /api/recipes/{id}/comments    # 获取评论列表
PUT    /api/comments/{id}            # 更新评论
DELETE /api/comments/{id}            # 删除评论

POST   /api/recipes/{id}/share       # 分享菜谱
POST   /api/recipes/{id}/report      # 举报菜谱
```

**数据模型扩展**:
```java
// 关注关系
@Entity
public class UserFollow {
    private Long followerId;
    private Long followingId;
    private LocalDateTime createdAt;
}

// 评论
@Entity
public class Comment {
    private String content;
    private User author;
    private Recipe recipe;
    private LocalDateTime createdAt;
}
```

#### 3. 智能推荐模块 🔄
**优先级**: P1

**功能描述**:
- 基于食材的菜谱推荐
- 个性化推荐算法
- 热门内容推荐
- 推荐效果统计

**待开发API**:
```
GET  /api/recommendations/ingredients  # 基于食材推荐
GET  /api/recommendations/personal     # 个性化推荐
GET  /api/recommendations/trending     # 热门推荐
POST /api/recommendations/feedback     # 推荐反馈
```

**算法设计**:
```java
@Service
public class RecommendationService {
    // 食材匹配推荐
    public List<Recipe> recommendByIngredients(List<String> ingredients);
    
    // 协同过滤推荐
    public List<Recipe> recommendByUserBehavior(Long userId);
    
    // 内容推荐
    public List<Recipe> recommendByContent(Long userId);
}
```

#### 4. 食材管理模块 🔄
**优先级**: P1

**功能描述**:
- 用户食材库管理
- 食材过期提醒
- 购物清单生成
- 食材营养信息

**待开发API**:
```
GET    /api/ingredients           # 获取用户食材列表
POST   /api/ingredients           # 添加食材
PUT    /api/ingredients/{id}      # 更新食材
DELETE /api/ingredients/{id}      # 删除食材
GET    /api/ingredients/expiring  # 获取即将过期食材
POST   /api/shopping-list         # 生成购物清单
```

**数据模型**:
```java
@Entity
public class UserIngredient {
    private String name;
    private String category;
    private LocalDate expiryDate;
    private String unit;
    private Double quantity;
    private User owner;
}
```

#### 5. 营养分析模块 🔄
**优先级**: P2

**功能描述**:
- 菜谱营养成分计算
- 用户营养摄入统计
- 健康建议推荐
- 营养目标设定

**待开发API**:
```
GET  /api/nutrition/recipe/{id}    # 获取菜谱营养信息
GET  /api/nutrition/user/stats     # 获取用户营养统计
POST /api/nutrition/goals          # 设置营养目标
GET  /api/nutrition/suggestions    # 获取营养建议
```

#### 6. 消息通知模块 🔄
**优先级**: P2

**功能描述**:
- 系统消息推送
- 用户互动通知
- 邮件通知服务
- 消息历史管理

**待开发API**:
```
GET    /api/notifications         # 获取通知列表
POST   /api/notifications/read    # 标记已读
DELETE /api/notifications/{id}    # 删除通知
POST   /api/notifications/settings # 通知设置
```

### 🔴 未来扩展功能 (V3.0+)

#### 1. AI功能增强
- 图片识别食材
- 智能菜谱生成
- 语音交互支持
- 个性化营养师

#### 2. 商业化功能
- 会员系统
- 付费内容
- 广告投放
- 电商集成

#### 3. 数据分析
- 用户行为分析
- 内容质量评估
- 推荐效果优化
- 业务数据报表

## 开发计划

### 第一阶段 (当前 - 2个月)
- [x] 基础用户系统
- [x] 菜谱CRUD功能
- [x] 基础搜索功能
- [ ] 图片上传管理
- [ ] 用户关注系统

### 第二阶段 (2-4个月)
- [ ] 评论系统
- [ ] 智能推荐算法
- [ ] 食材管理
- [ ] 消息通知系统

### 第三阶段 (4-6个月)
- [ ] 营养分析功能
- [ ] 高级搜索和筛选
- [ ] 数据统计和分析
- [ ] 性能优化

## 数据库设计

### 核心表结构
```sql
-- 用户表
users (id, username, email, password, avatar, bio, created_at, ...)

-- 菜谱表
recipes (id, title, description, author_id, created_at, ...)

-- 菜谱食材表
recipe_ingredients (id, recipe_id, name, amount, unit)

-- 菜谱步骤表
recipe_steps (id, recipe_id, step_number, description)

-- 用户关注表
user_follows (id, follower_id, following_id, created_at)

-- 评论表
recipe_comments (id, user_id, recipe_id, content, created_at)

-- 用户食材表
user_ingredients (id, user_id, name, quantity, expiry_date)
```

## 性能指标

### 响应时间要求
- API响应时间 < 200ms
- 数据库查询时间 < 100ms
- 图片上传时间 < 5s

### 并发处理能力
- 支持1000+并发用户
- 数据库连接池优化
- 缓存策略实施

### 可用性要求
- 系统可用性 > 99.5%
- 数据备份和恢复
- 故障自动切换

## 安全设计

### 身份认证
- JWT令牌机制
- 密码加密存储
- 登录失败限制

### 数据安全
- SQL注入防护
- XSS攻击防护
- 敏感数据加密

### API安全
- 请求频率限制
- 参数验证
- 权限控制

## 部署架构

### 开发环境
- 本地MySQL数据库
- 本地文件存储
- 开发调试配置

### 生产环境
- 云数据库集群
- CDN文件存储
- 负载均衡配置
- 监控告警系统

## 监控和运维

### 日志管理
- 应用日志记录
- 错误日志追踪
- 性能日志分析

### 监控指标
- 系统资源监控
- API调用统计
- 用户行为分析

### 备份策略
- 数据库定期备份
- 文件存储备份
- 配置文件备份

## 总结

灶边记后端服务将分阶段实现从基础功能到智能化社区平台的完整升级。当前V1.0版本已实现核心的用户管理和菜谱管理功能，为后续功能扩展奠定了坚实基础。

**项目优势**:
- 模块化设计，易于扩展
- RESTful API标准
- 完善的安全机制
- 高性能数据库设计

**发展目标**:
- 构建完整的社区生态
- 实现智能化推荐
- 提供优质的用户体验
- 支持商业化运营