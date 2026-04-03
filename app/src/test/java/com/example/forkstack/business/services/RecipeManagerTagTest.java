package com.example.forkstack.business.services;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.forkstack.business.validation.ValidationException;
import com.example.forkstack.models.Recipe;

import org.junit.jupiter.api.Test;

import java.util.Set;

public class RecipeManagerTagTest extends RecipeManagerStubTestSupport {

    @Test
    void addTagAddsValidPrebuiltTag() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Pasta", "Yummy Recipe", 2, 400));
        Recipe updated = manager.addTag("u1", created.getId(), "Vegetarian");

        assertTrue(updated.getTagNames().contains("Vegetarian"));
    }

    @Test
    void addTagTrimsWhitespace() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Yummy Recipe", 2, 300));
        Recipe updated = manager.addTag("u1", created.getId(), "  Vegan  ");

        assertTrue(updated.getTagNames().contains("Vegan"));
    }

    @Test
    void addTagRejectsNonPrebuiltTag() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Yummy Recipe", 2, 300));

        assertThrows(ValidationException.class,
                () -> manager.addTag("u1", created.getId(), "My Custom Tag"));
    }

    @Test
    void addTagRejectsDuplicateTag() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Yummy Recipe", 2, 300));
        manager.addTag("u1", created.getId(), "Vegetarian");

        assertThrows(ValidationException.class,
                () -> manager.addTag("u1", created.getId(), "Vegetarian"));
    }

    @Test
    void removeTagRemovesExistingTag() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Yummy Recipe", 2, 300));
        manager.addTag("u1", created.getId(), "Vegetarian");

        Recipe updated = manager.removeTag("u1", created.getId(), "Vegetarian");

        assertTrue(updated.getTagNames().isEmpty());
    }

    @Test
    void removeTagThrowsIfTagNotOnRecipe() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Yummy Recipe", 2, 300));

        assertThrows(ValidationException.class,
                () -> manager.removeTag("u1", created.getId(), "Vegetarian"));
    }

    @Test
    void replaceTagReplacesOldTagWithNewTag() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Yummy Recipe", 2, 300));
        manager.addTag("u1", created.getId(), "Vegetarian");

        Recipe updated = manager.replaceTag("u1", created.getId(), "Vegetarian", "Vegan");

        assertTrue(updated.getTagNames().contains("Vegan"));
        assertFalse(updated.getTagNames().contains("Vegetarian"));
    }

    @Test
    void replaceTagThrowsIfOldTagNotOnRecipe() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Yummy Recipe", 2, 300));

        assertThrows(ValidationException.class,
                () -> manager.replaceTag("u1", created.getId(), "Vegetarian", "Vegan"));
    }

    @Test
    void replaceTagThrowsIfNewTagInvalid() {
        RecipeManagerImpl manager = makeManager();

        Recipe created = manager.createRecipe(req("u1", "Soup", "Yummy Recipe", 2, 300));
        manager.addTag("u1", created.getId(), "Vegetarian");

        assertThrows(ValidationException.class,
                () -> manager.replaceTag("u1", created.getId(), "Vegetarian", "Custom"));
    }

    @Test
    void syncTagsAddsTagsNotCurrentlyOnRecipe() {
        RecipeManagerImpl manager = makeManager();
        Recipe recipe = manager.createRecipe(req("u1", "Soup", "Yummy Recipe", 2, 300));

        Recipe synced = manager.syncTags("u1", recipe.getId(), Set.of("Vegetarian"));

        assertTrue(synced.getTagNames().contains("Vegetarian"));
    }

    @Test
    void syncTagsRemovesTagsNotInDesiredSet() {
        RecipeManagerImpl manager = makeManager();
        Recipe recipe = manager.createRecipe(req("u1", "Soup", "Yummy Recipe", 2, 300));
        manager.addTag("u1", recipe.getId(), "Vegetarian");

        Recipe synced = manager.syncTags("u1", recipe.getId(), Set.of());

        assertTrue(synced.getTagNames().isEmpty());
    }

    @Test
    void syncTagsKeepsTagsThatAreInBothSets() {
        RecipeManagerImpl manager = makeManager();
        Recipe recipe = manager.createRecipe(req("u1", "Soup", "Yummy Recipe", 2, 300));
        manager.addTag("u1", recipe.getId(), "Vegetarian");
        manager.addTag("u1", recipe.getId(), "Vegan");

        Recipe synced = manager.syncTags("u1", recipe.getId(), Set.of("Vegetarian"));

        assertTrue(synced.getTagNames().contains("Vegetarian"));
        assertFalse(synced.getTagNames().contains("Vegan"));
    }

    @Test
    void syncTagsAddsAndRemovesSimultaneously() {
        RecipeManagerImpl manager = makeManager();
        Recipe recipe = manager.createRecipe(req("u1", "Soup", "Yummy Recipe", 2, 300));
        manager.addTag("u1", recipe.getId(), "Vegetarian");

        Recipe synced = manager.syncTags("u1", recipe.getId(), Set.of("Vegan"));

        assertTrue(synced.getTagNames().contains("Vegan"));
        assertFalse(synced.getTagNames().contains("Vegetarian"));
    }

    @Test
    void syncTagsEmptyToEmptyChangesNothing() {
        RecipeManagerImpl manager = makeManager();
        Recipe recipe = manager.createRecipe(req("u1", "Soup", "Yummy Recipe", 2, 300));

        Recipe synced = manager.syncTags("u1", recipe.getId(), Set.of());

        assertTrue(synced.getTagNames().isEmpty());
    }

    @Test
    void syncTagsDesiredSetMatchesExistingDoesNothing() {
        RecipeManagerImpl manager = makeManager();
        Recipe recipe = manager.createRecipe(req("u1", "Soup", "Yummy Recipe", 2, 300));
        manager.addTag("u1", recipe.getId(), "Vegetarian");

        Recipe synced = manager.syncTags("u1", recipe.getId(), Set.of("Vegetarian"));

        assertTrue(synced.getTagNames().contains("Vegetarian"));
        assertFalse(synced.getTagNames().contains("Vegan"));
    }
}