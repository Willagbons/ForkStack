package com.example.forkstack.business.services;

import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.persistence.fake.RecipePersistenceStub;
import org.junit.jupiter.api.Test;
import com.example.forkstack.business.validation.ValidationException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link RecipeManager}.
 *
 * These tests verify that the RecipeManager correctly handles
 * normal and exceptional cases for recipe CRUD.
 */
public class RecipeManagerTest {

    private RecipeManager makeManager() {
        RecipePersistence persistence = new RecipePersistenceStub();
        RecipeValidator validator = new RecipeValidator();
        return new RecipeManager(persistence, validator);
    }

    // Read tests
    @Test
    void getRecipesByUserRejectsNullUserId() {
        RecipeManager manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.getRecipesByUser(null));
    }

    @Test
    void getRecipesByUserRejectsBlankUserId() {
        RecipeManager manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.getRecipesByUser("  "));
    }

    // Create tests
    @Test
    void createRecipeRejectsNullUserId() {
        RecipeManager manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.createRecipe(null, "Ratatouille", "Description", 2));
    }

    @Test
    void createRecipeRejectsNullName() {
        RecipeManager manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.createRecipe("u1", null, "Description", 3));
    }

    @Test
    void createRecipeRejectsBlankName() {
        RecipeManager manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.createRecipe("u1", "   ", "Description", 3));
    }

    @Test
    void createRecipeRejectsInvalidServings() {
        RecipeManager manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.createRecipe("u1", "Miso Soup", "Description", 0));
        assertThrows(ValidationException.class, () -> manager.createRecipe("u1", "Miso Soup", "Description", -3));
    }

    @Test
    void createRecipeThenReadShowsItForThatUser() {
        RecipeManager manager = makeManager();

        Recipe created = manager.createRecipe("u1", "Ratatouille", "Description", 2);

        List<Recipe> u1Recipes = manager.getRecipesByUser("u1");
        assertEquals(1, u1Recipes.size());
        assertEquals(created.getId(), u1Recipes.get(0).getId());
        assertEquals("Ratatouille", u1Recipes.get(0).getName());
        assertEquals(2, u1Recipes.get(0).getServings());
    }

    @Test
    void recipesAreIsolatedPerUser() {
        RecipeManager manager = makeManager();

        manager.createRecipe("u1", "Recipe A", "Description", 1);
        manager.createRecipe("u2", "Recipe B", "Description", 2);

        assertEquals(1, manager.getRecipesByUser("u1").size());
        assertEquals(1, manager.getRecipesByUser("u2").size());
        assertEquals("Recipe A", manager.getRecipesByUser("u1").get(0).getName());
        assertEquals("Recipe B", manager.getRecipesByUser("u2").get(0).getName());
    }

    // Delete tests
    @Test
    void deleteRecipeRejectsNonPositiveId() {
        RecipeManager manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.deleteRecipe("u1", 0));
    }

    @Test
    void deleteRecipeThrowsIfNotFound() {
        RecipeManager manager = makeManager();
        assertThrows(IllegalArgumentException.class, () -> manager.deleteRecipe("u1", 9999));
    }

    @Test
    void deleteRecipeRemovesIt() {
        RecipeManager manager = makeManager();

        Recipe created = manager.createRecipe("u1", "To Delete", "Description", 1);
        assertTrue(manager.deleteRecipe("u1", created.getId()));

        assertEquals(0, manager.getRecipesByUser("u1").size());
    }

    // Update tests
    @Test
    void updateRecipeRejectsNonPositiveId() {
        RecipeManager manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.updateRecipe("u1", 0, "Rasta Pasta", "Description", 2));
    }

    @Test
    void updateRecipeChangesNameAndServings() {
        RecipeManager manager = makeManager();

        Recipe created = manager.createRecipe("u1", "Ratatouille", "Description", 2);

        Recipe updated = manager.updateRecipe("u1", created.getId(), "Fake Ratatouille", "Description",  4);

        assertEquals(created.getId(), updated.getId());
        assertEquals("Fake Ratatouille", updated.getName());
        assertEquals(4, updated.getServings());
    }

    @Test
    void updateRecipeThrowsIfWrongUser() {
        RecipeManager manager = makeManager();

        Recipe created = manager.createRecipe("u1", "Ratatouille", "Description", 2);

        assertThrows(IllegalArgumentException.class,
                () -> manager.updateRecipe("u2", created.getId(), "Hack", "Description",  1));
    }
}
