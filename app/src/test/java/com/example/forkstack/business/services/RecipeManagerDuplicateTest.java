package com.example.forkstack.business.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.business.validation.RecipeNotFoundException;
import com.example.forkstack.models.Difficulty;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.Unit;

import org.junit.jupiter.api.Test;

import java.util.Set;

public class RecipeManagerDuplicateTest extends RecipeManagerMockitoTestSupport {

    private Recipe makeOriginalRecipe() {
        Recipe original = new Recipe(req(
                "u1",
                "Pasta Carbonara",
                "Classic pasta dish",
                2,
                650
        ));

        original.setImagePath("android.resource://com.example.forkstack/123");
        original.setTagNames(Set.of("Vegetarian"));

        original.addIngredient(new Ingredient("Pasta", 200, Unit.GRAMS));
        original.addIngredient(new Ingredient("Cheese", 100, Unit.GRAMS));

        original.addStep(new InstructionStep("Boil pasta"));
        original.addStep(new TimedInstructionStep("Cook sauce", 900));

        return original;
    }


    @Test
    void duplicateRecipe_createsDeepCopyOfIngredientsAndSteps() {
        RecipeManagerImpl manager = makeManager();
        Recipe original = makeOriginalRecipe();

        when(recipePersistence.getRecipeById("u1", original.getId())).thenReturn(original);
        when(recipePersistence.insertRecipe(any(Recipe.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Recipe duplicate = manager.duplicateRecipe("u1", original.getId());

        assertNotSame(original, duplicate);
        assertNotSame(original.getIngredients().get(0), duplicate.getIngredients().get(0));
        assertNotSame(original.getSteps().get(0), duplicate.getSteps().get(0));
        assertNotSame(original.getSteps().get(1), duplicate.getSteps().get(1));
    }

    @Test
    void duplicateRecipe_recalculatesDifficulty() {
        RecipeManagerImpl manager = makeManager();
        Recipe original = makeOriginalRecipe();

        when(recipePersistence.getRecipeById("u1", original.getId())).thenReturn(original);
        when(recipePersistence.insertRecipe(any(Recipe.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Recipe duplicate = manager.duplicateRecipe("u1", original.getId());

        assertNotNull(duplicate.getDifficulty());
        assertEquals(Difficulty.BEGINNER, duplicate.getDifficulty());
    }

    @Test
    void duplicateRecipe_throwsWhenRecipeNotFound() {
        RecipeManagerImpl manager = makeManager();

        when(recipePersistence.getRecipeById("u1", "missing-id")).thenReturn(null);

        RecipeNotFoundException ex = assertThrows(
                RecipeNotFoundException.class,
                () -> manager.duplicateRecipe("u1", "missing-id")
        );

        assertEquals(ValidationMessages.RECIPE_NOT_FOUND, ex.getMessage());
        verify(recipePersistence).getRecipeById("u1", "missing-id");
    }

}