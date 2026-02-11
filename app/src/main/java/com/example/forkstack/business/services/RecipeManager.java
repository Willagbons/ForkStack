package com.example.forkstack.business.services;

import java.util.List;

import com.example.forkstack.models.Recipe;

/**
 * Manages business logic to Recipe entities
 */
public interface RecipeManager {



    public Recipe createRecipe(String userId, String name, String description, int servings);

    /**
     * Retrieves a single recipe by its ID for a given user.
     *
     * @param userId the owner of the recipe
     * @param recipeId the recipe's unique id
     * @return the recipe if found
     */
    public Recipe getRecipeById(String userId, String recipeId);

    /**
     * Retrieves all recipes for a given user.
     *
     * @param userId  of user
     * @return a list of recipes owned by the user
     */
    public List<Recipe> getRecipesByUser(String userId);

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
                               List<com.example.forkstack.models.InstructionStep> steps);

    /**
     * Deletes a recipe belonging to a specific user.
     *
     * @param userId of the user attempting the deletion
     * @param recipeId of the recipe to delete
     * @return true if the recipe was successfully deleted
     */
    public boolean deleteRecipe(String userId, String recipeId);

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
                               List<com.example.forkstack.models.InstructionStep> steps);

    public Recipe updateRecipe(String userId, String recipeId, String name, String description, int servings);

    /**
     * Scales a recipe by a given multiplier.
     *
     * @param userId of the user attempting the scaling
     * @param recipeId of the recipe to scale
     * @param multiplier the amount to scale the recipe by
     * @return the scaled recipe
     */
    public Recipe previewScaledRecipe(String userId, String recipeId, double multiplier);

    // Future-proof method.
    public Recipe saveScaledRecipe(String userId, String recipeId, double multiplier);
}
