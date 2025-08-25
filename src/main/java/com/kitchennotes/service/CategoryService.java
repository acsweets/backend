package com.kitchennotes.service;

import com.kitchennotes.model.Category;
import com.kitchennotes.model.User;
import com.kitchennotes.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    // 为新用户创建默认类别
    public void createDefaultCategoriesForUser(User user) {
        String[][] defaultCategories = {
            {"家常菜", "日常家庭料理", "🏠"},
            {"川菜", "麻辣鲜香的川式菜肴", "🌶️"},
            {"粤菜", "清淡鲜美的广式菜肴", "🦐"},
            {"湘菜", "香辣浓郁的湖南菜", "🔥"},
            {"鲁菜", "醇厚大气的山东菜", "🥘"},
            {"苏菜", "清淡甜美的江苏菜", "🐟"},
            {"浙菜", "清香爽脆的浙江菜", "🦀"},
            {"徽菜", "重油重色的安徽菜", "🍖"},
            {"甜品", "各式甜点和糖水", "🍰"},
            {"汤品", "营养丰富的汤类", "🍲"},
            {"素食", "健康的素食料理", "🥬"},
            {"烘焙", "面包蛋糕等烘焙食品", "🍞"}
        };

        for (String[] categoryData : defaultCategories) {
            Category category = new Category(
                categoryData[0], 
                categoryData[1], 
                categoryData[2], 
                false, // 用户的默认类别不是全局默认
                user
            );
            categoryRepository.save(category);
        }
    }

    // 获取用户的所有类别
    public List<Category> getUserCategories(User user) {
        return categoryRepository.findByUserOrDefault(user);
    }

    // 创建自定义类别
    public Category createCategory(User user, String name, String description, String icon) {
        if (categoryRepository.existsByNameAndUser(name, user)) {
            throw new RuntimeException("Category name already exists");
        }
        
        Category category = new Category(name, description, icon, false, user);
        return categoryRepository.save(category);
    }

    // 更新类别
    public Category updateCategory(User user, Long categoryId, String name, String description, String icon) {
        Category category = categoryRepository.findByIdAndUser(categoryId, user)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        // 检查名称是否与其他类别重复
        if (!category.getName().equals(name) && categoryRepository.existsByNameAndUser(name, user)) {
            throw new RuntimeException("Category name already exists");
        }
        
        category.setName(name);
        category.setDescription(description);
        category.setIcon(icon);
        
        return categoryRepository.save(category);
    }

    // 删除类别
    public void deleteCategory(User user, Long categoryId) {
        Category category = categoryRepository.findByIdAndUser(categoryId, user)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        categoryRepository.delete(category);
    }

    // 根据ID获取类别
    public Category getCategoryById(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }
}