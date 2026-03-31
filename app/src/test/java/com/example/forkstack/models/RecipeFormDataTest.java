package com.example.forkstack.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.forkstack.models.dtos.RecipeFormData;

import org.junit.jupiter.api.Test;

import java.util.List;

public class RecipeFormDataTest {
    @Test
    void recipeFormData_isImageRemoved_trueWhenEmptyString() {
        RecipeFormData data = new RecipeFormData("Name", "Desc", "2", "100", "", List.of(), List.of(), null);
        assertTrue(data.isImageRemoved());
    }

    @Test
    void recipeFormData_isImageRemoved_falseWhenNull() {
        RecipeFormData data = new RecipeFormData("Name", "Desc", "2", "100", null, List.of(), List.of(), null);
        assertFalse(data.isImageRemoved());
    }

    @Test
    void recipeFormData_isImageRemoved_falseWhenUriPresent() {
        RecipeFormData data = new RecipeFormData("Name", "Desc", "2", "100", "android.resource://com.example.forkstack/123", List.of(), List.of(), null);
        assertFalse(data.isImageRemoved());
    }

    @Test
    void recipeFormData_getImageUri_returnsNullWhenRemoved() {
        RecipeFormData data = new RecipeFormData("Name", "Desc", "2", "100", "", List.of(), List.of(), null);
        assertNull(data.getImageUri());
    }

    @Test
    void recipeFormData_getImageUri_returnsUriWhenSet() {
        RecipeFormData data = new RecipeFormData("Name", "Desc", "2", "100", "android.resource://com.example.forkstack/123", List.of(), List.of(), null);
        assertEquals("android.resource://com.example.forkstack/123", data.getImageUri());
    }
}
