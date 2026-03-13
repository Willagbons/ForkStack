package com.example.forkstack.business.services;

import com.example.forkstack.business.constants.RecipeSortOption;
import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.business.validation.RecipeNotFoundException;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.business.validation.TagValidator;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.persistence.RecipePersistence;

import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class RecipeManagerImpl implements RecipeManager {
    private final RecipePersistence recipePersistence;
    private final RecipeValidator recipeValidator;
    private final UserValidator userValidator;
    private final RecipeScaler recipeScaler;
    private final CookTimeEstimator cookTimeEstimator;
    private final TagValidator tagValidator;
    private final TagManager tagManager;


    public RecipeManagerImpl(RecipePersistence recipePersistence, RecipeValidator recipeValidator, UserValidator userValidator, TagManager tagManager, TagValidator tagValidator) {
        this.recipePersistence = recipePersistence;
        this.recipeValidator = recipeValidator;
        this.userValidator = userValidator;
        this.recipeScaler = new RecipeScaler();
        this.cookTimeEstimator = new CookTimeEstimator();
        this.tagManager = tagManager;
        this.tagValidator = tagValidator;
    }

    public Recipe createRecipe(String userId, String name, String description, double servings) {
        return createRecipe(userId, name, description, servings, List.of(), List.of());
    }

    public Recipe createRecipe(String userId, String name, String description, double servings,
                               List<Ingredient> ingredients,
                               List<InstructionStep> steps) {
        recipeValidator.validate(userId, name, description, servings, ingredients, steps);

        Recipe recipe = new Recipe(userId, name.trim(), description.trim(), servings);

        populateIngredients(recipe, ingredients);
        populateSteps(recipe, steps);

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

        recipe.getTimestamps().markViewed();
        recipePersistence.updateRecipe(recipe);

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

        recipe.clearIngredients();
        populateIngredients(recipe, ingredients);
        recipe.clearSteps();
        populateSteps(recipe, steps);
    }

    private void validateIds(String userId, String recipeId) {
        userValidator.validateUserId(userId);
        recipeValidator.validateRecipeId(recipeId);
    }

    public Recipe addTag(String userId, String recipeId, String rawTagName) {
        Recipe recipe = getRecipeById(userId, recipeId);

        String normalizedTagName = tagManager.normalize(rawTagName);
        tagValidator.validateTagName(normalizedTagName);
        tagValidator.validateCanAddTag(recipe.getTagNames(), normalizedTagName);

        recipe.addTagName(normalizedTagName);

        Recipe updated = recipePersistence.updateRecipe(recipe);
        if (updated == null) {
            throw new RecipeNotFoundException(ValidationMessages.RECIPE_NOT_FOUND);
        }

        updated.getTimestamps().markUpdated();
        return updated;
    }

    public Recipe removeTag(String userId, String recipeId, String rawTagName) {
        Recipe recipe = getRecipeById(userId, recipeId);

        String normalizedTagName = tagManager.normalize(rawTagName);
        tagValidator.validateCanRemoveTag(recipe.getTagNames(), normalizedTagName);

        recipe.removeTagName(normalizedTagName);

        Recipe updated = recipePersistence.updateRecipe(recipe);
        if (updated == null) {
            throw new RecipeNotFoundException(ValidationMessages.RECIPE_NOT_FOUND);
        }

        updated.getTimestamps().markUpdated();
        return updated;
    }

    public Recipe replaceTag(String userId, String recipeId, String oldRawTagName, String newRawTagName) {
        Recipe recipe = getRecipeById(userId, recipeId);

        String normalizedOldTagName = tagManager.normalize(oldRawTagName);
        String normalizedNewTagName = tagManager.normalize(newRawTagName);

        tagValidator.validateTagName(normalizedNewTagName);
        tagValidator.validateCanReplaceTag(recipe.getTagNames(), normalizedOldTagName, normalizedNewTagName);

        recipe.removeTagName(normalizedOldTagName);
        recipe.addTagName(normalizedNewTagName);

        Recipe updated = recipePersistence.updateRecipe(recipe);
        if (updated == null) {
            throw new RecipeNotFoundException(ValidationMessages.RECIPE_NOT_FOUND);
        }

        updated.getTimestamps().markUpdated();
        return updated;
    }

    private void populateIngredients(Recipe recipe, List<Ingredient> ingredients) {
        ingredients.forEach(ingredient -> {
            recipeValidator.validateIngredient(ingredient);
            recipe.addIngredient(ingredient);
        });
    }

    private void populateSteps(Recipe recipe, List<InstructionStep> steps) {
        steps.forEach(step -> {
            recipeValidator.validateStep(step);
            recipe.addStep(step);
        });
    }

    public Recipe syncTags(String userId, String recipeId, Set<String> desiredTagNames) {
        Recipe recipe = getRecipeById(userId, recipeId);


        Set<String> existingTags = new HashSet<>(recipe.getTagNames());

        for (String tag : existingTags) {
            if (!desiredTagNames.contains(tag)) {
                removeTag(userId, recipeId, tag);
            }
        }

        for (String tag : desiredTagNames) {
            if (!existingTags.contains(tag)) {
                addTag(userId, recipeId, tag);
            }
        }

        return getRecipeById(userId, recipeId);
    }



    public List<Recipe> getRecipesSorted(String userId, RecipeSortOption option) {
        userValidator.validateUserId(userId);
        String column;
        boolean ascending;

        switch(option) {
            case CREATED_ASC:
                column = "created_at";
                ascending = true;
                break;
            case CREATED_DESC:
                column = "created_at";
                ascending = false;
                break;
            case VIEWED_ASC:
                column = "last_viewed_at";
                ascending = true;
                break;
            case VIEWED_DESC:
                column = "last_viewed_at";
                ascending = false;
                break;
            default:
                return recipePersistence.getRecipesByUser(userId);
        }

        return recipePersistence.getRecipesByUserSorted(userId, column, ascending);
    }

    public List<Recipe> getRecipesByTag(String userId, String tagName) {
        userValidator.validateUserId(userId);
        String normalizedTag = tagManager.normalize(tagName);
        return recipePersistence.getRecipesByUserAndTag(userId, normalizedTag);
    }

    public List<Recipe> getRecipes(String userId, String tagFilter, RecipeSortOption sortOption) {
        userValidator.validateUserId(userId);
        if (tagFilter != null) {
            tagFilter = tagManager.normalize(tagFilter);
        }
        return recipePersistence.getRecipes(userId, tagFilter, sortOption);
    }



}

