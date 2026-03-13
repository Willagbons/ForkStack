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

    public void validate(String userId, String name, String description, double servings, List<Ingredient> ingredients, List<InstructionStep> steps){
        validateUserId(userId);
        validateRecipeName(name);
        validateRecipeDescription(description);
        validateServings(servings);
        validateIngredients(ingredients);
        validateSteps(steps);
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

    /**
     * Validates that the number of servings is greater than zero.
     * 
     * @param servings the servings value to validate
     * @throws ValidationException if servings is less than or equal to zero
     */
    private void validateServings(double servings) {
        if (servings <= 0) {
            throw new ValidationException(ValidationMessages.SERVINGS_INVALID);
        }
        if (String.valueOf((long) servings).length() > ValidationRules.MAX_NUMERIC_INPUT_LENGTH) {
            throw new ValidationException(ValidationMessages.SERVINGS_TOO_LARGE);
        }
    }

     /**
     * Validates ingredient entries. 
     * Allows null/empty lists.
      * @param ingredients list item for ingredients in a recipe.
     */
     private void validateIngredients(List<Ingredient> ingredients) {
         if (ingredients == null) return;

         for (Ingredient ing : ingredients) {
             if (ing == null) {
                 throw new ValidationException(ValidationMessages.INGREDIENT_INVALID);
             }
             if (ing.getName() == null || ing.getName().isBlank()) {
                 throw new ValidationException(ValidationMessages.INGREDIENT_NAME_REQUIRED);
             }
             if (ing.getQuantity() <= 0) {
                 throw new ValidationException(ValidationMessages.INGREDIENT_QUANTITY_INVALID);
             }
             if (String.valueOf((long) ing.getQuantity()).length() > ValidationRules.MAX_NUMERIC_INPUT_LENGTH) {
                 throw new ValidationException(ValidationMessages.INGREDIENT_QUANTITY_TOO_LARGE);
             }
             if (ing.getUnit() == null) {
                 throw new ValidationException(ValidationMessages.INGREDIENT_UNIT_REQUIRED);
             }
         }
     }


    private void validateSteps(List<InstructionStep> steps) {
        if (steps == null) return;

        for (InstructionStep step : steps) {
            if (step == null) {
                throw new ValidationException(ValidationMessages.STEP_INVALID);
            }
            if (step.getDescription() == null || step.getDescription().isBlank()) {
                throw new ValidationException(ValidationMessages.STEP_DESCRIPTION_REQUIRED);
            }
            if (step instanceof TimedInstructionStep && ((TimedInstructionStep)step).getSeconds() < 0) {
                throw new ValidationException(ValidationMessages.STEP_TIME_INVALID);
            }
        }
    }


}
