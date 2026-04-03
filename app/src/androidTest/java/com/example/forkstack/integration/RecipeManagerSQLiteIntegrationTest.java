package com.example.forkstack.integration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.forkstack.application.AppServices;
import com.example.forkstack.application.DatabaseManager;
import com.example.forkstack.business.constants.RecipeSortOption;
import com.example.forkstack.business.services.RecipeManager;
import com.example.forkstack.business.services.UserService;
import com.example.forkstack.business.validation.RecipeNotFoundException;
import com.example.forkstack.business.validation.ValidationException;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.Unit;
import com.example.forkstack.models.User;
import com.example.forkstack.models.dtos.RecipeRequest;
import com.example.forkstack.models.dtos.RegisterRequest;
import com.example.forkstack.presentation.helpers.RecipeFilter;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;

@RunWith(AndroidJUnit4.class)
public class RecipeManagerSQLiteIntegrationTest extends BaseSQLiteIntegrationTest {

    private RecipeManager recipeManager;
    private UserService userService;

    @Before
    public void initServices() {
        recipeManager = AppServices.getRecipeManager();
        userService = AppServices.getUserService();
    }

    private static RecipeRequest req(String userId, String name, String description, double servings, int calories) {
        return new RecipeRequest(userId, name, description, servings, calories);
    }

    @Test
    public void testRecipeSaved_WhenCreateRecipe_ThenCanBeRetrieved() {
        User user = userService.register(new RegisterRequest("will", "will@test.com", "password123"));
        Recipe created = recipeManager.createRecipe(req(user.getId(), "Pasta", "Pesto Pasta", 2.0, 450));
        Recipe fetched = recipeManager.getRecipeById(user.getId(), created.getId());

        assertNotNull(fetched);
        assertEquals("Pasta", fetched.getName());
        assertEquals("Pesto Pasta", fetched.getDescription());
        assertEquals(450, fetched.getCalories());
    }

    @Test
    public void testRecipeUpdated_WhenUpdatedRecipe_ThenUpdatedValuesPersist() {
        User user = userService.register(new RegisterRequest("amir", "amir@test.com", "password123"));
        Recipe created = recipeManager.createRecipe(req(user.getId(), "Soup", "Tomato Soup", 2.0, 200));

        recipeManager.updateRecipe(
                created.getId(),
                req(user.getId(), "Creamy Soup", "Creamy Tomato Soup", 5.0, 600),
                List.of(),
                List.of(),
                null
        );

        Recipe fetched = recipeManager.getRecipeById(user.getId(), created.getId());

        assertEquals("Creamy Soup", fetched.getName());
        assertEquals(600, fetched.getCalories());
        assertEquals(5.0, fetched.getServings(), 0.0);
    }

    @Test
    public void testRecipeDeleted_WhenDeleteRecipe_ThenRecipeCannotBeFetched() {
        User user = userService.register(new RegisterRequest("hayyan", "hayyan@test.com", "password123"));
        Recipe created = recipeManager.createRecipe(req(user.getId(), "Toast", "Burnt Toast", 1.0, 150));

        assertTrue(recipeManager.deleteRecipe(user.getId(), created.getId()));
        assertThrows(RecipeNotFoundException.class, () -> recipeManager.getRecipeById(user.getId(), created.getId()));
    }

    @Test
    public void testRecipesAreIsolated_WhenFetchingByUser_ThenOnlyOwnRecipesReturned() {
        User user1 = userService.register(new RegisterRequest("hayyan", "hayyan@test.com", "password123"));
        User user2 = userService.register(new RegisterRequest("amir", "amir@test.com", "password123"));

        recipeManager.createRecipe(req(user1.getId(), "Toast", "Burnt Toast", 1.0, 150));
        recipeManager.createRecipe(req(user2.getId(), "Soup", "Tomato Soup", 2.0, 200));
        recipeManager.createRecipe(req(user2.getId(), "Pasta", "Rasta Pasta", 44.0, 500));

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
        User user = userService.register(new RegisterRequest("will", "will@test.com", "password123"));
        Recipe created = recipeManager.createRecipe(req(user.getId(), "Salad", "Fresh salad", 2.0, 300));
        recipeManager.addTag(user.getId(), created.getId(), "Vegetarian");
        recipeManager.addTag(user.getId(), created.getId(), "Under 30 Minutes");
        Recipe fetched = recipeManager.getRecipeById(user.getId(), created.getId());

        assertTrue(fetched.getTagNames().contains("Vegetarian"));
        assertTrue(fetched.getTagNames().contains("Under 30 Minutes"));
        assertEquals(2, fetched.getTagNames().size());
    }

