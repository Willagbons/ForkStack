package com.example.forkstack.business.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.forkstack.business.validation.RecipeNotFoundException;
import com.example.forkstack.business.validation.ValidationException;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.Unit;

import org.junit.jupiter.api.Test;

import java.util.List;

public class RecipeManagerCRUDTest extends RecipeManagerStubTestSupport {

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
                () -> manager.createRecipe(req(null, "Ratatouille", "Yummy Recipe", 2, 500)));
    }

    @Test
    void createRecipeRejectsNullName() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class,
                () -> manager.createRecipe(req("u1", null, "Yummy Recipe", 3, 500)));
    }

    @Test
    void createRecipeRejectsBlankName() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class,
                () -> manager.createRecipe(req("u1", "   ", "Yummy Recipe", 3, 500)));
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
                () -> manager.createRecipe(req("u1", "Miso Soup", "Yummy Recipe", 0, 500)));

        assertThrows(ValidationException.class,
                () -> manager.createRecipe(req("u1", "Miso Soup", "Yummy Recipe", -3, 500)));
    }

    @Test
    void createRecipeThenReadShowsItForThatUser() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Ratatouille", "Yummy Recipe", 2, 400));

        List<Recipe> u1Recipes = manager.getRecipesByUser("u1");
        assertEquals(1, u1Recipes.size());
        assertEquals(created.getId(), u1Recipes.get(0).getId());
        assertEquals("Ratatouille", u1Recipes.get(0).getName());
        assertEquals(2, u1Recipes.get(0).getServings());
    }

    @Test
    void recipesAreIsolatedPerUser() {
        RecipeManagerImpl manager = makeManager();

        manager.createRecipe(req("u1", "Recipe A", "Yummy Recipe", 1, 300));
        manager.createRecipe(req("u2", "Recipe B", "Nasty Recipe", 2, 600));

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

        Recipe created = manager.createRecipe(req("u1", "To Delete", "Remove Me!!", 1, 200));
        assertTrue(manager.deleteRecipe("u1", created.getId()));

        assertEquals(0, manager.getRecipesByUser("u1").size());
    }

    @Test
    void updateRecipeChangesNameAndServings() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Ratatouille", "Patty", 2, 400));
        Recipe updated = manager.updateRecipe(
                created.getId(),
                req("u1", "Fake Ratatouille", "Patty", 4, 400)
        );

        assertEquals(created.getId(), updated.getId());
        assertEquals("Fake Ratatouille", updated.getName());
        assertEquals(4, updated.getServings());
    }

    @Test
    void updateRecipeThrowsIfWrongUser() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Ratatouille", "Pasta", 2, 400));

        assertThrows(RecipeNotFoundException.class,
                () -> manager.updateRecipe(created.getId(), req("u2", "Hacker", "Pasta", 1, 400)));
    }

    @Test
    void updateRecipeThrowsIfRecipeNotFound() {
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
        assertThrows(RecipeNotFoundException.class, () -> manager.getRecipeById("u1", "none"));
    }

    @Test
    void getRecipeByIdRejectsBlankRecipeId() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.getRecipeById("u1", "   "));
    }

    @Test
    void createRecipeTrimsNameAndDescription() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "  Ratatouille  ", "  Pasta  ", 2, 400));

        assertEquals("Ratatouille", created.getName());
        assertEquals("Pasta", created.getDescription());
    }

    @Test
    void previewScaledRecipe_scalesIngredientsAndServings() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(
                req("u1", "Pancakes", "Yummy", 2, 350),
                List.of(
                        new Ingredient("Flour", 100, Unit.GRAMS),
                        new Ingredient("Milk", 1, Unit.CUPS)
                ),
                List.of(new InstructionStep("Mix"))
        );

        Recipe scaled = manager.previewScaledRecipe("u1", created.getId(), 2.0);

        assertEquals(4, scaled.getServings());
        assertEquals(200.0, scaled.getIngredients().get(0).getQuantity());
        assertEquals(2.0, scaled.getIngredients().get(1).getQuantity());
    }

    @Test
    void previewScaledRecipe_multiplierOfOneReturnsSameQuantities() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(
                req("u1", "Soup", "Yummy", 2, 200),
                List.of(new Ingredient("Water", 500, Unit.MILLILITERS)),
                List.of(new InstructionStep("Boil"))
        );

        Recipe scaled = manager.previewScaledRecipe("u1", created.getId(), 1.0);

        assertEquals(2, scaled.getServings());
        assertEquals(500.0, scaled.getIngredients().get(0).getQuantity());
    }

    @Test
    void previewScaledRecipe_throwsIfRecipeNotFound() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(RecipeNotFoundException.class,
                () -> manager.previewScaledRecipe("u1", "missing", 2.0));
    }

    @Test
    void getEstimatedCookTime_delegatesToEstimator() {
        RecipeManagerImpl manager = makeManager();

        Recipe recipe = new Recipe(req("u1", "R", "coook", 2, 10));
        recipe.addStep(new TimedInstructionStep("Simmer", 61));

        assertEquals(2, manager.getEstimatedCookTime(recipe));
    }

    @Test
    void getEstimatedCookTime_returnsZeroWithNoTimedSteps() {
        RecipeManagerImpl manager = makeManager();

        Recipe recipe = new Recipe(req("u1", "R", "coook", 2, 10));
        recipe.addStep(new InstructionStep("Chop"));

        assertEquals(0, manager.getEstimatedCookTime(recipe));
    }
}