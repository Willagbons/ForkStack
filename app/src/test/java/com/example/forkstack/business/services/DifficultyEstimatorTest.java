package com.example.forkstack.business.services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.forkstack.business.utils.DifficultyEstimator;
import com.example.forkstack.models.Difficulty;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.Unit;
import com.example.forkstack.models.dtos.RecipeRequest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DifficultyEstimatorTest {

    private DifficultyEstimator estimator;

    @BeforeEach
    void setup() {
        estimator = new DifficultyEstimator();
    }

    @Test
    void getRecipeDifficulty_noIngredientsNoSteps_returnsBeginner() {
        Recipe recipe = new Recipe(new RecipeRequest("u1", "Empty Recipe", "Desc", 2, 0));

        assertEquals(Difficulty.BEGINNER, estimator.getRecipeDifficulty(recipe));
    }

    @Test
    void getRecipeDifficulty_scoreAtBeginnerUpperBound_returnsBeginner() {
        Recipe recipe = new Recipe(new RecipeRequest("u1", "Simple Dish", "Desc", 2, 0));

        recipe.addIngredient(new Ingredient("Salt", 1, Unit.GRAMS));
        recipe.addIngredient(new Ingredient("Pepper", 1, Unit.GRAMS));

        recipe.addStep(new InstructionStep("Step 1"));
        recipe.addStep(new InstructionStep("Step 2"));
        recipe.addStep(new InstructionStep("Step 3"));

        assertEquals(Difficulty.BEGINNER, estimator.getRecipeDifficulty(recipe));
    }

    @Test
    void getRecipeDifficulty_scoreJustAboveBeginnerBound_returnsEasy() {
        Recipe recipe = new Recipe(new RecipeRequest("u1", "Light Dish", "Desc", 2, 0));

        recipe.addIngredient(new Ingredient("Salt", 1, Unit.GRAMS));
        recipe.addIngredient(new Ingredient("Pepper", 1, Unit.GRAMS));
        recipe.addIngredient(new Ingredient("Oil", 1, Unit.CUPS));

        recipe.addStep(new InstructionStep("Step 1"));
        recipe.addStep(new InstructionStep("Step 2"));
        recipe.addStep(new InstructionStep("Step 3"));

        assertEquals(Difficulty.EASY, estimator.getRecipeDifficulty(recipe));
    }

    @Test
    void getRecipeDifficulty_scoreAtEasyUpperBound_returnsEasy() {
        Recipe recipe = new Recipe(new RecipeRequest("u1", "Medium-ish Dish", "Desc", 2, 0));

        recipe.addIngredient(new Ingredient("A", 1, Unit.GRAMS));
        recipe.addIngredient(new Ingredient("B", 1, Unit.GRAMS));
        recipe.addIngredient(new Ingredient("C", 1, Unit.GRAMS));
        recipe.addIngredient(new Ingredient("D", 1, Unit.GRAMS));
        recipe.addIngredient(new Ingredient("E", 1, Unit.GRAMS));

        recipe.addStep(new InstructionStep("Step 1"));
        recipe.addStep(new InstructionStep("Step 2"));
        recipe.addStep(new InstructionStep("Step 3"));
        recipe.addStep(new InstructionStep("Step 4"));
        recipe.addStep(new InstructionStep("Step 5"));

        assertEquals(Difficulty.EASY, estimator.getRecipeDifficulty(recipe));
    }

    @Test
    void getRecipeDifficulty_scoreJustAboveEasyBound_returnsMedium() {
        Recipe recipe = new Recipe(new RecipeRequest("u1", "Medium Dish", "Desc", 2, 0));

        recipe.addIngredient(new Ingredient("A", 1, Unit.GRAMS));
        recipe.addIngredient(new Ingredient("B", 1, Unit.GRAMS));
        recipe.addIngredient(new Ingredient("C", 1, Unit.GRAMS));
        recipe.addIngredient(new Ingredient("D", 1, Unit.GRAMS));
        recipe.addIngredient(new Ingredient("E", 1, Unit.GRAMS));

        recipe.addStep(new InstructionStep("Step 1"));
        recipe.addStep(new InstructionStep("Step 2"));
        recipe.addStep(new InstructionStep("Step 3"));
        recipe.addStep(new InstructionStep("Step 4"));
        recipe.addStep(new InstructionStep("Step 5"));
        recipe.addStep(new InstructionStep("Step 6"));

        assertEquals(Difficulty.MEDIUM, estimator.getRecipeDifficulty(recipe));
    }

    @Test
    void getRecipeDifficulty_scoreAtMediumUpperBound_returnsMedium() {
        Recipe recipe = new Recipe(new RecipeRequest("u1", "Moderate Dish", "Desc", 2, 0));

        for (int i = 0; i < 7; i++)
            recipe.addIngredient(new Ingredient("Ing" + i, 1, Unit.GRAMS));

        for (int i = 0; i < 8; i++)
            recipe.addStep(new InstructionStep("Step " + i));

        assertEquals(Difficulty.MEDIUM, estimator.getRecipeDifficulty(recipe));
    }

    @Test
    void getRecipeDifficulty_scoreJustAboveMediumBound_returnsHard() {
        Recipe recipe = new Recipe(new RecipeRequest("u1", "Hard Dish", "Desc", 2, 0));

        for (int i = 0; i < 8; i++)
            recipe.addIngredient(new Ingredient("Ing" + i, 1, Unit.GRAMS));

        for (int i = 0; i < 8; i++)
            recipe.addStep(new InstructionStep("Step " + i));

        assertEquals(Difficulty.HARD, estimator.getRecipeDifficulty(recipe));
    }

    @Test
    void getRecipeDifficulty_scoreAtHardUpperBound_returnsHard() {
        Recipe recipe = new Recipe(new RecipeRequest("u1", "Very Hard Dish", "Desc", 2, 0));

        for (int i = 0; i < 10; i++)
            recipe.addIngredient(new Ingredient("Ing" + i, 1, Unit.GRAMS));

        for (int i = 0; i < 10; i++)
            recipe.addStep(new InstructionStep("Step " + i));

        assertEquals(Difficulty.HARD, estimator.getRecipeDifficulty(recipe));
    }

    @Test
    void getRecipeDifficulty_scoreJustAboveHardBound_returnsExpert() {
        Recipe recipe = new Recipe(new RecipeRequest("u1", "Expert Dish", "Desc", 2, 0));

        for (int i = 0; i < 10; i++)
            recipe.addIngredient(new Ingredient("Ing" + i, 1, Unit.GRAMS));

        for (int i = 0; i < 11; i++)
            recipe.addStep(new InstructionStep("Step " + i));

        assertEquals(Difficulty.EXPERT, estimator.getRecipeDifficulty(recipe));
    }

    @Test
    void getRecipeDifficulty_timedStepsAddToScore() {
        Recipe recipe = new Recipe(new RecipeRequest("u1", "Slow Dish", "Desc", 2, 0));

        recipe.addStep(new TimedInstructionStep("Simmer", 900));

        assertEquals(Difficulty.BEGINNER, estimator.getRecipeDifficulty(recipe));
    }

    @Test
    void getRecipeDifficulty_largeTimedStepsPushDifficultyUp() {
        Recipe recipe = new Recipe(new RecipeRequest("u1", "Braised Dish", "Desc", 2, 0));

        recipe.addStep(new TimedInstructionStep("Braise", 9000));

        assertEquals(Difficulty.MEDIUM, estimator.getRecipeDifficulty(recipe));
    }

    @Test
    void getRecipeDifficulty_multipleTimedStepsAccumulate() {
        Recipe recipe = new Recipe(new RecipeRequest("u1", "Slow Cooker", "Desc", 2, 0));

        recipe.addStep(new TimedInstructionStep("Cook Part 1", 1800));
        recipe.addStep(new TimedInstructionStep("Cook Part 2", 1800));

        assertEquals(Difficulty.EASY, estimator.getRecipeDifficulty(recipe));
    }

    @Test
    void getRecipeDifficulty_nonTimedStepDoesNotAddTimeScore() {
        Recipe recipe = new Recipe(new RecipeRequest("u1", "Quick Dish", "Desc", 2, 0));

        recipe.addStep(new InstructionStep("Chop"));

        assertEquals(Difficulty.BEGINNER, estimator.getRecipeDifficulty(recipe));
    }

    @Test
    void getRecipeDifficulty_mixedIngredientsAndTimedSteps_scoresCorrectly() {
        Recipe recipe = new Recipe(new RecipeRequest("u1", "Mixed Dish", "Desc", 2, 0));

        recipe.addIngredient(new Ingredient("A", 1, Unit.GRAMS));
        recipe.addIngredient(new Ingredient("B", 1, Unit.GRAMS));
        recipe.addIngredient(new Ingredient("C", 1, Unit.GRAMS));

        recipe.addStep(new InstructionStep("Prep"));
        recipe.addStep(new TimedInstructionStep("Cook", 1800));

        assertEquals(Difficulty.EASY, estimator.getRecipeDifficulty(recipe));
    }
}