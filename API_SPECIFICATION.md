# 灶边记后端 API 规范文档

## 📋 概述

本文档详细描述了灶边记后端服务的所有API接口，包括已实现和待实现的功能。

**基础信息**:
- 基础URL: `http://localhost:8080/api`
- 认证方式: JWT Bearer Token
- 数据格式: JSON
- 字符编码: UTF-8

## 🔐 认证说明

### JWT Token使用
```http
Authorization: Bearer <your-jwt-token>
```

### Token获取
通过登录接口获取JWT Token，Token有效期为24小时。

## 📚 API接口文档

### 🟢 已实现接口

#### 1. 用户认证模块

##### 用户注册
```http
POST /api/auth/register
Content-Type: application/json

{
  "username": "string",
  "email": "string",
  "password": "string"
}
```

**响应示例**:
```json
{
  "message": "User registered successfully!"
}
```

##### 用户登录
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "string",
  "password": "string"
}
```

**响应示例**:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "id": 1,
  "username": "testuser",
  "email": "test@example.com"
}
```

#### 2. 菜谱管理模块

##### 获取公开菜谱列表
```http
GET /api/recipes?page=0&size=10
```

**响应示例**:
```json
{
  "content": [
    {
      "id": 1,
      "title": "宫保鸡丁",
      "description": "经典川菜，麻辣鲜香",
      "images": ["image1.jpg", "image2.jpg"],
      "tags": ["川菜", "下饭菜"],
      "likesCount": 15,
      "collectionsCount": 8,
      "difficulty": "中等",
      "prepTime": 15,
      "cookTime": 10,
      "servings": 2,
      "author": {
        "id": 2,
        "username": "chef_wang"
      },
      "createdAt": "2024-01-15T10:30:00"
    }
  ],
  "totalElements": 50,
  "totalPages": 5,
  "size": 10,
  "number": 0
}
```

##### 获取菜谱详情
```http
GET /api/recipes/{id}
```

**响应示例**:
```json
{
  "id": 1,
  "title": "宫保鸡丁",
  "description": "经典川菜，麻辣鲜香，老少皆宜",
  "images": ["image1.jpg", "image2.jpg"],
  "tags": ["川菜", "下饭菜", "鸡肉"],
  "likesCount": 15,
  "collectionsCount": 8,
  "isPublic": true,
  "difficulty": "中等",
  "prepTime": 15,
  "cookTime": 10,
  "servings": 2,
  "author": {
    "id": 2,
    "username": "chef_wang",
    "avatar": "avatar.jpg"
  },
  "ingredients": [
    {
      "id": 1,
      "name": "鸡胸肉",
      "amount": "300",
      "unit": "克"
    }
  ],
  "steps": [
    {
      "id": 1,
      "stepNumber": 1,
      "description": "鸡胸肉切丁，用料酒、生抽、淀粉腌制15分钟",
      "images": ["step1.jpg"]
    }
  ],
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:30:00"
}
```

##### 创建菜谱
```http
POST /api/recipes
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "string",
  "description": "string",
  "categoryId": 1,
  "images": ["string"],
  "tags": ["string"],
  "difficulty": "简单|中等|困难",
  "prepTime": 15,
  "cookTime": 20,
  "servings": 2,
  "isPublic": true,
  "ingredients": [
    {
      "name": "string",
      "amount": "string",
      "unit": "string"
    }
  ],
  "steps": [
    {
      "stepNumber": 1,
      "description": "string",
      "images": ["string"]
    }
  ]
}
```

##### 更新菜谱
```http
PUT /api/recipes/{id}
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "string",
  "description": "string",
  // ... 其他字段同创建菜谱
}
```

##### 删除菜谱
```http
DELETE /api/recipes/{id}
Authorization: Bearer <token>
```

##### 搜索菜谱
```http
GET /api/recipes/search?keyword=宫保&page=0&size=10
```

##### 获取热门菜谱
```http
GET /api/recipes/trending?limit=10
```

##### 点赞菜谱
```http
POST /api/recipes/{id}/like
Authorization: Bearer <token>
```

##### 收藏菜谱
```http
POST /api/recipes/{id}/collect
Authorization: Bearer <token>
```

### 🟡 待实现接口

#### 3. 图片管理模块

##### 上传图片
```http
POST /api/upload/image
Authorization: Bearer <token>
Content-Type: multipart/form-data

file: <image-file>
```

**响应示例**:
```json
{
  "imageId": "12345",
  "imageUrl": "/images/12345.jpg",
  "originalName": "recipe.jpg",
  "size": 1024000,
  "uploadTime": "2024-01-15T10:30:00"
}
```

##### 获取图片
```http
GET /api/images/{id}
```

