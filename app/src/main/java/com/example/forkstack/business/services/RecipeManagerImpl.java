package com.example.forkstack.business.services;

import java.util.*;

import com.example.forkstack.business.validation.RecipeNotFoundException;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import  com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.models.Ingredient;

import java.util.List;


public class RecipeManagerImpl implements RecipeManager {
    private final RecipePersistence recipePersistence;
    private final RecipeValidator recipeValidator;
    private final UserValidator userValidator;


    public RecipeManagerImpl(RecipePersistence recipePersistence, RecipeValidator recipeValidator, UserValidator userValidator) {
        this.recipePersistence = recipePersistence;
        this.recipeValidator = recipeValidator;
        this.userValidator = userValidator;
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

        android.util.Log.d("RecipeManager", "Recipe created with ID: " +
                (recipe.getId()));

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
        if (existing == null) throw new RecipeNotFoundException("Recipe not found.");

        setRecipe(existing, name, description, servings, ingredients, steps);

        // Update the recipe.
        Recipe updated = recipePersistence.updateRecipe(existing);
        if (updated == null) throw new RecipeNotFoundException("Recipe not found.");
        updated.getTimestamps().markUpdated();
        return updated;
    }

    public boolean deleteRecipe(String userId, String recipeId) {
        validateIds(userId, recipeId);

        boolean deleted =  recipePersistence.deleteRecipe(userId, recipeId);

        if (!deleted) {
            throw new RecipeNotFoundException("Recipe not found");
        }
        return true;
    }

    public Recipe getRecipeById(String userId, String recipeId) {
        validateIds(userId, recipeId);

        Recipe recipe = recipePersistence.getRecipeById(userId, recipeId);

        if (recipe == null) {
            throw new RecipeNotFoundException("Recipe not found");
        }

        return recipe;
    }

    public List<Recipe> getRecipesByUser(String userId) {
        userValidator.validateUserId(userId);
        return recipePersistence.getRecipesByUser(userId);
    }

    public Recipe previewScaledRecipe(String userId, String recipeId, double multiplier){
        validateIds(userId, recipeId);

        Recipe original = getRecipeById(userId, recipeId);

        // Scale the recipe.
        double newServings = ServingScaler.scaleServings(original.getServings(), multiplier);
        Recipe scaled = new Recipe(original.getUserId(), original.getName(), original.getDescription(), newServings);
        scaled.setSteps(original.getSteps());

        // Scale the ingredients.
        List<Ingredient> scaledIngredients = new ArrayList<>();
        for (Ingredient ingredient:original.getIngredients()){
            double newQuantity = ServingScaler.scaleAmount(ingredient.getQuantity(), original.getServings(), newServings);
            Ingredient scaledIngredient = new Ingredient(ingredient.getName(), newQuantity, ingredient.getUnit());
            scaledIngredients.add(scaledIngredient);
        }
        scaled.setIngredients(scaledIngredients);

        return scaled;
    }

    public int getTotalCookMinutes(Recipe recipe) {
        if (recipe.getSteps() == null) throw new IllegalArgumentException("Recipe does not have any steps.");

        int total = 0;
        for (InstructionStep s : recipe.getSteps()) {
            if (s instanceof TimedInstructionStep) {
                int minutes = (int) Math.ceil(((TimedInstructionStep) s).getSeconds() / 60.0);
                total += minutes;
            }
        }
        return total;
    }

    /**
     * Sets recipe's fields.
     *
     * @param recipe to set fields for.
     * @param name of the recipe.
     * @param description of the recipe.
     * @param servings of the recipe.
     * @param ingredients of the recipe.
     * @param steps of the recipe.
     */
    private void setRecipe(Recipe recipe, String name, String description, double servings, List<Ingredient> ingredients, List<InstructionStep> steps) {
        recipe.setName(name.trim());
        recipe.setDescription(description.trim());
        recipe.setServings(servings);
        recipe.setIngredients(ingredients);
        recipe.setSteps(steps);
    }

    /**
     * Validates userIds and recipeIds.
     *
     * @param userId of the user performing some action.
     * @param recipeId of the recipe involved in the action.
     */
    private void validateIds(String userId, String recipeId) {
        userValidator.validateUserId(userId);
        recipeValidator.validateRecipeId(recipeId);
    }
}

