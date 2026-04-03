package com.example.forkstack.business.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.example.forkstack.business.utils.CookTimeEstimator;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.dtos.RecipeRequest;

import org.junit.jupiter.api.Test;

public class CookTimeEstimatorTest {

    private static Recipe recipe(String name) {
        return new Recipe(new RecipeRequest("u1", name, "Description", 2, 0));
    }

    @Test
    void estimateMinutes_returnsZeroWhenNoTimedSteps() {
        CookTimeEstimator estimator = new CookTimeEstimator();
        Recipe recipe = recipe("Rice cakes");

        recipe.addStep(new InstructionStep("Chop onions"));
        recipe.addStep(new InstructionStep("Serve"));

        assertEquals(0, estimator.estimateMinutes(recipe));
    }

    @Test
    void estimateMinutes_roundsUpToNextMinute() {
        CookTimeEstimator estimator = new CookTimeEstimator();
        Recipe recipe = recipe("Rice cakes");

        recipe.addStep(new TimedInstructionStep("Simmer", 61));

        assertEquals(2, estimator.estimateMinutes(recipe));
    }

    @Test
    void estimateMinutes_sumsMultipleTimedSteps() {
        CookTimeEstimator estimator = new CookTimeEstimator();
        Recipe recipe = recipe("Rice cakes");

        recipe.addStep(new TimedInstructionStep("Step 1", 60));
        recipe.addStep(new TimedInstructionStep("Step 2", 60));
        recipe.addStep(new TimedInstructionStep("Step 3", 1));

        assertEquals(3, estimator.estimateMinutes(recipe));
    }

    @Test
    void estimateMinutes_ignoresNonTimedStepsButCountsTimed() {
        CookTimeEstimator estimator = new CookTimeEstimator();
        Recipe recipe = recipe("Rice cake");

        recipe.addStep(new InstructionStep("Prep"));
        recipe.addStep(new TimedInstructionStep("Cook", 60));
        recipe.addStep(new InstructionStep("Serve"));

        assertEquals(1, estimator.estimateMinutes(recipe));
    }

    @Test
    void cookTimeEstimator_throwsWhenRecipeStepsIsNull() {
        CookTimeEstimator estimator = new CookTimeEstimator();
        Recipe mockRecipe = mock(Recipe.class);
        when(mockRecipe.getSteps()).thenReturn(null);

        assertThrows(IllegalArgumentException.class, () -> estimator.estimateMinutes(mockRecipe));
    }
}