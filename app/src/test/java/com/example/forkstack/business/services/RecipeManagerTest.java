package com.example.forkstack.business.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.forkstack.business.validation.RecipeNotFoundException;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.business.validation.ValidationException;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.persistence.fake.RecipePersistenceStub;

import org.junit.jupiter.api.Test;

import java.util.List;

/**
 * Unit tests for {@link RecipeManagerImpl}.
 *
 * These tests verify that the RecipeManagerImpl correctly handles
 * normal and exceptional cases for recipe CRUD.
 */
public class RecipeManagerTest {

    private RecipeManagerImpl makeManager() {
        RecipePersistence persistence = new RecipePersistenceStub();
        RecipeValidator recipeValidator = new RecipeValidator();
        UserValidator userValidator = new UserValidator();
        return new RecipeManagerImpl(persistence, recipeValidator, userValidator);
    }

    // Read tests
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

    // Create tests
    @Test
    void createRecipeRejectsNullUserId() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.createRecipe(null, "Ratatouille", "Description", 2));
    }

    @Test
    void createRecipeRejectsNullName() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.createRecipe("u1", null, "Description", 3));
    }

    @Test
    void createRecipeRejectsBlankName() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.createRecipe("u1", "   ", "Description", 3));
    }

    @Test
    void createRecipeRejectsNullDescription() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.createRecipe("u1", "name", null, 3));
    }

    @Test
    void createRecipeRejectsBlankDescription() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.createRecipe("u1", "name", "   ", 3));
    }

    @Test
    void createRecipeRejectsInvalidServings() {
        RecipeManagerImpl manager = makeManager();
        assertThrows(ValidationException.class, () -> manager.createRecipe("u1", "Miso Soup", "Description", 0));
        assertThrows(ValidationException.class, () -> manager.createRecipe("u1", "Miso Soup", "Description", -3));
    }

    @Test
    void createRecipeThenReadShowsItForThatUser() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe("u1", "Ratatouille", "Description", 2);

        List<Recipe> u1Recipes = manager.getRecipesByUser("u1");
        assertEquals(1, u1Recipes.size());
        assertEquals(created.getId(), u1Recipes.get(0).getId());
        assertEquals("Ratatouille", u1Recipes.get(0).getName());
        assertEquals(2, u1Recipes.get(0).getServings());
    }

    @Test
    void recipesAreIsolatedPerUser() {
        RecipeManagerImpl manager = makeManager();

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

        Recipe created = manager.createRecipe("u1", "To Delete", "Description", 1);
        assertTrue(manager.deleteRecipe("u1", created.getId()));

        assertEquals(0, manager.getRecipesByUser("u1").size());
    }

    @Test
    void updateRecipeChangesNameAndServings() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe("u1", "Ratatouille", "Description", 2);

        Recipe updated = manager.updateRecipe("u1", created.getId(), "Fake Ratatouille", "Description",  4);

        assertEquals(created.getId(), updated.getId());
        assertEquals("Fake Ratatouille", updated.getName());
        assertEquals(4, updated.getServings());
    }

    @Test
    void updateRecipeThrowsIfWrongUser() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe("u1", "Ratatouille", "Description", 2);

        assertThrows(RecipeNotFoundException.class,
                () -> manager.updateRecipe("u2", created.getId(), "Hack", "Description",  1));
    }
}
