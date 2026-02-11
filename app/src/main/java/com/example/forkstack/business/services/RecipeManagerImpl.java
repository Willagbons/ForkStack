package com.example.forkstack.business.services;

import android.content.res.Resources;

import java.util.*;

import com.example.forkstack.models.Recipe;
import  com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.models.Ingredient;

import java.util.List;

/**
* Manages business logic to Recipe entities
*/
public class RecipeManagerImpl implements RecipeManager {

    private final RecipePersistence recipePersistence;
    private final RecipeValidator recipeValidator;

    /**
     * Construct a RecipeManagerImpl with the persistence implementation.
     * 
     * @param recipePersistence - The persistence layer used to store and retrieve recipes.
     */
    public RecipeManagerImpl(RecipePersistence recipePersistence, RecipeValidator recipeValidator) {
        this.recipePersistence = recipePersistence;
        this.recipeValidator = recipeValidator;
    }

    public Recipe createRecipe(String userId, String name, String description, int servings) {
        return createRecipe(userId, name, description, servings, List.of(), List.of());
    }

    /**
    * Retrieves a single recipe by its ID for a given user.
    *
    * @param userId the owner of the recipe
    * @param recipeId the recipe's unique id
    * @return the recipe if found
    */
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


    /**
     * Retrieves all recipes for a given user.
     * 
     * @param userId  of user
     * @return a list of recipes owned by the user
     */
    public List<Recipe> getRecipesByUser(String userId) {
        if(userId == null || userId.trim().isBlank()){
            throw new IllegalArgumentException("UserId is invalid.");
        }

        return recipePersistence.getRecipesByUser(userId);
    }

    /**
     * Creates and stores a new recipe for a given user. 
     * 
     * @param userId of the user creating the recipe
     * @param name the name of the recipe
     * @param servings the number of servings the recipe makes
     * @return the newly created recipe
     */
    public Recipe createRecipe(String userId, String name, String description, int servings,
                               List<com.example.forkstack.models.Ingredient> ingredients,
                               List<com.example.forkstack.models.InstructionStep> steps) {
        recipeValidator.validate(userId, name, description, servings, ingredients, steps);

        Recipe recipe = new Recipe(userId, name.trim(), description.trim(), servings);
        recipe.setIngredients(ingredients);
        recipe.setSteps(steps);

        return recipePersistence.insertRecipe(recipe);
    }

    /**
     * Deletes a recipe belonging to a specific user.
     * 
     * @param userId of the user attempting the deletion
     * @param recipeId of the recipe to delete
     * @return true if the recipe was successfully deleted
     */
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

    /**
     * Updates an existing recipe belonging to a specific user
     * 
     * @param userId of the user attempting the user attempting the update 
     * @param recipeId of the recipe to update
     * @param name   of recipe
     * @param servings the updated number of servings
     * @return the updated recipe
     */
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

    /**
     * Scales a recipe by a given multiplier.
     *
     * @param userId of the user attempting the scaling
     * @param recipeId of the recipe to scale
     * @param multiplier the amount to scale the recipe by
     * @return the scaled recipe
     */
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

