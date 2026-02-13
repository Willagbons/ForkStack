package com.example.forkstack.business.services;

import java.util.List;

import com.example.forkstack.models.Recipe;

/**
 * Manages business logic to Recipe entities
 */
public interface RecipeManager {
    Recipe createRecipe(String userId, String name, String description, double servings);

    /**
     * Creates and stores a new recipe for a given user.
     *
     * @param userId of the user creating the recipe
     * @param name the name of the recipe
     * @param servings the number of servings the recipe makes
     * @return the newly created recipe
     */
    Recipe createRecipe(String userId, String name, String description, double servings,
                        List<com.example.forkstack.models.Ingredient> ingredients,
                        List<com.example.forkstack.models.InstructionStep> steps);

    Recipe updateRecipe(String userId, String recipeId, String name, String description, double servings);

    /**
     * Updates an existing recipe belonging to a specific user
     *
     * @param userId of the user attempting the user attempting the update
     * @param recipeId of the recipe to update
     * @param name   of recipe
     * @param servings the updated number of servings
     * @return the updated recipe
     */
    Recipe updateRecipe(String userId, String recipeId, String name, String description, double servings,
                        List<com.example.forkstack.models.Ingredient> ingredients,
                        List<com.example.forkstack.models.InstructionStep> steps);

    /**
     * Deletes a recipe belonging to a specific user.
     *
     * @param userId of the user attempting the deletion
     * @param recipeId of the recipe to delete
     * @return true if the recipe was successfully deleted
     */
    boolean deleteRecipe(String userId, String recipeId);

    /**
     * Retrieves a single recipe by its ID for a given user.
     *
     * @param userId the owner of the recipe
     * @param recipeId the recipe's unique id
     * @return the recipe if found
     */
    Recipe getRecipeById(String userId, String recipeId);

    /**
     * Retrieves all recipes for a given user.
     *
     * @param userId  of user
     * @return a list of recipes owned by the user
     */
    List<Recipe> getRecipesByUser(String userId);

    /**
     * Scales a recipe by a given multiplier.
     *
     * @param userId of the user attempting the scaling
     * @param recipeId of the recipe to scale
     * @param multiplier the amount to scale the recipe by
     * @return the scaled recipe
     */
    Recipe previewScaledRecipe(String userId, String recipeId, double multiplier);

    /**
     * Calculates the total minutes needed to cook.
     * @param recipe that is being cooked.
     * @return the number of minutes needed to completely cook the recipe.
     */
    int getTotalCookMinutes(Recipe recipe);
}
