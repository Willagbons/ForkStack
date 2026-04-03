package com.example.forkstack.business.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.example.forkstack.models.Recipe;

import org.junit.jupiter.api.Test;

import java.util.List;

public class RecipeManagerImageTest extends RecipeManagerStubTestSupport {

    @Test
    void createRecipeWithImageUriStoresImagePath() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(
                req("u1", "Pasta", "Yummy Recipe", 2, 400),
                List.of(),
                List.of(),
                "android.resource://com.example.forkstack/123456"
        );

        assertEquals("android.resource://com.example.forkstack/123456", created.getImagePath());
    }

    @Test
    void createRecipeWithNullImageUriImagePathIsNull() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(
                req("u1", "Pasta", "Yummy Recipe", 2, 400),
                List.of(),
                List.of(),
                null
        );

        assertNull(created.getImagePath());
    }

    @Test
    void updateRecipeWithNewImageUriUpdatesImagePath() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(
                req("u1", "Pasta", "Yummy Recipe", 2, 400),
                List.of(),
                List.of(),
                "android.resource://com.example.forkstack/111"
        );

        Recipe updated = manager.updateRecipe(
                created.getId(),
                req("u1", "Pasta", "Yummy Recipe", 2, 400),
                List.of(),
                List.of(),
                "android.resource://com.example.forkstack/222"
        );

        assertEquals("android.resource://com.example.forkstack/222", updated.getImagePath());
    }

    @Test
    void updateRecipeWithNullImageUriClearsImagePath() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(
                req("u1", "Pasta", "Yummy Recipe", 2, 400),
                List.of(),
                List.of(),
                "android.resource://com.example.forkstack/111"
        );

        Recipe updated = manager.updateRecipe(
                created.getId(),
                req("u1", "Pasta", "Yummy Recipe", 2, 400),
                List.of(),
                List.of(),
                null
        );

        assertNull(updated.getImagePath());
    }
}