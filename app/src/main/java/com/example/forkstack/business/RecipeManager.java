package com.example.forkstack.business;

import com.example.forkstack.models.Recipe;
import  com.example.forkstack.persistence.RecipePersistence;

import java.util.List;

/**
* Manages business logic to Recipe entities
*/
public class RecipeManager {

    private final RecipePersistence recipePersistence;

    /**
     * Construct a RecipeManager with the persistence implementation.
     * 
     * @param recipePersistence the persistence layer used to store and retrieve recipes
     */
    public RecipeManager(RecipePersistence recipePersistence) {
        this.recipePersistence = recipePersistence;
    }

    /**
    * Retrieves a single recipe by its ID for a given user.
    *
    * @param userId the owner of the recipe
    * @param recipeId the recipe's unique id
    * @return the recipe if found
    */
    public Recipe getRecipeById(String userId, int recipeId) {
        validateUserId(userId);
        if (recipeId <= 0) {
            throw new IllegalArgumentException("recipeId must be > 0");
        }

        Recipe recipe = recipePersistence.getRecipeById(userId, recipeId);
        if (recipe == null) {
            throw new IllegalArgumentException("Recipe not found");
        }

         return recipe;
    }


    /**
     * Retrieves all recipes for a given user.
     * 
     * @param userId  
     * @return a list of recipes owned by the user
     */
    public List<Recipe> getRecipesByUser(String userId) {
        validateUserId(userId);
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
    public Recipe createRecipe(String userId, String name, int servings,
                               List<com.example.forkstack.models.Ingredient> ingredients,
                               List<com.example.forkstack.models.InstructionStep> steps) {
        validateUserId(userId);
        validateRecipeName(name);
        validateServings(servings);

        Recipe recipe = new Recipe(userId, name.trim(), servings);
        recipe.setIngredients(ingredients);
        recipe.setSteps(steps);

        return recipePersistence.insertRecipe(recipe);
    }

    public Recipe createRecipe(String userId, String name, int servings) {
        return createRecipe(userId, name, servings, List.of(), List.of());
    }


    /**
     * Deletes a recipe belonging to a specific user.
     * 
     * @param userId of the user attempting the deletion
     * @param recipeId of the recipe to delete
     * @return true if the recipe was successfully deleted
     */
    public boolean deleteRecipe(String userId, int recipeId) {
        validateUserId(userId);
        if (recipeId <= 0) {
            throw new IllegalArgumentException("recipeId must be > 0");
        }

        boolean deleted =  recipePersistence.deleteRecipe(userId, recipeId);

        if(!deleted) {
            throw new IllegalArgumentException("Recipe not found");
        }
        return true;
    }

    /**
     * Updates an exisiting recipe belonging to a specific user
     * 
     * @param userId of the user attempting the user attempting the update 
     * @param recipeId of the recipe to update
     * @param name   
     * @param servings the updated number of servings
     * @return the updated recipe
     */
    public Recipe updateRecipe(String userId, int recipeId, String name, int servings,
                               List<com.example.forkstack.models.Ingredient> ingredients,
                               List<com.example.forkstack.models.InstructionStep> steps) {

        validateUserId(userId);
        if (recipeId <= 0) throw new IllegalArgumentException("recipeId must be > 0");
        validateRecipeName(name);
        validateServings(servings);

        Recipe existing = recipePersistence.getRecipeById(userId, recipeId);
        if (existing == null) throw new IllegalArgumentException("Recipe not found");

        existing.setName(name.trim());
        existing.setServings(servings);
        existing.setIngredients(ingredients);
        existing.setSteps(steps);

        Recipe updated = recipePersistence.updateRecipe(existing);
        if (updated == null) throw new IllegalStateException("Recipe update failed");

        return updated;
    }

    public Recipe updateRecipe(String userId, int recipeId, String name, int servings) {
        return updateRecipe(userId, recipeId, name, servings, List.of(), List.of());
    }

    // Validation helpers

    /**
     * Validates that a userId is not null or blank.
     * 
     * @param userId to validate
     * @throws IllegalArgumentException if the userId is null or blank
     */
   private void validateUserId(String userId) {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("userId required");
        }
    }

    /**
     * Validates that a recipe name is not null or blank.
     * 
     * @param name to validate
     * @throws IllegalArgumentException if the recipe name is invalid
     */
    private void validateRecipeName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Recipe name required");
        }
    }

    /**
     * Validates that the number of servings is greater than zero.
     * 
     * @param servings the servings value to validate
     * @throws IllegalArgumentException if servings is less than or equal to zero
     */
    private void validateServings(int servings) {
        if (servings <= 0) {
            throw new IllegalArgumentException("Servings must be > 0");
        }
    }

}

