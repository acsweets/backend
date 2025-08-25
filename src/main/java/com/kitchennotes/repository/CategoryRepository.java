package com.kitchennotes.repository;

import com.kitchennotes.model.Category;
import com.kitchennotes.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    // 查找用户的所有类别（包括默认类别和自定义类别）
    @Query("SELECT c FROM Category c WHERE c.user = :user OR c.isDefault = true ORDER BY c.isDefault DESC, c.createdAt ASC")
    List<Category> findByUserOrDefault(@Param("user") User user);
    
    // 查找用户的自定义类别
    List<Category> findByUserAndIsDefaultFalse(User user);
    
    // 查找默认类别
    List<Category> findByIsDefaultTrue();
    
    // 查找用户的特定类别
    Optional<Category> findByIdAndUser(Long id, User user);
    
    // 检查用户是否已有同名类别
    boolean existsByNameAndUser(String name, User user);
}