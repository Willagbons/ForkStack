package com.example.forkstack.business.services;

import com.example.forkstack.business.constants.RecipeSortOption;
import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.business.utils.CookTimeEstimator;
import com.example.forkstack.business.utils.DifficultyEstimator;
import com.example.forkstack.business.utils.RecipeScaler;
import com.example.forkstack.business.validation.RecipeNotFoundException;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.business.validation.TagValidator;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.models.Difficulty;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.dtos.RecipeRequest;
import com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.persistence.sqlite.RecipeSortType;
import com.example.forkstack.presentation.helpers.RecipeFilter;

import java.util.List;
import java.util.Set;

public class RecipeManagerImpl implements RecipeManager {
    private final RecipePersistence recipePersistence;
    private final RecipeValidator recipeValidator;
    private final UserValidator userValidator;
    private final RecipeScaler recipeScaler;
    private final CookTimeEstimator cookTimeEstimator;
    private final DifficultyEstimator difficultyEstimator;
    private final TagValidator tagValidator;
    private final TagManager tagManager;

    public RecipeManagerImpl(RecipePersistence recipePersistence, RecipeValidator recipeValidator,
                             UserValidator userValidator, RecipeScaler recipeScaler, CookTimeEstimator cookTimeEstimator, TagManager tagManager, TagValidator tagValidator) {
        this.recipePersistence = recipePersistence;
        this.recipeValidator = recipeValidator;
        this.userValidator = userValidator;
        this.recipeScaler = recipeScaler;
        this.cookTimeEstimator = cookTimeEstimator;
        this.difficultyEstimator = new DifficultyEstimator();
        this.tagManager = tagManager;
        this.tagValidator = tagValidator;
    }

    public Recipe createRecipe(RecipeRequest req) {
        return createRecipe(req, List.of(), List.of(), null);
    }

    public Recipe createRecipe(RecipeRequest req,
                               List<Ingredient> ingredients,
                               List<InstructionStep> steps) {
        return createRecipe(req, ingredients, steps, null);
    }

    public Recipe createRecipe(RecipeRequest req,
                               List<Ingredient> ingredients,
                               List<InstructionStep> steps,
                               String imageUri) {
        recipeValidator.validate(req.getUserId(), req.getName(), req.getDescription(), req.getServings(), req.getCalories(), ingredients, steps);

        Recipe recipe = new Recipe(req);
        recipe.setImagePath(imageUri);

        populateIngredients(recipe, ingredients);
        populateSteps(recipe, steps);
        recipe.setDifficulty(difficultyEstimator.getRecipeDifficulty(recipe));

        return recipePersistence.insertRecipe(recipe);
    }

    public Recipe updateRecipe(String recipeId, RecipeRequest req) {
        return updateRecipe(recipeId, req, List.of(), List.of(), null);
    }

    public Recipe updateRecipe(String recipeId, RecipeRequest req,
                               List<Ingredient> ingredients,
                               List<InstructionStep> steps) {
        return updateRecipe(recipeId, req, ingredients, steps, null);
    }

    public Recipe updateRecipe(String recipeId, RecipeRequest req,
                               List<Ingredient> ingredients,
                               List<InstructionStep> steps,
                               String imageUri) {
        recipeValidator.validate(req.getUserId(), req.getName(), req.getDescription(), req.getServings(), req.getCalories(), ingredients, steps);

        Recipe existing = recipePersistence.getRecipeById(req.getUserId(), recipeId);
        if (existing == null) throw new RecipeNotFoundException(ValidationMessages.RECIPE_NOT_FOUND);

        setRecipe(existing, req.getName(), req.getDescription(), req.getServings(), req.getCalories(), ingredients, steps, imageUri);

        existing.setDifficulty(difficultyEstimator.getRecipeDifficulty(existing));

        Recipe updated = recipePersistence.updateRecipe(existing);
        if (updated == null) throw new RecipeNotFoundException(ValidationMessages.RECIPE_NOT_FOUND);
        updated.getTimestamps().markUpdated();

        return updated;
    }

    public boolean deleteRecipe(String userId, String recipeId) {
        validateIds(userId, recipeId);

        boolean deleted = recipePersistence.deleteRecipe(userId, recipeId);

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

        ensureDifficulty(recipe);

        recipe.getTimestamps().markViewed();
        recipePersistence.updateRecipe(recipe);

        return recipe;
    }

    public List<Recipe> getRecipesByUser(String userId) {
        userValidator.validateUserId(userId);
        List<Recipe> recipes = recipePersistence.getRecipesByUser(userId);
        ensureDifficulty(recipes);
        return recipes;
    }

    public Recipe previewScaledRecipe(String userId, String recipeId, double multiplier) {
        Recipe original = getRecipeById(userId, recipeId);
        return recipeScaler.scalePreview(original, multiplier);
    }

