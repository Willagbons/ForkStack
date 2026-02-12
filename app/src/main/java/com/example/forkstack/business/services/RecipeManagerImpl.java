package com.example.forkstack.business.services;

import android.content.res.Resources;

import java.util.*;

import com.example.forkstack.models.Recipe;
import  com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.models.Ingredient;

import java.util.List;


public class RecipeManagerImpl implements RecipeManager {

    private final RecipePersistence recipePersistence;
    private final RecipeValidator recipeValidator;


    public RecipeManagerImpl(RecipePersistence recipePersistence, RecipeValidator recipeValidator) {
        this.recipePersistence = recipePersistence;
        this.recipeValidator = recipeValidator;
    }

    public Recipe createRecipe(String userId, String name, String description, int servings) {
        return createRecipe(userId, name, description, servings, List.of(), List.of());
    }


    public Recipe getRecipeById(String userId, String recipeId) {

        if(userId == null || userId.trim().isBlank()){
            throw new IllegalArgumentException("UserId is invalid.");
        }
        if(recipeId == null || recipeId.trim().isBlank()){
            throw new IllegalArgumentException("UserId is invalid.");
        }

        Recipe recipe = recipePersistence.getRecipeById(userId, recipeId);

        if (recipe == null) {
            throw new Resources.NotFoundException("Recipe not found");
        }
        recipe.getTimestamps().markViewed();
        return recipe;
    }



    public List<Recipe> getRecipesByUser(String userId) {
        if(userId == null || userId.trim().isBlank()){
            throw new IllegalArgumentException("UserId is invalid.");
        }

        return recipePersistence.getRecipesByUser(userId);
    }


    public Recipe createRecipe(String userId, String name, String description, int servings,
                               List<com.example.forkstack.models.Ingredient> ingredients,
                               List<com.example.forkstack.models.InstructionStep> steps) {
        recipeValidator.validate(userId, name, description, servings, ingredients, steps);

        Recipe recipe = new Recipe(userId, name.trim(), description.trim(), servings);
        recipe.setIngredients(ingredients);
        recipe.setSteps(steps);

        return recipePersistence.insertRecipe(recipe);
    }


    public boolean deleteRecipe(String userId, String recipeId) {
        if(userId == null || userId.trim().isBlank()){
            throw new IllegalArgumentException("UserId is invalid.");
        }
        if(recipeId == null || recipeId.trim().isBlank()){
            throw new IllegalArgumentException("UserId is invalid.");
        }

        boolean deleted =  recipePersistence.deleteRecipe(userId, recipeId);

        if(!deleted) {
            throw new Resources.NotFoundException("Recipe not found");
        }
        return true;
    }


    public Recipe updateRecipe(String userId, String recipeId, String name, String description, int servings,
                               List<com.example.forkstack.models.Ingredient> ingredients,
                               List<com.example.forkstack.models.InstructionStep> steps) {


        recipeValidator.validate(userId, name, description, servings, ingredients, steps);

        // Check if the recipe exists.
        Recipe existing = recipePersistence.getRecipeById(userId, recipeId);
        if (existing == null) throw new Resources.NotFoundException("Recipe not found");

        existing.setName(name.trim());
        existing.setDescription(description.trim());
        existing.setServings(servings);
        existing.setIngredients(ingredients);
        existing.setSteps(steps);

        // Update the recipe.
        Recipe updated = recipePersistence.updateRecipe(existing);
        if (updated == null) throw new IllegalStateException("Recipe update failed");
        updated.getTimestamps().markUpdated();
        return updated;
    }

    public Recipe updateRecipe(String userId, String recipeId, String name, String description, int servings) {
        return updateRecipe(userId, recipeId, name, description, servings, List.of(), List.of());
    }


    public Recipe previewScaledRecipe(String userId, String recipeId, double multiplier){
        // Validate
        if(userId == null || userId.trim().isBlank()){
            throw new IllegalArgumentException("UserId is invalid.");
        }
        if(recipeId == null || recipeId.trim().isBlank()){
            throw new IllegalArgumentException("UserId is invalid.");
        }

        Recipe original = getRecipeById(userId, recipeId);

        // Scale the recipe.
        int newServings = ServingScalerImpl.scaleServings(original.getServings(), multiplier);
        Recipe scaled = new Recipe(original.getUserId(), original.getName(), original.getDescription(), newServings);
        scaled.setSteps(original.getSteps());

        // Scale the ingredients.
        List<Ingredient> scaledIngredients = new ArrayList<>();
        for (Ingredient ingredient:original.getIngredients()){
            double newQuantity = ServingScalerImpl.scaleAmount(ingredient.getQuantity(), original.getServings(), newServings);
            Ingredient scaledIngredient = new Ingredient(ingredient.getName(), newQuantity, ingredient.getUnit());
            scaledIngredients.add(scaledIngredient);
        }
        scaled.setIngredients(scaledIngredients);

        return scaled;
    }

    // Future-proof method.
    public Recipe saveScaledRecipe(String userId, String recipeId, double multiplier){
        Recipe scaled = previewScaledRecipe(userId, recipeId, multiplier);
        return recipePersistence.updateRecipe(scaled);
    }
}

