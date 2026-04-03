package com.example.forkstack.business.services;

import com.example.forkstack.business.constants.RecipeSortOption;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.dtos.RecipeRequest;
import com.example.forkstack.presentation.helpers.RecipeFilter;

import java.util.List;
import java.util.Set;

public interface RecipeManager {
    Recipe createRecipe(RecipeRequest req);

    Recipe createRecipe(RecipeRequest req,
                        List<Ingredient> ingredients,
                        List<InstructionStep> steps);

    Recipe createRecipe(RecipeRequest req,
                        List<Ingredient> ingredients,
                        List<InstructionStep> steps,
                        String imageUri);

    Recipe updateRecipe(String recipeId, RecipeRequest req);

    Recipe updateRecipe(String recipeId, RecipeRequest req,
                        List<Ingredient> ingredients,
                        List<InstructionStep> steps);

    Recipe updateRecipe(String recipeId, RecipeRequest req,
                        List<Ingredient> ingredients,
                        List<InstructionStep> steps,
                        String imageUri);

    boolean deleteRecipe(String userId, String recipeId);

    Recipe getRecipeById(String userId, String recipeId);

    List<Recipe> getRecipesByUser(String userId);

    Recipe previewScaledRecipe(String userId, String recipeId, double multiplier);

    int getEstimatedCookTime(Recipe recipe);

    Recipe addTag(String userId, String recipeId, String rawTagName);

    Recipe removeTag(String userId, String recipeId, String rawTagName);

    Recipe replaceTag(String userId, String recipeId, String oldRawTagName, String newRawTagName);

    Recipe syncTags(String userId, String recipeId, Set<String> desiredTagNames);

    List<Recipe> getRecipes(String userId, RecipeFilter filter, RecipeSortOption currentSort);

    Recipe duplicateRecipe(String userId, String recipeId);

    List<Recipe> searchRecipes(String userId, String query);
}