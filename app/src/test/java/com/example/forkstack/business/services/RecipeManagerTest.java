package com.example.forkstack.business.services;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.forkstack.business.validation.RecipeNotFoundException;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.business.validation.TagValidator;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.business.validation.ValidationException;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.Unit;
import com.example.forkstack.models.dtos.RecipeRequest;
import com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.persistence.TagPersistence;
import com.example.forkstack.persistence.fake.RecipePersistenceStub;
import com.example.forkstack.persistence.fake.TagPersistenceStub;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

public class RecipeManagerTest {

    private RecipeManagerImpl makeManager() {
        RecipePersistence persistence = new RecipePersistenceStub();
        RecipeValidator recipeValidator = new RecipeValidator();
        UserValidator userValidator = new UserValidator();
        RecipeScaler recipeScaler = new RecipeScaler();
        CookTimeEstimator cookTimeEstimator = new CookTimeEstimator();
        TagPersistence tagPersistence = new TagPersistenceStub();
        TagValidator tagValidator = new TagValidator();
        TagManager tagManager = new TagManagerImpl(tagPersistence);
        return new RecipeManagerImpl(persistence, recipeValidator, userValidator, recipeScaler, cookTimeEstimator, tagManager, tagValidator);
    }

    private static RecipeRequest req(String userId, String name, String description, double servings, int calories) {
        return new RecipeRequest(userId, name, description, servings, calories);
    }

