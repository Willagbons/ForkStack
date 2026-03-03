package com.example.forkstack.business.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;

public class CookTimeEstimatorTest {

    @Test
    void estimateMinutes_returnsZeroWhenNoTimedSteps() {
        CookTimeEstimator estimator = new CookTimeEstimator();
        Recipe recipe = new Recipe("u1", "Rice cakes", "Good Rice", 2);

        recipe.setSteps(List.of(
                new InstructionStep("Chop onions"),
                new InstructionStep("Serve")
        ));

        assertEquals(0, estimator.estimateMinutes(recipe));
    }

    @Test
    void estimateMinutes_roundsUpToNextMinute() {
        CookTimeEstimator estimator = new CookTimeEstimator();
        Recipe recipe = new Recipe("u1", "Rice cakes", "Good Rice", 2);

        recipe.setSteps(List.of(
                new TimedInstructionStep("Simmer", 61)
        ));

        assertEquals(2, estimator.estimateMinutes(recipe));
    }

    @Test
    void estimateMinutes_sumsMultipleTimedSteps() {
        CookTimeEstimator estimator = new CookTimeEstimator();
        Recipe recipe = new Recipe("u1", "Rice cakes", "GoodRice", 2);

        recipe.setSteps(List.of(
                new TimedInstructionStep("Step 1", 60),
                new TimedInstructionStep("Step 2", 60),
                new TimedInstructionStep("Step 3", 1)   // total 121 => ceil(121/60)=3
        ));

        assertEquals(3, estimator.estimateMinutes(recipe));
    }

    @Test
    void estimateMinutes_ignoresNonTimedStepsButCountsTimed() {
        CookTimeEstimator estimator = new CookTimeEstimator();
        Recipe recipe = new Recipe("u1", "Rice cake", "Description", 2);

        recipe.setSteps(List.of(
                new InstructionStep("Prep"),
                new TimedInstructionStep("Cook", 60),
                new InstructionStep("Serve")
        ));

        assertEquals(1, estimator.estimateMinutes(recipe));
    }
}