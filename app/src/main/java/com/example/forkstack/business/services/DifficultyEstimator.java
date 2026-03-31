package com.example.forkstack.business.services;

import com.example.forkstack.business.constants.DifficultyThresholds;
import com.example.forkstack.models.Difficulty;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;

import java.util.List;

public class DifficultyEstimator {
    public Difficulty getRecipeDifficulty(Recipe recipe) {
        List<Ingredient> ingredients = recipe.getIngredients();
        List<InstructionStep> steps = recipe.getSteps();

        int score = 0;

        int ingredientsScore = getIngredientsScore(ingredients);
        int stepsScore = getStepsScore(steps);

        score += ingredientsScore + stepsScore;

        return getDifficulty(score);
    }

    private int getIngredientsScore(List<Ingredient> ingredients) {
        return ingredients.size();
    }

    private int getStepsScore(List<InstructionStep> steps) {
        int seconds = 0;

        for (InstructionStep step : steps) {
            if (step instanceof TimedInstructionStep) {
                TimedInstructionStep timedStep = (TimedInstructionStep) step;
                seconds += timedStep.getSeconds();
            }
        }

        int minutes = seconds / 60;
        int timeScore = minutes / 15;

        return steps.size() + timeScore;
    }

    private Difficulty getDifficulty(int score) {
        if (score <= DifficultyThresholds.BEGINNER_THRESHOLD) return Difficulty.BEGINNER;
        if (score <= DifficultyThresholds.EASY_THRESHOLD) return Difficulty.EASY;
        if (score <= DifficultyThresholds.MEDIUM_THRESHOLD) return Difficulty.MEDIUM;
        if (score <= DifficultyThresholds.HARD_THRESHOLD) return Difficulty.HARD;
        return Difficulty.EXPERT;
    }
}
