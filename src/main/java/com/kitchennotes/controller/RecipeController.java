package com.kitchennotes.controller;

import com.kitchennotes.dto.RecipeRequest;
import com.kitchennotes.model.Recipe;
import com.kitchennotes.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    @GetMapping
    public ResponseEntity<Page<Recipe>> getAllPublicRecipes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Recipe> recipes = recipeService.getAllPublicRecipes(pageable);
        return ResponseEntity.ok(recipes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recipe> getRecipeById(@PathVariable Long id) {
        Recipe recipe = recipeService.getRecipeById(id);
        return ResponseEntity.ok(recipe);
    }

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Recipe> createRecipe(@RequestBody RecipeRequest recipeRequest) {
        Recipe createdRecipe = recipeService.createRecipe(recipeRequest);
        return ResponseEntity.ok(createdRecipe);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Recipe> updateRecipe(@PathVariable Long id, @RequestBody Recipe recipe) {
        Recipe updatedRecipe = recipeService.updateRecipe(id, recipe);
        return ResponseEntity.ok(updatedRecipe);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> deleteRecipe(@PathVariable Long id) {
        recipeService.deleteRecipe(id);
        return ResponseEntity.ok("Recipe deleted successfully!");
    }

    @GetMapping("/search")
    public ResponseEntity<Page<Recipe>> searchRecipes(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Recipe> recipes = recipeService.searchRecipes(keyword, pageable);
        return ResponseEntity.ok(recipes);
    }

    @GetMapping("/trending")
    public ResponseEntity<List<Recipe>> getTrendingRecipes(
            @RequestParam(defaultValue = "10") int limit) {
        List<Recipe> recipes = recipeService.getTrendingRecipes(limit);
        return ResponseEntity.ok(recipes);
    }

    @PostMapping("/{id}/like")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> likeRecipe(@PathVariable Long id) {
        recipeService.likeRecipe(id);
        return ResponseEntity.ok("Recipe liked successfully!");
    }

    @PostMapping("/{id}/collect")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> collectRecipe(@PathVariable Long id) {
        recipeService.collectRecipe(id);
        return ResponseEntity.ok("Recipe collected successfully!");
    }
}