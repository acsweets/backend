# 灶边记 API 测试指南

## 🚀 快速开始

### 1. 启动后端服务
```bash
cd C:\project\kitchen_notes\backend
mvn spring-boot:run
```

### 2. 访问测试界面
服务启动后，在浏览器中访问以下地址：

- **项目首页**: http://localhost:8080/
- **API测试工具**: http://localhost:8080/api-test.html

## 🧪 API 测试功能

### 用户认证测试
1. **用户注册**
   - 填写用户名、邮箱、密码
   - 点击"注册用户"按钮
   - 查看响应结果

2. **用户登录**
   - 使用注册的用户名和密码
   - 点击"用户登录"按钮
   - 成功后会显示JWT Token

### 菜谱管理测试
1. **获取菜谱列表**
   - 设置页码和每页数量
   - 点击"获取菜谱"按钮

2. **创建菜谱** (需要先登录)
   - 填写菜谱信息
   - 点击"创建菜谱"按钮

3. **搜索菜谱**
   - 输入搜索关键词
   - 点击"搜索菜谱"按钮

4. **获取热门菜谱**
   - 设置数量限制
   - 点击"获取热门菜谱"按钮

## 📋 API 接口列表

### 认证接口
```
POST /api/auth/register  # 用户注册
POST /api/auth/login     # 用户登录
```

### 菜谱接口
```
GET    /api/recipes           # 获取菜谱列表
GET    /api/recipes/{id}      # 获取菜谱详情
POST   /api/recipes           # 创建菜谱 (需要认证)
PUT    /api/recipes/{id}      # 更新菜谱 (需要认证)
DELETE /api/recipes/{id}      # 删除菜谱 (需要认证)
GET    /api/recipes/search    # 搜索菜谱
GET    /api/recipes/trending  # 获取热门菜谱
POST   /api/recipes/{id}/like # 点赞菜谱 (需要认证)
POST   /api/recipes/{id}/collect # 收藏菜谱 (需要认证)
```

## 🔧 测试数据示例

### 用户注册数据
```json
{
  "username": "testuser",
  "email": "test@example.com",
  "password": "123456"
}
```

### 菜谱创建数据
```json
{
  "title": "宫保鸡丁",
  "description": "经典川菜，麻辣鲜香，老少皆宜",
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

## 🐛 常见问题

### 1. 服务状态显示离线
- 确保后端服务已启动
- 检查端口8080是否被占用
- 查看控制台错误信息

### 2. 登录失败
- 确保先完成用户注册
- 检查用户名和密码是否正确
- 查看响应错误信息

### 3. 创建菜谱失败
- 确保已登录并获取JWT Token
- 检查必填字段是否完整
- 查看认证头是否正确

### 4. CORS 错误
- 已配置CORS支持
- 如仍有问题，检查WebConfig配置

## 📊 响应格式

### 成功响应
```json
{
  "data": "响应数据",
  "message": "操作成功"
}
```

### 错误响应
```json
{
  "error": "错误信息",
  "message": "详细描述"
}
```

## 🔐 JWT Token 使用

登录成功后，会返回JWT Token：
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "id": 1,
  "username": "testuser",
  "email": "test@example.com"
}
```

在需要认证的接口中，需要在请求头中添加：
```
Authorization: Bearer <your-jwt-token>
```

## 📝 测试建议

1. **按顺序测试**: 先注册用户，再登录，最后测试需要认证的接口
2. **保存Token**: 登录后保存JWT Token，用于后续认证接口测试
3. **查看响应**: 仔细查看每个接口的响应结果，了解数据结构
4. **错误处理**: 测试各种错误情况，如无效参数、未认证等

## 🎯 下一步

- 测试完基础功能后，可以尝试集成前端应用
- 根据需要扩展更多API接口
- 添加更多测试用例和边界条件测试