package com.example.forkstack.business;

import java.util.*;
import com.example.forkstack.models.Recipe;
import  com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;

import java.util.List;

/**
* Manages business logic to Recipe entities
*/
public class RecipeManager {

    private final RecipePersistence recipePersistence;
    private final RecipeValidator recipeValidator;

    /**
     * Construct a RecipeManager with the persistence implementation.
     * 
     * @param recipePersistence the persistence layer used to store and retrieve recipes
     */
    public RecipeManager(RecipePersistence recipePersistence, RecipeValidator recipeValidator) {
        this.recipePersistence = recipePersistence;
        this.recipeValidator = recipeValidator;
    }

    /**
    * Retrieves a single recipe by its ID for a given user.
    *
    * @param userId the owner of the recipe
    * @param recipeId the recipe's unique id
    * @return the recipe if found
    */
    public Recipe getRecipeById(String userId, int recipeId) {
        recipeValidator.validateUserId(userId);
        recipeValidator.validateRecipeId(recipeId);
        if (recipeId <= 0) {
            throw new IllegalArgumentException("recipeId must be > 0");
        }

        Recipe recipe = recipePersistence.getRecipeById(userId, recipeId);

        if (recipe == null) {
            throw new IllegalArgumentException("Recipe not found");
        }
        recipe.markViewed();
        return recipe;
    }


    /**
     * Retrieves all recipes for a given user.
     * 
     * @param userId  of user
     * @return a list of recipes owned by the user
     */
    public List<Recipe> getRecipesByUser(String userId) {
        recipeValidator.validateUserId(userId);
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
        recipeValidator.validateUserId(userId);
        recipeValidator.validateRecipeName(name);
        recipeValidator.validateServings(servings);
        recipeValidator.validateIngredients(ingredients);
        recipeValidator.validateSteps(steps);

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
        recipeValidator.validateUserId(userId);
        recipeValidator.validateRecipeId(recipeId);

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
     * @param name   of recipe
     * @param servings the updated number of servings
     * @return the updated recipe
     */
    public Recipe updateRecipe(String userId, int recipeId, String name, int servings,
                               List<com.example.forkstack.models.Ingredient> ingredients,
                               List<com.example.forkstack.models.InstructionStep> steps) {

        recipeValidator.validateUserId(userId);
        recipeValidator.validateRecipeId(recipeId);
        recipeValidator.validateRecipeName(name);
        recipeValidator.validateServings(servings);
        recipeValidator.validateIngredients(ingredients);
        recipeValidator.validateSteps(steps);


        Recipe existing = recipePersistence.getRecipeById(userId, recipeId);
        if (existing == null) throw new IllegalArgumentException("Recipe not found");

        existing.setName(name.trim());
        existing.setServings(servings);
        existing.setIngredients(ingredients);
        existing.setSteps(steps);

        Recipe updated = recipePersistence.updateRecipe(existing);
        if (updated == null) throw new IllegalStateException("Recipe update failed");
        updated.markUpdated();
        return updated;
    }

    public Recipe updateRecipe(String userId, int recipeId, String name, int servings) {
        return updateRecipe(userId, recipeId, name, servings, List.of(), List.of());
    }

    public Recipe previewScaledRecipe(String userId, int recipeId, double multiplier){
        recipeValidator.validateUserId(userId);
        recipeValidator.validateRecipeId(recipeId);

        Recipe original = getRecipeById(userId, recipeId);

        int newServings = ServingScaler.scaleServings(original.getServings(), multiplier);

        Recipe scaled = new Recipe(original.getUserId(), original.getName(), newServings);


        scaled.setSteps(original.getSteps());

        List<Ingredient> scaledIngredients = new ArrayList<>();

        for (Ingredient ingredient:original.getIngredients()){
            double newQuantity = ServingScaler.scaleAmount(ingredient.getQuantity(), original.getServings(), newServings);

            Ingredient scaledIngredient = new Ingredient(ingredient.getName(), newQuantity, ingredient.getUnit());

            scaledIngredients.add(scaledIngredient);
        }

        scaled.setIngredients(scaledIngredients);

        return scaled;
    }


    public Recipe saveScaledRecipe(String userId, int recipeId, double multiplier){
        Recipe scaled = previewScaledRecipe(userId, recipeId, multiplier);
        return recipePersistence.updateRecipe(scaled);
    }




}