    @Test
    public void testTagChangesPersist_WhenRemoveAndReplaceTag_ThenSQLiteReflectsChanges() {
        User user = userService.register(new RegisterRequest("will", "will@test.com", "password123"));
        Recipe created = recipeManager.createRecipe(req(user.getId(), "Wrap", "Quick wrap", 1.0, 400));
        recipeManager.addTag(user.getId(), created.getId(), "Vegetarian");
        recipeManager.addTag(user.getId(), created.getId(), "Under 30 Minutes");
        recipeManager.replaceTag(user.getId(), created.getId(), "Vegetarian", "Vegan");
        recipeManager.removeTag(user.getId(), created.getId(), "Under 30 Minutes");
        Recipe fetched = recipeManager.getRecipeById(user.getId(), created.getId());

        assertTrue(fetched.getTagNames().contains("Vegan"));
        assertFalse(fetched.getTagNames().contains("Vegetarian"));
        assertFalse(fetched.getTagNames().contains("Under 30 Minutes"));
        assertEquals(1, fetched.getTagNames().size());
    }

    @Test
    public void testRecipePersists_WhenServicesAndDatabaseAreRecreated_ThenRecipeStillExists() {
        User user = userService.register(new RegisterRequest("will", "will@test.com", "password123"));
        Recipe created = recipeManager.createRecipe(req(user.getId(), "Chili", "Bean chili", 4.0, 550));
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
        User user1 = userService.register(new RegisterRequest("hayyan", "hayyan@test.com", "password123"));
        User user2 = userService.register(new RegisterRequest("amir", "amir@test.com", "password123"));
        Recipe created = recipeManager.createRecipe(req(user1.getId(), "Private Recipe", "Secret", 2.0, 300));

        assertThrows(RecipeNotFoundException.class, () -> recipeManager.getRecipeById(user2.getId(), created.getId()));
    }

    @Test
    public void testInvalidTagRejected_WhenAddTagWithUnknownTag_ThenThrowsValidationException() {
        User user = userService.register(new RegisterRequest("will", "will@test.com", "password123"));
        Recipe created = recipeManager.createRecipe(req(user.getId(), "Burger", "Big burger", 1.0, 700));

        assertThrows(ValidationException.class, () -> recipeManager.addTag(user.getId(), created.getId(), "Not A Real Tag"));
    }

    @Test
    public void testIngredientsAndStepsPersist_WhenRecipeCreated_ThenReloadMatchesOriginal() {
        User user = userService.register(new RegisterRequest("ingsteps", "ingsteps@test.com", "password123"));

        Recipe created = recipeManager.createRecipe(
                new RecipeRequest(user.getId(), "Pasta Bake", "Cheesy pasta", 4.0, 700),
                List.of(
                        new Ingredient("Pasta", 500, Unit.GRAMS),
                        new Ingredient("Cheese", 200, Unit.GRAMS)
                ),
                List.of(
                        new InstructionStep("Boil pasta"),
                        new TimedInstructionStep("Bake in oven", 1800)
                ),
                null
        );

        Recipe fetched = recipeManager.getRecipeById(user.getId(), created.getId());

        assertEquals(2, fetched.getIngredients().size());

        assertTrue(fetched.getIngredients().stream().anyMatch(i ->
                i.getName().equals("Pasta") &&
                        i.getQuantity() == 500.0 &&
                        i.getUnit() == Unit.GRAMS
        ));

        assertTrue(fetched.getIngredients().stream().anyMatch(i ->
                i.getName().equals("Cheese") &&
                        i.getQuantity() == 200.0 &&
                        i.getUnit() == Unit.GRAMS
        ));

        assertEquals(2, fetched.getSteps().size());

        assertTrue(fetched.getSteps().stream().anyMatch(s ->
                s.getDescription().equals("Boil pasta")
        ));

        assertTrue(fetched.getSteps().stream().anyMatch(s ->
                s.getDescription().equals("Bake in oven") &&
                        s instanceof TimedInstructionStep &&
                        ((TimedInstructionStep) s).getSeconds() == 1800
        ));
    }

