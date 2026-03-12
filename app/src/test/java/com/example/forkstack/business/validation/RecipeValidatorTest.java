package com.example.forkstack.business.validation;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.Unit;

import org.junit.jupiter.api.Test;

import java.util.List;

public class RecipeValidatorTest {

    @Test
    void recipeValidator_acceptsValidRecipe() {
        RecipeValidator validator = new RecipeValidator();

        assertDoesNotThrow(() -> validator.validate(
                "u1",
                "Pancakes",
                "Tasty breakfast",
                2,
                List.of(new Ingredient("Flour", 100, Unit.GRAMS)),
                List.of(new InstructionStep("Mix"),
                        new TimedInstructionStep("Cook", 60))
        ));
    }

    @Test
    void recipeValidator_failsOnBlankName() {
        RecipeValidator validator = new RecipeValidator();

        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "   ", "Desc", 1, List.of(), List.of()));
    }

    @Test
    void recipeValidator_failsOnIngredientNonPositiveQuantity() {
        RecipeValidator validator = new RecipeValidator();

        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 1,
                        List.of(new Ingredient("Sugar", 0, Unit.GRAMS)),
                        List.of()));
    }

    @Test
    void recipeValidator_failsOnBlankStepDescription() {
        RecipeValidator validator = new RecipeValidator();

        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 1, List.of(),
                        List.of(new InstructionStep("   "))));
    }

    @Test
    void recipeValidator_failsOnNegativeTimedStepSeconds() {
        RecipeValidator validator = new RecipeValidator();

        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 1, List.of(),
                        List.of(new TimedInstructionStep("Wait", -1))));
    }

    @Test
    void recipeValidator_validateRecipeId_failsOnNullOrBlank() {
        RecipeValidator validator = new RecipeValidator();

        assertThrows(ValidationException.class, () -> validator.validateRecipeId(null));
        assertThrows(ValidationException.class, () -> validator.validateRecipeId("   "));
    }

}
