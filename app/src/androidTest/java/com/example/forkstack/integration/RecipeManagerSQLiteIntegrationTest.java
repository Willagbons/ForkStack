package com.example.forkstack.integration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import android.content.Context;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.forkstack.application.AppServices;
import com.example.forkstack.application.DatabaseManager;
import com.example.forkstack.business.services.RecipeManager;
import com.example.forkstack.business.services.UserService;
import com.example.forkstack.business.validation.RecipeNotFoundException;
import com.example.forkstack.business.validation.ValidationException;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.User;
import com.example.forkstack.models.dtos.RegisterRequest;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;

@RunWith(AndroidJUnit4.class)
public class RecipeManagerSQLiteIntegrationTest {

    private Context context;
    private RecipeManager recipeManager;
    private UserService userService;

    @Before
    public void setUp() {
        context = ApplicationProvider.getApplicationContext();

        context.deleteDatabase("forkstack.db");
        AppServices.reset();
        DatabaseManager.reset();
        DatabaseManager.initialize(context);
        recipeManager = AppServices.getRecipeManager();
        userService = AppServices.getUserService();
    }

    @After
    public void tearDown() {

        AppServices.reset();
        DatabaseManager.reset();

        context.deleteDatabase("forkstack.db");
    }

    @Test
    public void testRecipeSaved_WhenCreateRecipe_ThenCanBeRetrieved() {
        User user = userService.register(new RegisterRequest("will","will@test.com","password123"));
        Recipe created = recipeManager.createRecipe(user.getId(), "Pasta", "Pesto Pasta", 2.0);
        Recipe fetched = recipeManager.getRecipeById(user.getId(), created.getId());

        assertNotNull(fetched);
        assertEquals("Pasta", fetched.getName());
        assertEquals("Pesto Pasta", fetched.getDescription());
        assertEquals(2.0,fetched.getServings(),0.0);
    }

    @Test
    public void testRecipeUpdated_WhenUpdatedRecipe_ThenUpdatedValuesPersist() {
        User user = userService.register(new RegisterRequest("amir","amir@test.com","password123"));
        Recipe created = recipeManager.createRecipe(user.getId(), "Soup", "Tomato Soup",2.0);
        recipeManager.updateRecipe(user.getId(), created.getId(),"Creamy Soup","Creamy Tomato Soup",5.0 );
        Recipe fetched = recipeManager.getRecipeById(user.getId(), created.getId());

        assertEquals("Creamy Soup",fetched.getName());
        assertEquals("Creamy Tomato Soup",fetched.getDescription());
        assertEquals(5.0,fetched.getServings(),0.0);
    }

    @Test
    public void testRecipeDeleted_WhenDeleteRecipe_ThenRecipeCannotBeFetched() {
        User user = userService.register(new RegisterRequest("hayyan","hayyan@test.com","password123"));
        Recipe created = recipeManager.createRecipe(user.getId(),"Toast","Burnt Toast",1.0);

        assertTrue(recipeManager.deleteRecipe(user.getId(), created.getId()));
        assertThrows(RecipeNotFoundException.class,() -> recipeManager.getRecipeById(user.getId(),created.getId()));
    }

    @Test
    public void testRecipesAreIsolated_WhenFetchingByUser_ThenOnlyOwnRecipesReturned() {
        User user1 = userService.register(new RegisterRequest("hayyan","hayyan@test.com","password123"));
        User user2 = userService.register(new RegisterRequest("amir","amir@test.com","password123"));

        recipeManager.createRecipe(user1.getId(),"Toast","Burnt Toast",1.0);
        recipeManager.createRecipe(user2.getId(), "Soup", "Tomato Soup",2.0);
        recipeManager.createRecipe(user2.getId(), "Pasta", "Rasta Pasta",44.0);

        List<Recipe> user1Recipes = recipeManager.getRecipesByUser(user1.getId());
        List<Recipe> user2Recipes = recipeManager.getRecipesByUser(user2.getId());

        assertEquals(1, user1Recipes.size());
        assertEquals(2, user2Recipes.size());

        for (Recipe recipe : user1Recipes) {
            assertEquals(user1.getId(), recipe.getUserId());
        }

        for (Recipe recipe : user2Recipes) {
            assertEquals(user2.getId(), recipe.getUserId());
        }
    }