    @Test
    public void testIngredientsAndStepsPersist_WhenRecipeUpdated_ThenReloadReflectsChanges() {
        User user = userService.register(new RegisterRequest("updatesteps", "updatesteps@test.com", "password123"));

        Recipe created = recipeManager.createRecipe(
                new RecipeRequest(user.getId(), "Soup", "Simple soup", 2.0, 200),
                List.of(
                        new Ingredient("Water", 500, Unit.MILLILITERS)
                ),
                List.of(
                        new InstructionStep("Boil water")
                ),
                null
        );

        recipeManager.updateRecipe(
                created.getId(),
                new RecipeRequest(user.getId(), "Loaded Soup", "Soup with vegetables", 3.0, 350),
                List.of(
                        new Ingredient("Water", 750, Unit.MILLILITERS),
                        new Ingredient("Carrots", 2, Unit.NONE)
                ),
                List.of(
                        new InstructionStep("Prep vegetables"),
                        new TimedInstructionStep("Simmer", 1200)
                ),
                null
        );

        Recipe fetched = recipeManager.getRecipeById(user.getId(), created.getId());

        assertEquals(2, fetched.getIngredients().size());

        assertTrue(fetched.getIngredients().stream().anyMatch(i ->
                i.getName().equals("Water") &&
                        i.getQuantity() == 750.0
        ));

        assertTrue(fetched.getIngredients().stream().anyMatch(i ->
                i.getName().equals("Carrots") &&
                        i.getQuantity() == 2.0
        ));

        assertEquals(2, fetched.getSteps().size());

        assertTrue(fetched.getSteps().stream().anyMatch(s ->
                s.getDescription().equals("Prep vegetables")
        ));

        assertTrue(fetched.getSteps().stream().anyMatch(s ->
                s.getDescription().equals("Simmer") &&
                        s instanceof TimedInstructionStep &&
                        ((TimedInstructionStep) s).getSeconds() == 1200
        ));
    }

    @Test
    public void testImagePathPersists_WhenRecipeCreatedAndUpdated_ThenReloadMatchesSavedImage() {
        User user = userService.register(new RegisterRequest("imageuser", "imageuser@test.com", "password123"));

        String initialImage = "android.resource://com.example.forkstack/123";
        String updatedImage = "android.resource://com.example.forkstack/456";

        Recipe created = recipeManager.createRecipe(
                new RecipeRequest(user.getId(), "Image Recipe", "Has image", 2.0, 100),
                List.of(),
                List.of(),
                initialImage
        );

        Recipe fetchedAfterCreate = recipeManager.getRecipeById(user.getId(), created.getId());
        assertEquals(initialImage, fetchedAfterCreate.getImagePath());

        recipeManager.updateRecipe(
                created.getId(),
                new RecipeRequest(user.getId(), "Image Recipe Updated", "Has updated image", 2.0, 100),
                List.of(),
                List.of(),
                updatedImage
        );

        Recipe fetchedAfterUpdate = recipeManager.getRecipeById(user.getId(), created.getId());
        assertEquals(updatedImage, fetchedAfterUpdate.getImagePath());
    }

