package com.kitchennotes.controller;

import com.kitchennotes.dto.CategoryRequest;
import com.kitchennotes.dto.ErrorResponse;
import com.kitchennotes.model.Category;
import com.kitchennotes.model.User;
import com.kitchennotes.repository.UserRepository;
import com.kitchennotes.security.UserDetailsImpl;
import com.kitchennotes.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private UserRepository userRepository;

    // 获取用户的所有类别
    @GetMapping
    public ResponseEntity<?> getUserCategories(Authentication authentication) {
        try {
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            User user = userRepository.findById(userDetails.getId())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            List<Category> categories = categoryService.getUserCategories(user);
            return ResponseEntity.ok(categories);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Failed to get categories: " + e.getMessage()));
        }
    }

    // 创建新类别
    @PostMapping
    public ResponseEntity<?> createCategory(@Valid @RequestBody CategoryRequest request, 
                                          Authentication authentication) {
        try {
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            User user = userRepository.findById(userDetails.getId())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            Category category = categoryService.createCategory(
                user, 
                request.getName(), 
                request.getDescription(), 
                request.getIcon()
            );
            
            return ResponseEntity.ok(category);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Failed to create category: " + e.getMessage()));
        }
    }

    // 更新类别
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Long id,
                                          @Valid @RequestBody CategoryRequest request,
                                          Authentication authentication) {
        try {
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            User user = userRepository.findById(userDetails.getId())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            Category category = categoryService.updateCategory(
                user, 
                id, 
                request.getName(), 
                request.getDescription(), 
                request.getIcon()
            );
            
            return ResponseEntity.ok(category);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Failed to update category: " + e.getMessage()));
        }
    }

    // 删除类别
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id, Authentication authentication) {
        try {
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            User user = userRepository.findById(userDetails.getId())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            categoryService.deleteCategory(user, id);
            return ResponseEntity.ok("{\"message\": \"Category deleted successfully\"}");
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Failed to delete category: " + e.getMessage()));
        }
    }
}