package com.example.forkstack.business.services;

import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;

public class CookTimeEstimator {

    public int estimateMinutes(Recipe recipe) {
        if (recipe.getSteps() == null) {
            throw new IllegalArgumentException(ValidationMessages.RECIPE_NO_STEPS);
        }

        int totalSeconds = 0;
        for (InstructionStep step : recipe.getSteps()) {
            if (step instanceof TimedInstructionStep) {
                totalSeconds += ((TimedInstructionStep) step).getSeconds();
            }
        }

        return (int) Math.ceil((double) totalSeconds / 60);

    }
}