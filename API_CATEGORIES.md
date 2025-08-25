# 菜谱类别 API 文档

## 📋 概述

菜谱类别功能允许用户管理自己的菜谱分类，每个用户注册时会自动创建默认类别。

## 🔗 API 接口

### 获取用户类别列表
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

### 创建新类别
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

### 更新类别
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

### 删除类别
```http
DELETE /api/categories/{id}
Authorization: Bearer <token>
```

## 🏷️ 默认类别

用户注册时会自动创建以下默认类别：

- 家常菜 🏠 - 日常家庭料理
- 川菜 🌶️ - 麻辣鲜香的川式菜肴
- 粤菜 🦐 - 清淡鲜美的广式菜肴
- 湘菜 🔥 - 香辣浓郁的湖南菜
- 鲁菜 🥘 - 醇厚大气的山东菜
- 苏菜 🐟 - 清淡甜美的江苏菜
- 浙菜 🦀 - 清香爽脆的浙江菜
- 徽菜 🍖 - 重油重色的安徽菜
- 甜品 🍰 - 各式甜点和糖水
- 汤品 🍲 - 营养丰富的汤类
- 素食 🥬 - 健康的素食料理
- 烘焙 🍞 - 面包蛋糕等烘焙食品

## 📝 菜谱创建更新

创建菜谱时需要指定 `categoryId`：

```json
{
  "title": "宫保鸡丁",
  "description": "经典川菜，麻辣鲜香，老少皆宜",
  "categoryId": 2,
  "difficulty": "中等",
  "prepTime": 15,
  "cookTime": 10,
  "servings": 2,
  "isPublic": true,
  "tags": ["川菜", "下饭菜"],
  "ingredients": [
    {
      "name": "鸡胸肉",
      "amount": "300",
      "unit": "克"
    }
  ],
  "steps": [
    {
      "stepNumber": 1,
      "description": "鸡胸肉切丁，用料酒、生抽、淀粉腌制15分钟"
    }
  ]
}
```

## ❌ 错误处理

### 常见错误
- `Category not found` - 类别不存在
- `Category name already exists` - 类别名称已存在
- `Failed to create category` - 创建类别失败
- `Failed to update category` - 更新类别失败
- `Failed to delete category` - 删除类别失败

### 错误响应格式
```json
{
  "error": "Category name already exists",
  "message": "Category name already exists"
}
```