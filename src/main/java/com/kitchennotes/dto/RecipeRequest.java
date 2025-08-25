package com.kitchennotes.dto;

import java.util.List;

public class RecipeRequest {
    private String title;
    private String description;
    private Long categoryId;
    private List<String> images;
    private List<String> tags;
    private String difficulty;
    private Integer prepTime;
    private Integer cookTime;
    private Integer servings;
    private Boolean isPublic = true;
    private List<IngredientRequest> ingredients;
    private List<StepRequest> steps;

    // Nested classes for ingredients and steps
    public static class IngredientRequest {
        private String name;
        private String amount;
        private String unit;

        // Constructors
        public IngredientRequest() {}

        public IngredientRequest(String name, String amount, String unit) {
            this.name = name;
            this.amount = amount;
            this.unit = unit;
        }

        // Getters and Setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getAmount() { return amount; }
        public void setAmount(String amount) { this.amount = amount; }

        public String getUnit() { return unit; }
        public void setUnit(String unit) { this.unit = unit; }
    }

    public static class StepRequest {
        private Integer stepNumber;
        private String description;
        private List<String> images;

        // Constructors
        public StepRequest() {}

        public StepRequest(Integer stepNumber, String description) {
            this.stepNumber = stepNumber;
            this.description = description;
        }

        // Getters and Setters
        public Integer getStepNumber() { return stepNumber; }
        public void setStepNumber(Integer stepNumber) { this.stepNumber = stepNumber; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public List<String> getImages() { return images; }
        public void setImages(List<String> images) { this.images = images; }
    }

    // Constructors
    public RecipeRequest() {}

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    public List<String> getImages() { return images; }
    public void setImages(List<String> images) { this.images = images; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public Integer getPrepTime() { return prepTime; }
    public void setPrepTime(Integer prepTime) { this.prepTime = prepTime; }

    public Integer getCookTime() { return cookTime; }
    public void setCookTime(Integer cookTime) { this.cookTime = cookTime; }

    public Integer getServings() { return servings; }
    public void setServings(Integer servings) { this.servings = servings; }

    public Boolean getIsPublic() { return isPublic; }
    public void setIsPublic(Boolean isPublic) { this.isPublic = isPublic; }

    public List<IngredientRequest> getIngredients() { return ingredients; }
    public void setIngredients(List<IngredientRequest> ingredients) { this.ingredients = ingredients; }

    public List<StepRequest> getSteps() { return steps; }
    public void setSteps(List<StepRequest> steps) { this.steps = steps; }
}