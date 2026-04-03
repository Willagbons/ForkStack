package com.example.forkstack.business.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.forkstack.business.constants.RecipeSortOption;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.dtos.RecipeRequest;
import com.example.forkstack.persistence.sqlite.RecipeSortType;
import com.example.forkstack.presentation.helpers.RecipeFilter;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

public class RecipeManagerUtilityTest extends RecipeManagerMockitoTestSupport {

    private Recipe makeRecipe(String name) {
        return new Recipe(new RecipeRequest("u1", name, "Desc", 2, 100));
    }

    @Test
    void getRecipes_whenFilterIsEmpty_passesNullsToPersistence() {
        RecipeManagerImpl manager = makeManager();
        List<Recipe> recipes = List.of(makeRecipe("Pasta"));
        RecipeFilter filter = new RecipeFilter();

        when(recipePersistence.getRecipes("u1", null, null, RecipeSortType.CREATED_DESC))
                .thenReturn(recipes);

        List<Recipe> result = manager.getRecipes("u1", filter, RecipeSortOption.CREATED_DESC);

        assertEquals(1, result.size());
        assertEquals("Pasta", result.get(0).getName());

        verify(userValidator).validateUserId("u1");
        verify(recipePersistence).getRecipes("u1", null, null, RecipeSortType.CREATED_DESC);
    }

    @Test
    void getRecipes_whenTagsArePresent_passesTagsToPersistence() {
        RecipeManagerImpl manager = makeManager();
        List<Recipe> recipes = List.of(makeRecipe("Soup"));
        RecipeFilter filter = new RecipeFilter();
        filter.addTag("Vegetarian");

        when(recipePersistence.getRecipes("u1", Set.of("Vegetarian"), null, RecipeSortType.CREATED_ASC))
                .thenReturn(recipes);

        List<Recipe> result = manager.getRecipes("u1", filter, RecipeSortOption.CREATED_ASC);

        assertEquals(1, result.size());
        verify(recipePersistence).getRecipes("u1", Set.of("Vegetarian"), null, RecipeSortType.CREATED_ASC);
    }

    @Test
    void getRecipes_mapsCreatedAscCorrectly() {
        RecipeManagerImpl manager = makeManager();
        RecipeFilter filter = new RecipeFilter();

        when(recipePersistence.getRecipes("u1", null, null, RecipeSortType.CREATED_ASC))
                .thenReturn(List.of());

        manager.getRecipes("u1", filter, RecipeSortOption.CREATED_ASC);

        verify(recipePersistence).getRecipes("u1", null, null, RecipeSortType.CREATED_ASC);
    }

    @Test
    void getRecipes_mapsCreatedDescCorrectly() {
        RecipeManagerImpl manager = makeManager();
        RecipeFilter filter = new RecipeFilter();

        when(recipePersistence.getRecipes("u1", null, null, RecipeSortType.CREATED_DESC))
                .thenReturn(List.of());

        manager.getRecipes("u1", filter, RecipeSortOption.CREATED_DESC);

        verify(recipePersistence).getRecipes("u1", null, null, RecipeSortType.CREATED_DESC);
    }

    @Test
    void getRecipes_mapsViewedAscCorrectly() {
        RecipeManagerImpl manager = makeManager();
        RecipeFilter filter = new RecipeFilter();

        when(recipePersistence.getRecipes("u1", null, null, RecipeSortType.VIEWED_ASC))
                .thenReturn(List.of());

        manager.getRecipes("u1", filter, RecipeSortOption.VIEWED_ASC);

        verify(recipePersistence).getRecipes("u1", null, null, RecipeSortType.VIEWED_ASC);
    }

    @Test
    void getRecipes_mapsViewedDescCorrectly() {
        RecipeManagerImpl manager = makeManager();
        RecipeFilter filter = new RecipeFilter();

        when(recipePersistence.getRecipes("u1", null, null, RecipeSortType.VIEWED_DESC))
                .thenReturn(List.of());

        manager.getRecipes("u1", filter, RecipeSortOption.VIEWED_DESC);

        verify(recipePersistence).getRecipes("u1", null, null, RecipeSortType.VIEWED_DESC);
    }

    @Test
    void getRecipes_mapsCaloriesAscCorrectly() {
        RecipeManagerImpl manager = makeManager();
        RecipeFilter filter = new RecipeFilter();

        when(recipePersistence.getRecipes("u1", null, null, RecipeSortType.CALORIES_ASC))
                .thenReturn(List.of());

        manager.getRecipes("u1", filter, RecipeSortOption.CALORIES_ASC);

        verify(recipePersistence).getRecipes("u1", null, null, RecipeSortType.CALORIES_ASC);
    }

    @Test
    void getRecipes_mapsCaloriesDescCorrectly() {
        RecipeManagerImpl manager = makeManager();
        RecipeFilter filter = new RecipeFilter();

        when(recipePersistence.getRecipes("u1", null, null, RecipeSortType.CALORIES_DESC))
                .thenReturn(List.of());

        manager.getRecipes("u1", filter, RecipeSortOption.CALORIES_DESC);

        verify(recipePersistence).getRecipes("u1", null, null, RecipeSortType.CALORIES_DESC);
    }
}