##### 删除图片
```http
DELETE /api/images/{id}
Authorization: Bearer <token>
```

##### 压缩图片
```http
POST /api/images/compress
Authorization: Bearer <token>
Content-Type: application/json

{
  "imageId": "string",
  "quality": 80,
  "maxWidth": 800,
  "maxHeight": 600
}
```

#### 4. 菜谱类别模块

##### 获取用户类别列表
```http
GET /api/categories
Authorization: Bearer <token>
```

**响应示例**:
```json
[
  {
    "id": 1,
    "name": "家常菜",
    "description": "日常家庭料理",
    "icon": "🏠",
    "isDefault": false,
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:30:00"
  },
  {
    "id": 2,
    "name": "川菜",
    "description": "麻辣鲜香的川式菜肴",
    "icon": "🌶️",
    "isDefault": false,
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:30:00"
  }
]
```

##### 创建新类别
```http
POST /api/categories
Authorization: Bearer <token>
Content-Type: application/json

{
  "name": "我的菜谱",
  "description": "个人收藏的特色菜谱",
  "icon": "⭐"
}
```

##### 更新类别
```http
PUT /api/categories/{id}
Authorization: Bearer <token>
Content-Type: application/json

{
  "name": "更新的类别名",
  "description": "更新的描述",
  "icon": "🔥"
}
```

##### 删除类别
```http
DELETE /api/categories/{id}
Authorization: Bearer <token>
```

#### 5. 用户社交模块

##### 关注用户
```http
POST /api/users/follow
Authorization: Bearer <token>
Content-Type: application/json

{
  "userId": 123
}
```

##### 取消关注
```http
DELETE /api/users/follow/{userId}
Authorization: Bearer <token>
```

##### 获取粉丝列表
```http
GET /api/users/{id}/followers?page=0&size=20
```

##### 获取关注列表
```http
GET /api/users/{id}/following?page=0&size=20
```

##### 获取用户信息
```http
GET /api/users/{id}
```

**响应示例**:
```json
{
  "id": 1,
  "username": "chef_wang",
  "email": "wang@example.com",
  "avatar": "avatar.jpg",
  "bio": "专业厨师，擅长川菜",
  "followersCount": 150,
  "followingCount": 80,
  "recipesCount": 25,
  "createdAt": "2024-01-01T00:00:00"
}
```

##### 更新用户信息
```http
PUT /api/users/profile
Authorization: Bearer <token>
Content-Type: application/json

{
  "avatar": "string",
  "bio": "string"
}
```

#### 5. 评论系统模块

##### 发表评论
```http
POST /api/recipes/{id}/comments
Authorization: Bearer <token>
Content-Type: application/json

{
  "content": "string",
  "images": ["string"]
}
```

##### 获取评论列表
```http
GET /api/recipes/{id}/comments?page=0&size=20
```

**响应示例**:
```json
{
  "content": [
    {
      "id": 1,
      "content": "这道菜做得很好吃！",
      "images": ["comment1.jpg"],
      "author": {
        "id": 3,
        "username": "foodlover",
        "avatar": "avatar3.jpg"
      },
      "createdAt": "2024-01-15T15:30:00"
    }
  ],
  "totalElements": 25,
  "totalPages": 2,
  "size": 20,
  "number": 0
}
```

##### 更新评论
```http
PUT /api/comments/{id}
Authorization: Bearer <token>
Content-Type: application/json

{
  "content": "string"
}
```

##### 删除评论
```http
DELETE /api/comments/{id}
Authorization: Bearer <token>
```

#### 6. 智能推荐模块

##### 基于食材推荐
```http
GET /api/recommendations/ingredients
Authorization: Bearer <token>
Content-Type: application/json

{
  "ingredients": ["鸡肉", "土豆", "胡萝卜"]
}
```

**响应示例**:
```json
{
  "recommendations": [
    {
      "recipe": {
        "id": 1,
        "title": "土豆炖鸡",
        "matchScore": 0.85
      },
      "missingIngredients": ["生抽", "料酒"],
      "reason": "匹配度85%，仅缺少2种调料"
    }
  ]
}
```

##### 个性化推荐
```http
GET /api/recommendations/personal?limit=10
Authorization: Bearer <token>
```

##### 热门推荐
```http
GET /api/recommendations/trending?limit=10
```

##### 推荐反馈
```http
POST /api/recommendations/feedback
Authorization: Bearer <token>
Content-Type: application/json

{
  "recommendationId": "string",
  "action": "click|like|collect|ignore",
  "recipeId": 123
}
```

#### 7. 食材管理模块

##### 获取用户食材列表
```http
GET /api/ingredients
Authorization: Bearer <token>
```

