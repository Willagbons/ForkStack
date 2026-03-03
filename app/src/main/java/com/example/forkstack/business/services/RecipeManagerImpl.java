package com.example.forkstack.business.services;

import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.business.validation.RecipeNotFoundException;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.persistence.RecipePersistence;

import java.util.ArrayList;
import java.util.List;


public class RecipeManagerImpl implements RecipeManager {
    private final RecipePersistence recipePersistence;
    private final RecipeValidator recipeValidator;
    private final UserValidator userValidator;
    private final RecipeScaler recipeScaler;
    private final CookTimeEstimator cookTimeEstimator;


    public RecipeManagerImpl(RecipePersistence recipePersistence, RecipeValidator recipeValidator, UserValidator userValidator) {
        this.recipePersistence = recipePersistence;
        this.recipeValidator = recipeValidator;
        this.userValidator = userValidator;
        this.recipeScaler = new RecipeScaler();
        this.cookTimeEstimator = new CookTimeEstimator();
    }

    public Recipe createRecipe(String userId, String name, String description, double servings) {
        return createRecipe(userId, name, description, servings, List.of(), List.of());
    }

    public Recipe createRecipe(String userId, String name, String description, double servings,
                               List<Ingredient> ingredients,
                               List<InstructionStep> steps) {
        recipeValidator.validate(userId, name, description, servings, ingredients, steps);

        Recipe recipe = new Recipe(userId, name.trim(), description.trim(), servings);
        recipe.setIngredients(ingredients);
        recipe.setSteps(steps);

        return recipePersistence.insertRecipe(recipe);
    }

    public Recipe updateRecipe(String userId, String recipeId, String name, String description, double servings) {
        return updateRecipe(userId, recipeId, name, description, servings, List.of(), List.of());
    }

    public Recipe updateRecipe(String userId, String recipeId, String name, String description, double servings,
                               List<Ingredient> ingredients,
                               List<InstructionStep> steps) {


        recipeValidator.validate(userId, name, description, servings, ingredients, steps);

        // Check if the recipe exists.
        Recipe existing = recipePersistence.getRecipeById(userId, recipeId);
        if (existing == null) throw new RecipeNotFoundException(ValidationMessages.RECIPE_NOT_FOUND);

        setRecipe(existing, name, description, servings, ingredients, steps);

        // Update the recipe.
        Recipe updated = recipePersistence.updateRecipe(existing);
        if (updated == null) throw new RecipeNotFoundException(ValidationMessages.RECIPE_NOT_FOUND);
        updated.getTimestamps().markUpdated();
        return updated;
    }

    public boolean deleteRecipe(String userId, String recipeId) {
        validateIds(userId, recipeId);

        boolean deleted =  recipePersistence.deleteRecipe(userId, recipeId);

        if (!deleted) {
            throw new RecipeNotFoundException(ValidationMessages.RECIPE_NOT_FOUND);
        }
        return true;
    }

    public Recipe getRecipeById(String userId, String recipeId) {
        validateIds(userId, recipeId);

        Recipe recipe = recipePersistence.getRecipeById(userId, recipeId);

        if (recipe == null) {
            throw new RecipeNotFoundException(ValidationMessages.RECIPE_NOT_FOUND);
        }

        return recipe;
    }

    public List<Recipe> getRecipesByUser(String userId) {
        userValidator.validateUserId(userId);
        return recipePersistence.getRecipesByUser(userId);
    }

        public Recipe previewScaledRecipe(String userId, String recipeId, double multiplier) {
        Recipe original = getRecipeById(userId, recipeId);
        return recipeScaler.scalePreview(original, multiplier);
    }


    public int getEstimatedCookTime(Recipe recipe) {
        return cookTimeEstimator.estimateMinutes(recipe);
    }

    private void setRecipe(Recipe recipe, String name, String description, double servings, List<Ingredient> ingredients, List<InstructionStep> steps) {
        recipe.setName(name.trim());
        recipe.setDescription(description.trim());
        recipe.setServings(servings);
        recipe.setIngredients(ingredients);
        recipe.setSteps(steps);
    }

    private void validateIds(String userId, String recipeId) {
        userValidator.validateUserId(userId);
        recipeValidator.validateRecipeId(recipeId);
    }
}

