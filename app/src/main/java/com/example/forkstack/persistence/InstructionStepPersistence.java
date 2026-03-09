package com.example.forkstack.persistence;

import com.example.forkstack.models.InstructionStep;

import java.util.List;

public interface InstructionStepPersistence {

    List<InstructionStep> getStepsForRecipe(String recipeId);

    void insertStep(String recipeId, int stepNumber, InstructionStep step);

    void deleteStepsForRecipe(String recipeId);
}