**响应示例**:
```json
{
  "ingredients": [
    {
      "id": 1,
      "name": "鸡胸肉",
      "category": "肉类",
      "quantity": 500,
      "unit": "克",
      "expiryDate": "2024-01-20",
      "addedDate": "2024-01-15"
    }
  ]
}
```

##### 添加食材
```http
POST /api/ingredients
Authorization: Bearer <token>
Content-Type: application/json

{
  "name": "string",
  "category": "string",
  "quantity": 500,
  "unit": "string",
  "expiryDate": "2024-01-20"
}
```

##### 更新食材
```http
PUT /api/ingredients/{id}
Authorization: Bearer <token>
Content-Type: application/json

{
  "quantity": 300,
  "expiryDate": "2024-01-25"
}
```

##### 删除食材
```http
DELETE /api/ingredients/{id}
Authorization: Bearer <token>
```

##### 获取即将过期食材
```http
GET /api/ingredients/expiring?days=3
Authorization: Bearer <token>
```

##### 生成购物清单
```http
POST /api/shopping-list
Authorization: Bearer <token>
Content-Type: application/json

{
  "recipeIds": [1, 2, 3]
}
```

**响应示例**:
```json
{
  "shoppingList": [
    {
      "ingredient": "生抽",
      "totalAmount": "200ml",
      "recipes": ["宫保鸡丁", "红烧肉"]
    }
  ],
  "totalItems": 8,
  "estimatedCost": 45.50
}
```

#### 8. 营养分析模块

##### 获取菜谱营养信息
```http
GET /api/nutrition/recipe/{id}
```

**响应示例**:
```json
{
  "recipeId": 1,
  "nutrition": {
    "calories": 320,
    "protein": 25.5,
    "carbs": 15.2,
    "fat": 18.8,
    "fiber": 3.2,
    "sodium": 850
  },
  "perServing": true,
  "calculatedAt": "2024-01-15T10:30:00"
}
```

##### 获取用户营养统计
```http
GET /api/nutrition/user/stats?period=week
Authorization: Bearer <token>
```

##### 设置营养目标
```http
POST /api/nutrition/goals
Authorization: Bearer <token>
Content-Type: application/json

{
  "dailyCalories": 2000,
  "protein": 150,
  "carbs": 250,
  "fat": 65
}
```

##### 获取营养建议
```http
GET /api/nutrition/suggestions
Authorization: Bearer <token>
```

#### 9. 消息通知模块

##### 获取通知列表
```http
GET /api/notifications?page=0&size=20
Authorization: Bearer <token>
```

**响应示例**:
```json
{
  "content": [
    {
      "id": 1,
      "type": "like",
      "title": "有人点赞了你的菜谱",
      "content": "用户 foodlover 点赞了你的菜谱《宫保鸡丁》",
      "isRead": false,
      "createdAt": "2024-01-15T15:30:00",
      "relatedId": 123,
      "relatedType": "recipe"
    }
  ],
  "unreadCount": 5
}
```

##### 标记已读
```http
POST /api/notifications/read
Authorization: Bearer <token>
Content-Type: application/json

{
  "notificationIds": [1, 2, 3]
}
```

##### 删除通知
```http
DELETE /api/notifications/{id}
Authorization: Bearer <token>
```

##### 通知设置
```http
POST /api/notifications/settings
Authorization: Bearer <token>
Content-Type: application/json

{
  "emailNotifications": true,
  "pushNotifications": true,
  "likeNotifications": true,
  "commentNotifications": true,
  "followNotifications": true
}
```

## 📊 错误码说明

### HTTP状态码
- `200` - 请求成功
- `201` - 创建成功
- `400` - 请求参数错误
- `401` - 未授权
- `403` - 禁止访问
- `404` - 资源不存在
- `500` - 服务器内部错误

### 业务错误码
```json
{
  "error": {
    "code": "USER_NOT_FOUND",
    "message": "用户不存在",
    "details": "User with id 123 not found"
  }
}
```

常见错误码:
- `USER_NOT_FOUND` - 用户不存在
- `RECIPE_NOT_FOUND` - 菜谱不存在
- `INVALID_TOKEN` - 无效的JWT令牌
- `PERMISSION_DENIED` - 权限不足
- `VALIDATION_ERROR` - 参数验证失败

## 🔄 版本控制

API版本通过URL路径控制:
- `v1`: `/api/v1/...` (当前版本)
- `v2`: `/api/v2/...` (未来版本)

## 📝 更新日志

### v1.0.0 (当前)
- 基础用户认证功能
- 菜谱CRUD操作
- 基础搜索和推荐

### v1.1.0 (计划中)
- 图片上传管理
- 用户关注系统
- 评论功能

---

*本API文档将随着功能开发持续更新*