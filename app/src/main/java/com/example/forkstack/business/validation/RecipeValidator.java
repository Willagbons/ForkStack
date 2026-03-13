package com.example.forkstack.business.validation;

import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.business.constants.ValidationRules;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.TimedInstructionStep;

import java.util.List;

public class RecipeValidator {

    public void validateRecipeId(String id) {
        if (id == null || id.isBlank()) {
            throw new ValidationException(ValidationMessages.INVALID_RECIPE_ID);
        }
    }

    public void validate(String userId, String name, String description, double servings, int calories, List<Ingredient> ingredients, List<InstructionStep> steps){
        validateUserId(userId);
        validateRecipeName(name);
        validateRecipeDescription(description);
        validateServings(servings);
        validateCalories(calories);
        validateIngredients(ingredients);
        validateSteps(steps);
    }

    public void validateIngredient(Ingredient ingredient) {
        if (ingredient == null) {
            throw new ValidationException(ValidationMessages.INGREDIENT_INVALID);
        }
        if (ingredient.getId() == null || ingredient.getId().isBlank()) {
            throw new ValidationException(ValidationMessages.INGREDIENT_ID_REQUIRED);
        }
        if (ingredient.getName() == null || ingredient.getName().isBlank()) {
            throw new ValidationException(ValidationMessages.INGREDIENT_NAME_REQUIRED);
        }
        if (ingredient.getQuantity() <= 0) {
            throw new ValidationException(ValidationMessages.INGREDIENT_QUANTITY_INVALID);
        }
        if (String.valueOf((long) ingredient.getQuantity()).length() > ValidationRules.MAX_NUMERIC_INPUT_LENGTH) {
            throw new ValidationException(ValidationMessages.INGREDIENT_QUANTITY_TOO_LARGE);
        }
        if (ingredient.getUnit() == null) {
            throw new ValidationException(ValidationMessages.INGREDIENT_UNIT_REQUIRED);
        }
    }

    public void validateStep(InstructionStep step) {
        if (step == null) {
            throw new ValidationException(ValidationMessages.STEP_INVALID);
        }
        if (step.getId() == null || step.getId().isBlank()) {
            throw new ValidationException(ValidationMessages.STEP_ID_REQUIRED);
        }
        if (step.getDescription() == null || step.getDescription().isBlank()) {
            throw new ValidationException(ValidationMessages.STEP_DESCRIPTION_REQUIRED);
        }
        if (step instanceof TimedInstructionStep && ((TimedInstructionStep)step).getSeconds() < 0) {
            throw new ValidationException(ValidationMessages.STEP_TIME_INVALID);
        }
    }

   private void validateUserId(String userId) {
        if (userId == null || userId.trim().isBlank()) {
            throw new ValidationException(ValidationMessages.USER_ID_REQUIRED);
        }
    }

    private void validateRecipeName(String name) {
        if (name == null || name.trim().isBlank()) {
            throw new ValidationException(ValidationMessages.RECIPE_NAME_REQUIRED);
        }
    }

    private void validateRecipeDescription(String description) {
        if (description == null || description.trim().isBlank()) {
            throw new ValidationException(ValidationMessages.RECIPE_DESCRIPTION_REQUIRED);
        }
    }

    private void validateServings(double servings) {
        if (servings <= 0) {
            throw new ValidationException(ValidationMessages.SERVINGS_INVALID);
        }
        if (String.valueOf((long) servings).length() > ValidationRules.MAX_NUMERIC_INPUT_LENGTH) {
            throw new ValidationException(ValidationMessages.SERVINGS_TOO_LARGE);
        }

    }

    private void validateCalories(int calories) {
        if (calories < 0) {
            throw new ValidationException(ValidationMessages.CALORIES_INVALID);
        }
        if (String.valueOf(calories).length() > ValidationRules.MAX_NUMERIC_INPUT_LENGTH) {
            throw new ValidationException(ValidationMessages.CALORIES_TOO_LARGE);
        }
    }

    private void validateIngredients(List<Ingredient> ingredients) {
        if (ingredients == null) return;

        for (Ingredient ing : ingredients) {
            validateIngredient(ing);
        }
    }

    private void validateSteps(List<InstructionStep> steps) {
        if (steps == null) return;

        for (InstructionStep step : steps) {
            validateStep(step);
        }
    }
}
