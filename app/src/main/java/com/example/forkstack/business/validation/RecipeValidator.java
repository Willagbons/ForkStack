package com.example.forkstack.business.validation;

import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.presentation.RecipeViewModel;

import java.util.List;

public class RecipeValidator {
    public void validateRecipeId(String id) {
        if (id == null || id.isBlank()) {
            throw new ValidationException("Invalid recipeId.");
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

    public void validate(RecipeViewModel model) {
        validateUserId(model.getName());
        validateRecipeName(model.getName());
        validateRecipeDescription(model.getDescription());
        validateServings(model.getServingsAsDouble());
        validateIngredients(model.getIngredientList());
        validateSteps(model.getStepList());
    }

     /**
     * Validates that a userId is not null or blank.
     * 
     * @param userId to validate
     * @throws ValidationException if the userId is null or blank
     */
   private void validateUserId(String userId) {
        if (userId == null || userId.trim().isBlank()) {
            throw new ValidationException("User id required");
        }
    }

    /**
     * Validates that a recipe name is not null or blank.
     * 
     * @param name to validate
     * @throws ValidationException if the recipe name is invalid
     */
    private void validateRecipeName(String name) {
        if (name == null || name.trim().isBlank()) {
            throw new ValidationException("Recipe name required");
        }
    }

    /**
     * Validates that a recipe description is not null or blank.
     *
     * @param description to validate
     * @throws ValidationException if the recipe description is invalid
     */
    private void validateRecipeDescription(String description) {
        if (description == null || description.trim().isBlank()) {
            throw new ValidationException("Recipe description required");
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
            throw new ValidationException("Servings must be > 0");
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
                throw new ValidationException("Ingredient entry is invalid.");
            }
            if (ing.getName() == null || ing.getName().isBlank()) {
                throw new ValidationException("Ingredient name is required.");
            }
            if (ing.getQuantity() <= 0) {
                throw new ValidationException("Ingredient quantity must be greater than 0.");
            }
            if (ing.getUnit() == null) {
                throw new ValidationException("Ingredient unit is required.");
            }
        }
    }

    /**
     * Validates instruction step entries.
     * Allows null/empty lists.
     * Minutes must be 0 or more.
     * @param steps list item of instructions for a recipe.
     */
    private void validateSteps(List<InstructionStep> steps) {
        if (steps == null) return;

        for (InstructionStep step : steps) {
            if (step == null) {
                throw new ValidationException("Instruction step is invalid.");
            }
            if (step.getDescription() == null || step.getDescription().isBlank()) {
                throw new ValidationException("Instruction description is required.");
            }
            if (step instanceof TimedInstructionStep && ((TimedInstructionStep)step).getSeconds() < 0) {
                throw new ValidationException("Step time must be 0 seconds or more.");
            }
        }
    }

    /**
     * Validates that a recipeId is not null or blank.
     *
     * @param recipeId to validate
     * @throws ValidationException if the userId is null or blank
     */
    private void validateRecipeId(int recipeId) {
        if (recipeId <= 0) {
            throw new ValidationException("recipeId must be > 0");
        }
    }
}