    @Test
    public void testTagsPersist_WhenAddedToRecipe_ThenRetrievedFromSQLite() {

        User user = userService.register(new RegisterRequest("will","will@test.com","password123"));
        Recipe created = recipeManager.createRecipe( user.getId(), "Salad", "Fresh salad", 2.0 );
        recipeManager.addTag(user.getId(), created.getId(), "Vegetarian");
        recipeManager.addTag(user.getId(), created.getId(), "Under 30 Minutes");
        Recipe fetched = recipeManager.getRecipeById(user.getId(), created.getId());

        assertTrue(fetched.getTagNames().contains("Vegetarian"));
        assertTrue(fetched.getTagNames().contains("Under 30 Minutes"));
        assertEquals(2, fetched.getTagNames().size());
    }

    @Test
    public void testTagChangesPersist_WhenRemoveAndReplaceTag_ThenSQLiteReflectsChanges() {
        User user = userService.register(new RegisterRequest("will","will@test.com","password123"));
        Recipe created = recipeManager.createRecipe( user.getId(), "Wrap", "Quick wrap", 1.0 );
        recipeManager.addTag(user.getId(), created.getId(), "Vegetarian");
        recipeManager.addTag(user.getId(), created.getId(), "Under 30 Minutes");
        recipeManager.replaceTag( user.getId(), created.getId(), "Vegetarian", "Vegan" );
        recipeManager.removeTag( user.getId(), created.getId(), "Under 30 Minutes" );
        Recipe fetched = recipeManager.getRecipeById(user.getId(), created.getId()); assertTrue(fetched.getTagNames().contains("Vegan"));

        assertFalse(fetched.getTagNames().contains("Vegetarian"));
        assertFalse(fetched.getTagNames().contains("Under 30 Minutes"));
        assertEquals(1, fetched.getTagNames().size());
    }

    @Test
    public void testRecipePersists_WhenServicesAndDatabaseAreRecreated_ThenRecipeStillExists() {
        User user = userService.register(new RegisterRequest("will","will@test.com","password123"));
        Recipe created = recipeManager.createRecipe( user.getId(), "Chili", "Bean chili", 4.0 );
        recipeManager.addTag(user.getId(), created.getId(), "High-Calorie");
        AppServices.reset();
        DatabaseManager.reset();
        DatabaseManager.initialize(context);
        recipeManager = AppServices.getRecipeManager();
        Recipe fetched = recipeManager.getRecipeById(user.getId(), created.getId());

        assertEquals("Chili", fetched.getName());
        assertEquals("Bean chili", fetched.getDescription());
        assertEquals(4.0, fetched.getServings(), 0.0);
        assertTrue(fetched.getTagNames().contains("High-Calorie"));
    }

    @Test
    public void testRecipeAccessRejected_WhenWrongUserRequestsRecipe_ThenThrowsNotFound() {
        User user1 = userService.register(new RegisterRequest("hayyan","hayyan@test.com","password123"));
        User user2 = userService.register(new RegisterRequest("amir","amir@test.com","password123"));
        Recipe created = recipeManager.createRecipe( user1.getId(), "Private Recipe", "Secret", 2.0 );

        assertThrows( RecipeNotFoundException.class, () -> recipeManager.getRecipeById(user2.getId(), created.getId()) );
    }

    @Test
    public void testInvalidTagRejected_WhenAddTagWithUnknownTag_ThenThrowsValidationException() {
        User user = userService.register(new RegisterRequest("will","will@test.com","password123"));
        Recipe created = recipeManager.createRecipe( user.getId(), "Burger", "Big burger", 1.0 );
        assertThrows( ValidationException.class, () -> recipeManager.addTag(user.getId(), created.getId(), "Not A Real Tag") );
    }
}
