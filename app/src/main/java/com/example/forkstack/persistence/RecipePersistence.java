package com.example.forkstack.persistence;


import com.example.forkstack.models.Difficulty;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.persistence.sqlite.RecipeSortType;
import com.example.forkstack.presentation.RecipeFilter;

import java.util.List;
import java.util.Set;


public interface RecipePersistence {
    List<Recipe> getRecipesByUser(String userId);

    Recipe insertRecipe(Recipe recipe);

    Recipe getRecipeById(String userId, String recipeId);

    Recipe updateRecipe(Recipe recipe);
    
    boolean deleteRecipe(String userId, String recipeId);



    List<Recipe> getRecipes(String userId, Set<String> tags, Difficulty difficulty, RecipeSortType sortOption);

    List<Recipe> searchRecipes(String userId, String trim);
}