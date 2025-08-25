-- 创建数据库
CREATE DATABASE IF NOT EXISTS kitchen_notes CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE kitchen_notes;

-- 用户表
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    avatar VARCHAR(255),
    bio TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    followers_count INT DEFAULT 0,
    following_count INT DEFAULT 0,
    recipes_count INT DEFAULT 0
);

-- 类别表
CREATE TABLE IF NOT EXISTS categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    icon VARCHAR(50),
    is_default BOOLEAN DEFAULT FALSE,
    user_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 菜谱表
CREATE TABLE IF NOT EXISTS recipes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    likes_count INT DEFAULT 0,
    collections_count INT DEFAULT 0,
    is_public BOOLEAN DEFAULT TRUE,
    difficulty VARCHAR(50),
    prep_time INT,
    cook_time INT,
    servings INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    author_id BIGINT,
    category_id BIGINT,
    FOREIGN KEY (author_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE SET NULL
);

-- 菜谱图片表
CREATE TABLE IF NOT EXISTS recipe_images (
    recipe_id BIGINT,
    image_url VARCHAR(500),
    FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE
);

-- 菜谱标签表
CREATE TABLE IF NOT EXISTS recipe_tags (
    recipe_id BIGINT,
    tag VARCHAR(50),
    FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE
);

-- 菜谱食材表
CREATE TABLE IF NOT EXISTS recipe_ingredients (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    recipe_id BIGINT,
    name VARCHAR(100) NOT NULL,
    amount VARCHAR(50),
    unit VARCHAR(20),
    FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE
);

-- 菜谱步骤表
CREATE TABLE IF NOT EXISTS recipe_steps (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    recipe_id BIGINT,
    step_number INT NOT NULL,
    description TEXT NOT NULL,
    FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE
);

-- 菜谱步骤图片表
CREATE TABLE IF NOT EXISTS recipe_step_images (
    step_id BIGINT,
    image_url VARCHAR(500),
    FOREIGN KEY (step_id) REFERENCES recipe_steps(id) ON DELETE CASCADE
);

-- 点赞表
CREATE TABLE IF NOT EXISTS recipe_likes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    recipe_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE,
    UNIQUE KEY unique_user_recipe_like (user_id, recipe_id)
);

-- 收藏表
CREATE TABLE IF NOT EXISTS recipe_collections (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    recipe_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE,
    UNIQUE KEY unique_user_recipe_collection (user_id, recipe_id)
);

-- 关注表
CREATE TABLE IF NOT EXISTS user_follows (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    follower_id BIGINT,
    following_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (follower_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (following_id) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE KEY unique_follow (follower_id, following_id)
);

-- 评论表
CREATE TABLE IF NOT EXISTS recipe_comments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    recipe_id BIGINT,
    content TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE
);

-- 插入示例数据
INSERT INTO users (username, email, password, bio) VALUES 
('admin', 'admin@kitchennotes.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', '灶边记管理员'),
('chef_wang', 'wang@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', '专业厨师，擅长川菜');

-- 插入默认类别
INSERT INTO categories (name, description, icon, is_default) VALUES 
('川菜', '四川地方菜系', '🌶️', TRUE),
('粤菜', '广东地方菜系', '🦐', TRUE),
('鲁菜', '山东地方菜系', '🐟', TRUE),
('苏菜', '江苏地方菜系', '🦆', TRUE),
('家常菜', '日常家庭菜谱', '🏠', TRUE),
('快手菜', '制作简单快捷', '⚡', TRUE),
('汤品', '各类汤品', '🍲', TRUE),
('甜品', '甜点dessert', '🍰', TRUE);

INSERT INTO recipes (title, description, difficulty, prep_time, cook_time, servings, author_id, category_id) VALUES 
('宫保鸡丁', '经典川菜，麻辣鲜香，老少皆宜', '中等', 15, 10, 2, 2, 1),
('西红柿鸡蛋', '家常菜，营养丰富，制作简单', '简单', 5, 8, 2, 2, 5);

INSERT INTO recipe_tags (recipe_id, tag) VALUES 
(1, '川菜'), (1, '下饭菜'), (1, '鸡肉'), (1, '麻辣'),
(2, '家常菜'), (2, '快手菜'), (2, '鸡蛋'), (2, '营养');

INSERT INTO recipe_ingredients (recipe_id, name, amount, unit) VALUES 
(1, '鸡胸肉', '300', '克'),
(1, '花生米', '100', '克'),
(1, '干辣椒', '10', '个'),
(2, '西红柿', '2', '个'),
(2, '鸡蛋', '3', '个');

INSERT INTO recipe_steps (recipe_id, step_number, description) VALUES 
(1, 1, '鸡胸肉切丁，用料酒、生抽、淀粉腌制15分钟'),
(1, 2, '热锅下油，爆炒花生米至微黄盛起'),
(1, 3, '下鸡丁炒至变色，加入干辣椒和花椒爆香'),
(2, 1, '西红柿切块，鸡蛋打散备用'),
(2, 2, '热锅下油，倒入蛋液炒熟盛起'),
(2, 3, '锅内放少许油，下西红柿炒出汁水，加入炒蛋翻炒均匀');