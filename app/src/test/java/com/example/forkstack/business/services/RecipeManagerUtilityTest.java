package com.example.forkstack.business.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.forkstack.business.constants.RecipeSortOption;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.dtos.RecipeRequest;
import com.example.forkstack.persistence.sqlite.RecipeSortType;

import org.junit.jupiter.api.Test;

import java.util.List;

public class RecipeManagerUtilityTest extends RecipeManagerMockitoTestSupport {

    private Recipe makeRecipe(String name) {
        return new Recipe(new RecipeRequest("u1", name, "Desc", 2, 100));
    }

    @Test
    void getRecipes_whenTagFilterIsNull_passesNullToPersistence() {
        RecipeManagerImpl manager = makeManager();
        List<Recipe> recipes = List.of(makeRecipe("Pasta"));

        when(recipePersistence.getRecipes("u1", null, RecipeSortType.CREATED_DESC))
                .thenReturn(recipes);

        List<Recipe> result = manager.getRecipes("u1", null, RecipeSortOption.CREATED_DESC);

        assertEquals(1, result.size());
        assertEquals("Pasta", result.get(0).getName());

        verify(userValidator).validateUserId("u1");
        verify(recipePersistence).getRecipes("u1", null, RecipeSortType.CREATED_DESC);
    }

    @Test
    void getRecipes_whenTagFilterIsPresent_normalizesAndPassesTagToPersistence() {
        RecipeManagerImpl manager = makeManager();
        List<Recipe> recipes = List.of(makeRecipe("Soup"));

        when(tagManager.normalize("  Vegetarian  ")).thenReturn("Vegetarian");
        when(recipePersistence.getRecipes("u1", "Vegetarian", RecipeSortType.CREATED_ASC))
                .thenReturn(recipes);

        List<Recipe> result = manager.getRecipes("u1", "  Vegetarian  ", RecipeSortOption.CREATED_ASC);

        assertEquals(1, result.size());
        assertEquals("Soup", result.get(0).getName());

        verify(userValidator).validateUserId("u1");
        verify(tagManager).normalize("  Vegetarian  ");
        verify(recipePersistence).getRecipes("u1", "Vegetarian", RecipeSortType.CREATED_ASC);
    }

    @Test
    void getRecipes_mapsCreatedAscCorrectly() {
        RecipeManagerImpl manager = makeManager();

        when(recipePersistence.getRecipes("u1", null, RecipeSortType.CREATED_ASC))
                .thenReturn(List.of());

        manager.getRecipes("u1", null, RecipeSortOption.CREATED_ASC);

        verify(recipePersistence).getRecipes("u1", null, RecipeSortType.CREATED_ASC);
    }

    @Test
    void getRecipes_mapsCreatedDescCorrectly() {
        RecipeManagerImpl manager = makeManager();

        when(recipePersistence.getRecipes("u1", null, RecipeSortType.CREATED_DESC))
                .thenReturn(List.of());

        manager.getRecipes("u1", null, RecipeSortOption.CREATED_DESC);

        verify(recipePersistence).getRecipes("u1", null, RecipeSortType.CREATED_DESC);
    }

    @Test
    void getRecipes_mapsViewedAscCorrectly() {
        RecipeManagerImpl manager = makeManager();

        when(recipePersistence.getRecipes("u1", null, RecipeSortType.VIEWED_ASC))
                .thenReturn(List.of());

        manager.getRecipes("u1", null, RecipeSortOption.VIEWED_ASC);

        verify(recipePersistence).getRecipes("u1", null, RecipeSortType.VIEWED_ASC);
    }

    @Test
    void getRecipes_mapsViewedDescCorrectly() {
        RecipeManagerImpl manager = makeManager();

        when(recipePersistence.getRecipes("u1", null, RecipeSortType.VIEWED_DESC))
                .thenReturn(List.of());

        manager.getRecipes("u1", null, RecipeSortOption.VIEWED_DESC);

        verify(recipePersistence).getRecipes("u1", null, RecipeSortType.VIEWED_DESC);
    }

    @Test
    void getRecipes_mapsCaloriesAscCorrectly() {
        RecipeManagerImpl manager = makeManager();

        when(recipePersistence.getRecipes("u1", null, RecipeSortType.CALORIES_ASC))
                .thenReturn(List.of());

        manager.getRecipes("u1", null, RecipeSortOption.CALORIES_ASC);

        verify(recipePersistence).getRecipes("u1", null, RecipeSortType.CALORIES_ASC);
    }

    @Test
    void getRecipes_mapsCaloriesDescCorrectly() {
        RecipeManagerImpl manager = makeManager();

        when(recipePersistence.getRecipes("u1", null, RecipeSortType.CALORIES_DESC))
                .thenReturn(List.of());

        manager.getRecipes("u1", null, RecipeSortOption.CALORIES_DESC);

        verify(recipePersistence).getRecipes("u1", null, RecipeSortType.CALORIES_DESC);
    }
}