    @Test
    public void testDuplicateRecipePersists_WhenRecipeDuplicated_ThenDuplicateHasCopiedDataAndDifferentId() {
        User user = userService.register(new RegisterRequest("dupuser", "dupuser@test.com", "password123"));

        Recipe original = recipeManager.createRecipe(
                new RecipeRequest(user.getId(), "Original Pasta", "Original recipe", 2.0, 500),
                List.of(
                        new Ingredient("Pasta", 200, Unit.GRAMS)
                ),
                List.of(
                        new InstructionStep("Boil pasta"),
                        new TimedInstructionStep("Cook sauce", 900)
                ),
                "android.resource://com.example.forkstack/999"
        );

        recipeManager.addTag(user.getId(), original.getId(), "Vegetarian");

        Recipe duplicate = recipeManager.duplicateRecipe(user.getId(), original.getId());

        Recipe fetchedDuplicate = recipeManager.getRecipeById(user.getId(), duplicate.getId());
        Recipe fetchedOriginal = recipeManager.getRecipeById(user.getId(), original.getId());

        assertNotNull(fetchedDuplicate);
        assertNotEquals(fetchedOriginal.getId(), fetchedDuplicate.getId());
        assertEquals("Copy of " + fetchedOriginal.getName(), fetchedDuplicate.getName());
        assertEquals(fetchedOriginal.getDescription(), fetchedDuplicate.getDescription());
        assertEquals(fetchedOriginal.getServings(), fetchedDuplicate.getServings(), 0.0);
        assertEquals(fetchedOriginal.getCalories(), fetchedDuplicate.getCalories());
        assertEquals(fetchedOriginal.getImagePath(), fetchedDuplicate.getImagePath());

        assertEquals(1, fetchedDuplicate.getIngredients().size());
        assertEquals("Pasta", fetchedDuplicate.getIngredients().get(0).getName());

        assertEquals(2, fetchedDuplicate.getSteps().size());
        assertTrue(fetchedDuplicate.getSteps().get(1) instanceof TimedInstructionStep);

        assertTrue(fetchedDuplicate.getTagNames().contains("Vegetarian"));
    }

    @Test
    public void testGetRecipesSupportsTagFilterAndSorting_WhenRecipesExist_ThenResultsMatchQuery() {
        User user = userService.register(new RegisterRequest("sortuser", "sortuser@test.com", "password123"));

        Recipe highCal = recipeManager.createRecipe(
                new RecipeRequest(user.getId(), "Burger", "High calories", 1.0, 900)
        );
        Recipe lowCal = recipeManager.createRecipe(
                new RecipeRequest(user.getId(), "Salad", "Low calories", 1.0, 200)
        );
        Recipe midCal = recipeManager.createRecipe(
                new RecipeRequest(user.getId(), "Pasta", "Medium calories", 1.0, 500)
        );

        recipeManager.addTag(user.getId(), highCal.getId(), "High-Calorie");
        recipeManager.addTag(user.getId(), lowCal.getId(), "Vegetarian");
        recipeManager.addTag(user.getId(), midCal.getId(), "Vegetarian");

        RecipeFilter vegetarianFilter = new RecipeFilter();
        vegetarianFilter.addTag("Vegetarian");

        List<Recipe> vegetarianRecipes =
                recipeManager.getRecipes(user.getId(), vegetarianFilter, RecipeSortOption.CREATED_DESC);

        assertEquals(2, vegetarianRecipes.size());
        for (Recipe recipe : vegetarianRecipes) {
            assertTrue(recipe.getTagNames().contains("Vegetarian"));
        }

        RecipeFilter noFilter = new RecipeFilter();

        List<Recipe> caloriesAsc =
                recipeManager.getRecipes(user.getId(), noFilter, RecipeSortOption.CALORIES_ASC);

        assertEquals(3, caloriesAsc.size());
        assertEquals("Salad", caloriesAsc.get(0).getName());
        assertEquals("Pasta", caloriesAsc.get(1).getName());
        assertEquals("Burger", caloriesAsc.get(2).getName());

        List<Recipe> caloriesDesc =
                recipeManager.getRecipes(user.getId(), noFilter, RecipeSortOption.CALORIES_DESC);

        assertEquals(3, caloriesDesc.size());
        assertEquals("Burger", caloriesDesc.get(0).getName());
        assertEquals("Pasta", caloriesDesc.get(1).getName());
        assertEquals("Salad", caloriesDesc.get(2).getName());
    }
}