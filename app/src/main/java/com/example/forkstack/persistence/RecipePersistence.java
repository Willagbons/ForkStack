package com.example.forkstack.persistence;

import com.example.forkstack.models.Recipe;

import java.util.List;


public interface RecipePersistence {
    List<Recipe> getRecipesByUser(String userId);

    Recipe insertRecipe(Recipe recipe);

    Recipe getRecipeById(String userId, String recipeId);

    Recipe updateRecipe(Recipe recipe);
    
    boolean deleteRecipe(String userId, String recipeId);

    List<Recipe> getRecipesByUserSorted(String userId, String orderColumn, boolean ascending);

}