    public int getEstimatedCookTime(Recipe recipe) {
        return cookTimeEstimator.estimateMinutes(recipe);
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

    public Recipe syncTags(String userId, String recipeId, Set<String> desiredTagNames) {
        Recipe recipe = getRecipeById(userId, recipeId);

        recipe.clearTags();
        for (String tag : desiredTagNames) {
            String normalized = tagManager.normalize(tag);
            tagValidator.validateTagName(normalized);
            recipe.addTagName(normalized);
        }

        Recipe updated = recipePersistence.updateRecipe(recipe);
        if (updated == null) {
            throw new RecipeNotFoundException(ValidationMessages.RECIPE_NOT_FOUND);
        }

        updated.getTimestamps().markUpdated();
        return updated;
    }

    public List<Recipe> getRecipes(String userId, RecipeFilter filter, RecipeSortOption sortOption) {
        userValidator.validateUserId(userId);

        Set<String> tags = extractTags(filter);
        Difficulty difficulty = extractDifficulty(filter);

        List<Recipe> recipes = recipePersistence.getRecipes(
                userId,
                tags,
                difficulty,
                mapSortOption(sortOption)
        );

        return recipes;
    }

    private Set<String> extractTags(RecipeFilter filter) {
        Set<String> tags = null;
        if (filter != null && !filter.getActiveTags().isEmpty()) {
            tags = filter.getActiveTags();
        }

        return tags;
    }

    private Difficulty extractDifficulty(RecipeFilter filter) {
        Difficulty difficulty = null;
        if (filter != null) {
            difficulty = filter.getDifficulty();
        }

        return difficulty;
    }

    private void setRecipe(Recipe recipe, String name, String description, double servings,
                           int calories, List<Ingredient> ingredients, List<InstructionStep> steps, String imageUri) {
        recipe.setName(name.trim());
        recipe.setDescription(description.trim());
        recipe.setServings(servings);
        recipe.setCalories(calories);
        recipe.setImagePath(imageUri);

        recipe.clearIngredients();
        populateIngredients(recipe, ingredients);
        recipe.clearSteps();
        populateSteps(recipe, steps);
    }

    private void validateIds(String userId, String recipeId) {
        userValidator.validateUserId(userId);
        recipeValidator.validateRecipeId(recipeId);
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

    private RecipeSortType mapSortOption(RecipeSortOption option) {
        switch(option) {
            case CREATED_ASC: return RecipeSortType.CREATED_ASC;
            case CREATED_DESC: return RecipeSortType.CREATED_DESC;
            case VIEWED_ASC: return RecipeSortType.VIEWED_ASC;
            case VIEWED_DESC: return RecipeSortType.VIEWED_DESC;
            case CALORIES_ASC: return RecipeSortType.CALORIES_ASC;
            case CALORIES_DESC: return RecipeSortType.CALORIES_DESC;
            default:
                throw new IllegalArgumentException("Unknown sort option: " + option);
        }
    }

    @Override
    public Recipe duplicateRecipe(String userId, String recipeId) {
        validateIds(userId, recipeId);

        Recipe original = recipePersistence.getRecipeById(userId, recipeId);
        if (original == null) {
            throw new RecipeNotFoundException(ValidationMessages.RECIPE_NOT_FOUND);
        }

        Recipe duplicate = new Recipe(new RecipeRequest(
                original.getUserId(),
                "Copy of " + original.getName(),
                original.getDescription(),
                original.getServings(),
                original.getCalories()
        ));

        duplicate.setImagePath(original.getImagePath());
        duplicate.setTagNames(original.getTagNames());

        for (Ingredient ingredient : original.getIngredients()) {
            duplicate.addIngredient(new Ingredient(
                    ingredient.getName(),
                    ingredient.getQuantity(),
                    ingredient.getUnit()
            ));
        }

        for (InstructionStep step : original.getSteps()) {
            if (step instanceof TimedInstructionStep timedStep) {
                duplicate.addStep(new TimedInstructionStep(
                        timedStep.getDescription(),
                        timedStep.getSeconds()
                ));
            } else {
                duplicate.addStep(new InstructionStep(step.getDescription()));
            }
        }
        ensureDifficulty(duplicate);

        return recipePersistence.insertRecipe(duplicate);
    }

    private void ensureDifficulty(Recipe recipe) {
        if (recipe != null) {
            recipe.setDifficulty(difficultyEstimator.getRecipeDifficulty(recipe));
        }
    }

    private void ensureDifficulty(List<Recipe> recipes) {
        for (Recipe recipe : recipes) {
            ensureDifficulty(recipe);
        }
    }

    public List<Recipe> searchRecipes(String userId, String query) {
        userValidator.validateUserId(userId);

        if (query == null || query.trim().isEmpty()) {
            return recipePersistence.getRecipesByUser(userId);
        }

        List<Recipe> results = recipePersistence.searchRecipes(userId, query.trim());
        ensureDifficulty(results);
        return results;
    }
}