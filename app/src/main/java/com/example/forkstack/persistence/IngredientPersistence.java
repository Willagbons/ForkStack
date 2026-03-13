package com.example.forkstack.persistence;

import com.example.forkstack.models.Ingredient;

import java.util.List;

public interface IngredientPersistence {

    List<Ingredient> getIngredientsForRecipe(String recipeId);

    void insertIngredient(String recipeId, Ingredient ingredient);

    void deleteIngredientsForRecipe(String recipeId);
}