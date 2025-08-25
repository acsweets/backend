package com.kitchennotes.repository;

import com.kitchennotes.model.Recipe;
import com.kitchennotes.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    Page<Recipe> findByIsPublicTrueOrderByCreatedAtDesc(Pageable pageable);
    Page<Recipe> findByAuthorOrderByCreatedAtDesc(User author, Pageable pageable);
    
    @Query("SELECT r FROM Recipe r WHERE r.isPublic = true AND " +
           "(LOWER(r.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(r.description) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Recipe> searchPublicRecipes(@Param("keyword") String keyword, Pageable pageable);
    
    @Query("SELECT r FROM Recipe r WHERE r.isPublic = true ORDER BY r.likesCount DESC")
    List<Recipe> findTopLikedRecipes(Pageable pageable);
    
    @Query("SELECT r FROM Recipe r JOIN r.tags t WHERE r.isPublic = true AND t IN :tags")
    Page<Recipe> findByTagsIn(@Param("tags") List<String> tags, Pageable pageable);
}