    @Test
    void getRecipesByUserRejectsNullUserId() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.getRecipesByUser(null));
    }

    @Test
    void getRecipesByUserRejectsBlankUserId() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.getRecipesByUser("  "));
    }

    @Test
    void createRecipeRejectsNullUserId() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class,
                () -> manager.createRecipe(req(null, "Ratatouille", "Description", 2, 500)));
    }

    @Test
    void createRecipeRejectsNullName() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class,
                () -> manager.createRecipe(req("u1", null, "Description", 3, 500)));
    }

    @Test
    void createRecipeRejectsBlankName() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class,
                () -> manager.createRecipe(req("u1", "   ", "Description", 3, 500)));
    }

    @Test
    void createRecipeRejectsNullDescription() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class,
                () -> manager.createRecipe(req("u1", "name", null, 3, 500)));
    }

    @Test
    void createRecipeRejectsBlankDescription() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class,
                () -> manager.createRecipe(req("u1", "name", "   ", 3, 500)));
    }

    @Test
    void createRecipeRejectsInvalidServings() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class,
                () -> manager.createRecipe(req("u1", "Miso Soup", "Description", 0, 500)));
        assertThrows(ValidationException.class,
                () -> manager.createRecipe(req("u1", "Miso Soup", "Description", -3, 500)));
    }

    @Test
    void createRecipeThenReadShowsItForThatUser() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Ratatouille", "Description", 2, 400));

        List<Recipe> u1Recipes = manager.getRecipesByUser("u1");
        assertEquals(1, u1Recipes.size());
        assertEquals(created.getId(), u1Recipes.get(0).getId());
        assertEquals("Ratatouille", u1Recipes.get(0).getName());
        assertEquals(2, u1Recipes.get(0).getServings());
    }

    @Test
    void recipesAreIsolatedPerUser() {
        RecipeManagerImpl manager = makeManager();

        manager.createRecipe(req("u1", "Recipe A", "Description", 1, 300));
        manager.createRecipe(req("u2", "Recipe B", "Description", 2, 600));

        assertEquals(1, manager.getRecipesByUser("u1").size());
        assertEquals(1, manager.getRecipesByUser("u2").size());
        assertEquals("Recipe A", manager.getRecipesByUser("u1").get(0).getName());
        assertEquals("Recipe B", manager.getRecipesByUser("u2").get(0).getName());
    }

    @Test
    void deleteRecipeRejectsNonPositiveId() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.deleteRecipe("u1", ""));
    }

    @Test
    void deleteRecipeThrowsIfNotFound() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(RecipeNotFoundException.class, () -> manager.deleteRecipe("u1", "9876"));
    }

    @Test
    void deleteRecipeRemovesIt() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "To Delete", "Description", 1, 200));
        assertTrue(manager.deleteRecipe("u1", created.getId()));

        assertEquals(0, manager.getRecipesByUser("u1").size());
    }

    @Test
    void updateRecipeChangesNameAndServings() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Ratatouille", "Description", 2, 400));
        Recipe updated = manager.updateRecipe(created.getId(), req("u1", "Fake Ratatouille", "Description", 4, 400));

        assertEquals(created.getId(), updated.getId());
        assertEquals("Fake Ratatouille", updated.getName());
        assertEquals(4, updated.getServings());
    }

    @Test
    void updateRecipeThrowsIfWrongUser() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Ratatouille", "Description", 2, 400));

        assertThrows(RecipeNotFoundException.class,
                () -> manager.updateRecipe(created.getId(), req("u2", "Hack", "Description", 1, 400)));
    }

    @Test
    void updateRecipe_throwsIfRecipeNotFound() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(RecipeNotFoundException.class,
                () -> manager.updateRecipe("missing-id", req("u1", "Name", "Desc", 2, 400)));
    }

    @Test
    void updateRecipeRejectsBlankName() {
        RecipeManagerImpl manager = makeManager();
        Recipe created = manager.createRecipe(req("u1", "Name", "Desc", 2, 400));

        assertThrows(ValidationException.class,
                () -> manager.updateRecipe(created.getId(), req("u1", "   ", "Desc", 2, 400)));
    }

    @Test
    void getRecipeByIdThrowsIfNotFound() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(RecipeNotFoundException.class, () -> manager.getRecipeById("u1", "nope"));
    }

    @Test
    void getRecipeByIdRejectsBlankRecipeId() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.getRecipeById("u1", "   "));
    }

    @Test
    void createRecipe_trimsNameAndDescription() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "  Ratatouille  ", "  Description  ", 2, 400));

        assertEquals("Ratatouille", created.getName());
        assertEquals("Description", created.getDescription());
    }

    @Test
    void previewScaledRecipe_scalesCorrectly() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(
                req("u1", "Pancakes", "Desc", 2, 350),
                List.of(
                        new Ingredient("Flour", 100, Unit.GRAMS),
                        new Ingredient("Milk", 1, Unit.CUPS)
                ),
                List.of(new InstructionStep("Mix"))
        );

        Recipe scaled = manager.previewScaledRecipe("u1", created.getId(), 2.0);

        assertEquals(4, scaled.getServings());
        assertEquals(2, scaled.getIngredients().size());
        assertEquals(200.0, scaled.getIngredients().get(0).getQuantity());
        assertEquals(2.0, scaled.getIngredients().get(1).getQuantity());
    }

    @Test
    void getEstimatedCookTime_calculatesCeilingMinutes() {
        RecipeManagerImpl manager = makeManager();

        Recipe recipe = new Recipe(req("u1", "R", "D", 2, 10));
        recipe.addStep(new TimedInstructionStep("Simmer", 61));

        assertEquals(2, manager.getEstimatedCookTime(recipe));
    }

    @Test
    void getEstimatedCookTime_returnsZeroIfNoTimedSteps() {
        RecipeManagerImpl manager = makeManager();

        Recipe recipe = new Recipe(req("u1", "R", "D", 2, 10));
        recipe.addStep(new InstructionStep("Chop"));
        recipe.addStep(new InstructionStep("Serve"));

        assertEquals(0, manager.getEstimatedCookTime(recipe));
    }

    @Test
    void recipeValidator_succeedsOnValidIngredient() {
        RecipeValidator validator = new RecipeValidator();
        assertDoesNotThrow(() -> validator.validateIngredient(new Ingredient("Apples", 6, Unit.NONE)));
    }

    @Test
    void recipeValidator_throwsOnNullIngredient() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class, () -> validator.validateIngredient(null));
    }

    @Test
    void recipeValidator_throwsOnNullIngredientName() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class,
                () -> validator.validateIngredient(new Ingredient(null, 1, Unit.GRAMS)));
    }

    @Test
    void recipeValidator_throwsOnEmptyIngredientName() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class,
                () -> validator.validateIngredient(new Ingredient(" ", 1, Unit.GRAMS)));
    }

    @Test
    void recipeValidator_throwsOnNegativeIngredientQuantity() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class,
                () -> validator.validateIngredient(new Ingredient("Apples", -1, Unit.NONE)));
    }

    @Test
    void recipeValidator_throwsOnZeroIngredientQuantity() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class,
                () -> validator.validateIngredient(new Ingredient("Apples", 0, Unit.NONE)));
    }

    @Test
    void recipeValidator_throwsOnNullIngredientUnit() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class,
                () -> validator.validateIngredient(new Ingredient("Apples", 4, null)));
    }

    @Test
    void recipeValidator_succeedsOnValidStep() {
        RecipeValidator validator = new RecipeValidator();
        assertDoesNotThrow(() -> validator.validateStep(new InstructionStep("description")));
        assertDoesNotThrow(() -> validator.validateStep(new TimedInstructionStep("description", 12)));
    }

    @Test
    void recipeValidator_failsOnNullStepDescription() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class,
                () -> validator.validateStep(new InstructionStep(null)));
        assertThrows(ValidationException.class,
                () -> validator.validateStep(new TimedInstructionStep(null, 60)));
    }

    @Test
    void recipeValidator_failsOnNegativeTimedStepTime() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class,
                () -> validator.validateStep(new TimedInstructionStep("description", -1)));
    }

    @Test
    void addTag_addsValidPrebuiltTag() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Pasta", "Desc", 2, 400));
        Recipe updated = manager.addTag("u1", created.getId(), "Vegetarian");

        assertTrue(updated.getTagNames().contains("Vegetarian"));
    }

    @Test
    void addTag_trimsWhitespace() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Desc", 2, 300));
        Recipe updated = manager.addTag("u1", created.getId(), "  Vegan  ");

        assertTrue(updated.getTagNames().contains("Vegan"));
    }

    @Test
    void addTag_rejectsNonPrebuiltTag() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Desc", 2, 300));

        assertThrows(ValidationException.class,
                () -> manager.addTag("u1", created.getId(), "My Custom Tag"));
    }

    @Test
    void addTag_rejectsDuplicateTag() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Desc", 2, 300));
        manager.addTag("u1", created.getId(), "Vegetarian");

        assertThrows(ValidationException.class,
                () -> manager.addTag("u1", created.getId(), "Vegetarian"));
    }

    @Test
    void removeTag_removesExistingTag() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Desc", 2, 300));
        manager.addTag("u1", created.getId(), "Vegetarian");

        Recipe updated = manager.removeTag("u1", created.getId(), "Vegetarian");

        assertTrue(updated.getTagNames().isEmpty());
    }

    @Test
    void removeTag_throwsIfTagNotOnRecipe() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Desc", 2, 300));

        assertThrows(ValidationException.class,
                () -> manager.removeTag("u1", created.getId(), "Vegetarian"));
    }

    @Test
    void replaceTag_replacesOldTagWithNewTag() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Desc", 2, 300));
        manager.addTag("u1", created.getId(), "Vegetarian");

        Recipe updated = manager.replaceTag("u1", created.getId(), "Vegetarian", "Vegan");

        assertTrue(updated.getTagNames().contains("Vegan"));
        assertFalse(updated.getTagNames().contains("Vegetarian"));
    }

    @Test
    void replaceTag_throwsIfOldTagNotOnRecipe() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Desc", 2, 300));

        assertThrows(ValidationException.class,
                () -> manager.replaceTag("u1", created.getId(), "Vegetarian", "Vegan"));
    }

    @Test
    void replaceTag_throwsIfNewTagInvalid() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Desc", 2, 300));
        manager.addTag("u1", created.getId(), "Vegetarian");

        assertThrows(ValidationException.class,
                () -> manager.replaceTag("u1", created.getId(), "Vegetarian", "Custom"));
    }

    @Test
    void syncTags_addsTagsNotCurrentlyOnRecipe() {
        RecipeManagerImpl manager = makeManager();
        Recipe recipe = manager.createRecipe(req("u1", "Soup", "Desc", 2, 300));

        Recipe synced = manager.syncTags("u1", recipe.getId(), Set.of("Vegetarian"));

        assertTrue(synced.getTagNames().contains("Vegetarian"));
    }

    @Test
    void syncTags_removesTagsNotInDesiredSet() {
        RecipeManagerImpl manager = makeManager();
        Recipe recipe = manager.createRecipe(req("u1", "Soup", "Desc", 2, 300));
        manager.addTag("u1", recipe.getId(), "Vegetarian");

        Recipe synced = manager.syncTags("u1", recipe.getId(), Set.of());

        assertTrue(synced.getTagNames().isEmpty());
    }

    @Test
    void syncTags_keepsTagsThatAreInBothSets() {
        RecipeManagerImpl manager = makeManager();
        Recipe recipe = manager.createRecipe(req("u1", "Soup", "Desc", 2, 300));
        manager.addTag("u1", recipe.getId(), "Vegetarian");
        manager.addTag("u1", recipe.getId(), "Vegan");

        Recipe synced = manager.syncTags("u1", recipe.getId(), Set.of("Vegetarian"));

        assertTrue(synced.getTagNames().contains("Vegetarian"));
        assertFalse(synced.getTagNames().contains("Vegan"));
    }

    @Test
    void syncTags_addsAndRemovesSimultaneously() {
        RecipeManagerImpl manager = makeManager();
        Recipe recipe = manager.createRecipe(req("u1", "Soup", "Desc", 2, 300));
        manager.addTag("u1", recipe.getId(), "Vegetarian");

        Recipe synced = manager.syncTags("u1", recipe.getId(), Set.of("Vegan"));

        assertTrue(synced.getTagNames().contains("Vegan"));
        assertFalse(synced.getTagNames().contains("Vegetarian"));
    }

    @Test
    void syncTags_emptyToEmptyChangesNothing() {
        RecipeManagerImpl manager = makeManager();
        Recipe recipe = manager.createRecipe(req("u1", "Soup", "Desc", 2, 300));

        Recipe synced = manager.syncTags("u1", recipe.getId(), Set.of());

        assertTrue(synced.getTagNames().isEmpty());
    }

    @Test
    void syncTags_desiredSetMatchesExistingDoesNothing() {
        RecipeManagerImpl manager = makeManager();
        Recipe recipe = manager.createRecipe(req("u1", "Soup", "Desc", 2, 300));
        manager.addTag("u1", recipe.getId(), "Vegetarian");

        Recipe synced = manager.syncTags("u1", recipe.getId(), Set.of("Vegetarian"));

        assertTrue(synced.getTagNames().contains("Vegetarian"));
        assertFalse(synced.getTagNames().contains("Vegan"));
    }
}