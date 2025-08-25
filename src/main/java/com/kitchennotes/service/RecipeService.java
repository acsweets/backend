package com.kitchennotes.service;

import com.kitchennotes.dto.RecipeRequest;
import com.kitchennotes.model.*;
import com.kitchennotes.repository.CategoryRepository;
import com.kitchennotes.repository.RecipeRepository;
import com.kitchennotes.repository.UserRepository;
import com.kitchennotes.security.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public Page<Recipe> getAllPublicRecipes(Pageable pageable) {
        return recipeRepository.findByIsPublicTrueOrderByCreatedAtDesc(pageable);
    }

    public Recipe getRecipeById(Long id) {
        return recipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe not found with id: " + id));
    }

    public Recipe createRecipe(RecipeRequest recipeRequest) {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User author = userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Create Recipe entity
        Recipe recipe = new Recipe();
        recipe.setTitle(recipeRequest.getTitle());
        recipe.setDescription(recipeRequest.getDescription());
        recipe.setImages(recipeRequest.getImages());
        recipe.setTags(recipeRequest.getTags());
        recipe.setDifficulty(recipeRequest.getDifficulty());
        recipe.setPrepTime(recipeRequest.getPrepTime());
        recipe.setCookTime(recipeRequest.getCookTime());
        recipe.setServings(recipeRequest.getServings());
        recipe.setIsPublic(recipeRequest.getIsPublic());
        recipe.setAuthor(author);
        
        // Set category if provided
        if (recipeRequest.getCategoryId() != null) {
            Category category = categoryRepository.findById(recipeRequest.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found with id: " + recipeRequest.getCategoryId()));
            recipe.setCategory(category);
        }
        
        // Convert and set ingredients
        if (recipeRequest.getIngredients() != null) {
            List<RecipeIngredient> ingredients = new ArrayList<>();
            for (RecipeRequest.IngredientRequest ingredientReq : recipeRequest.getIngredients()) {
                RecipeIngredient ingredient = new RecipeIngredient();
                ingredient.setName(ingredientReq.getName());
                ingredient.setAmount(ingredientReq.getAmount());
                ingredient.setUnit(ingredientReq.getUnit());
                ingredient.setRecipe(recipe);
                ingredients.add(ingredient);
            }
            recipe.setIngredients(ingredients);
        }
        
        // Convert and set steps
        if (recipeRequest.getSteps() != null) {
            List<RecipeStep> steps = new ArrayList<>();
            for (RecipeRequest.StepRequest stepReq : recipeRequest.getSteps()) {
                RecipeStep step = new RecipeStep();
                step.setStepNumber(stepReq.getStepNumber());
                step.setDescription(stepReq.getDescription());
                step.setImages(stepReq.getImages());
                step.setRecipe(recipe);
                steps.add(step);
            }
            recipe.setSteps(steps);
        }
        
        Recipe savedRecipe = recipeRepository.save(recipe);
        
        // Update user's recipe count
        author.setRecipesCount(author.getRecipesCount() + 1);
        userRepository.save(author);
        
        return savedRecipe;
    }

    public Recipe updateRecipe(Long id, Recipe recipeDetails) {
        Recipe recipe = getRecipeById(id);
        
        // Check if current user is the author
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (!recipe.getAuthor().getId().equals(userDetails.getId())) {
            throw new RuntimeException("You can only update your own recipes");
        }
        
        recipe.setTitle(recipeDetails.getTitle());
        recipe.setDescription(recipeDetails.getDescription());
        recipe.setImages(recipeDetails.getImages());
        recipe.setTags(recipeDetails.getTags());
        recipe.setDifficulty(recipeDetails.getDifficulty());
        recipe.setPrepTime(recipeDetails.getPrepTime());
        recipe.setCookTime(recipeDetails.getCookTime());
        recipe.setServings(recipeDetails.getServings());
        recipe.setIsPublic(recipeDetails.getIsPublic());
        
        return recipeRepository.save(recipe);
    }

    public void deleteRecipe(Long id) {
        Recipe recipe = getRecipeById(id);
        
        // Check if current user is the author
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (!recipe.getAuthor().getId().equals(userDetails.getId())) {
            throw new RuntimeException("You can only delete your own recipes");
        }
        
        recipeRepository.delete(recipe);
        
        // Update user's recipe count
        User author = recipe.getAuthor();
        author.setRecipesCount(Math.max(0, author.getRecipesCount() - 1));
        userRepository.save(author);
    }

    public Page<Recipe> searchRecipes(String keyword, Pageable pageable) {
        return recipeRepository.searchPublicRecipes(keyword, pageable);
    }

    public List<Recipe> getTrendingRecipes(int limit) {
        Pageable pageable = PageRequest.of(0, limit);
        return recipeRepository.findTopLikedRecipes(pageable);
    }

    public void likeRecipe(Long id) {
        Recipe recipe = getRecipeById(id);
        recipe.setLikesCount(recipe.getLikesCount() + 1);
        recipeRepository.save(recipe);
    }

    public void collectRecipe(Long id) {
        Recipe recipe = getRecipeById(id);
        recipe.setCollectionsCount(recipe.getCollectionsCount() + 1);
        recipeRepository.save(recipe);
    }
}