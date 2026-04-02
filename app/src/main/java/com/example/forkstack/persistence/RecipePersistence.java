package com.example.forkstack.persistence;


import com.example.forkstack.models.Recipe;
import com.example.forkstack.persistence.sqlite.RecipeSortType;

import java.util.List;


public interface RecipePersistence {
    List<Recipe> getRecipesByUser(String userId);

    Recipe insertRecipe(Recipe recipe);

    Recipe getRecipeById(String userId, String recipeId);

    Recipe updateRecipe(Recipe recipe);
    
    boolean deleteRecipe(String userId, String recipeId);



    List<Recipe> getRecipes(String userId, String tagFilter, RecipeSortType sortOption);

    List<Recipe> searchRecipes(String userId, String trim);
}