package com.example.forkstack.business.validation;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.example.forkstack.business.services.CookTimeEstimator;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.Unit;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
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
                0,
                List.of(new Ingredient("Flour", 100, Unit.GRAMS)),
                List.of(new InstructionStep("Mix"),
                        new TimedInstructionStep("Cook", 60))
        ));
    }

    @Test
    void recipeValidator_failsOnBlankName() {
        RecipeValidator validator = new RecipeValidator();

        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "   ", "Desc", 1, 0, List.of(), List.of()));
    }

    @Test
    void recipeValidator_failsOnIngredientNonPositiveQuantity() {
        RecipeValidator validator = new RecipeValidator();

        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 1, 0,
                        List.of(new Ingredient("Sugar", 0, Unit.GRAMS)),
                        List.of()));
    }

    @Test
    void recipeValidator_failsOnBlankStepDescription() {
        RecipeValidator validator = new RecipeValidator();

        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 1, 0, List.of(),
                        List.of(new InstructionStep("   "))));
    }

    @Test
    void recipeValidator_failsOnNegativeTimedStepSeconds() {
        RecipeValidator validator = new RecipeValidator();

        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 1, 0, List.of(),
                        List.of(new TimedInstructionStep("Wait", -1))));
    }

    @Test
    void recipeValidator_validateRecipeId_failsOnNullOrBlank() {
        RecipeValidator validator = new RecipeValidator();

        assertThrows(ValidationException.class, () -> validator.validateRecipeId(null));
        assertThrows(ValidationException.class, () -> validator.validateRecipeId("   "));
    }

    @Test
    void validate_acceptsNullIngredientList() {
        RecipeValidator validator = new RecipeValidator();
        assertDoesNotThrow(() ->
                validator.validate("u1", "Name", "Desc", 1, 0, null, List.of()));
    }

    @Test
    void validate_acceptsNullStepList() {
        RecipeValidator validator = new RecipeValidator();
        assertDoesNotThrow(() ->
                validator.validate("u1", "Name", "Desc", 1, 0, List.of(), null));
    }

    @Test
    void validate_throwsOnNullIngredientEntry() {
        RecipeValidator validator = new RecipeValidator();
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(null);

        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 1, 0, ingredients, List.of()));
    }

    @Test
    void validate_throwsOnNullStepEntry() {
        RecipeValidator validator = new RecipeValidator();
        List<InstructionStep> steps = new ArrayList<>();
        steps.add(null);

        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 1, 0, List.of(), steps));
    }

    @Test
    void validate_throwsOnNullIngredientName() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 1, 0,
                        List.of(new Ingredient(null, 1, Unit.GRAMS)),
                        List.of()));
    }

    @Test
    void validate_throwsOnBlankIngredientName() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 1, 0,
                        List.of(new Ingredient("  ", 1, Unit.GRAMS)),
                        List.of()));
    }

    @Test
    void validate_throwsOnNullIngredientUnit() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 1, 0,
                        List.of(new Ingredient("Flour", 1, null)),
                        List.of()));
    }

    @Test
    void validate_throwsOnNullUserId() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class, () ->
                validator.validate(null, "Name", "Desc", 1, 0, List.of(), List.of()));
    }

    @Test
    void validate_throwsOnBlankUserId() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class, () ->
                validator.validate("  ", "Name", "Desc", 1, 0, List.of(), List.of()));
    }

    @Test
    void validate_throwsOnNullDescription() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", null, 1, 0, List.of(), List.of()));
    }

    @Test
    void validate_throwsOnZeroServings() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 0, 0, List.of(), List.of()));
    }

    @Test
    void validate_throwsOnNegativeServings() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", -1, 0, List.of(), List.of()));
    }

    @Test
    void cookTimeEstimator_throwsWhenRecipeStepsIsNull() {
        CookTimeEstimator estimator = new CookTimeEstimator();
        Recipe mockRecipe = mock(Recipe.class);
        when(mockRecipe.getSteps()).thenReturn(null);

        assertThrows(IllegalArgumentException.class, () -> estimator.estimateMinutes(mockRecipe));
    }

    @Test
    void validate_throwsOnServingsExceedingMaxLength() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 10000000, 0, List.of(), List.of()));
    }

    @Test
    void validate_acceptsServingsAtMaxLength() {
        RecipeValidator validator = new RecipeValidator();
        assertDoesNotThrow(() ->
                validator.validate("u1", "Name", "Desc", 9999999, 0, List.of(), List.of()));
    }

    @Test
    void validate_throwsOnIngredientQuantityExceedingMaxLength() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 1, 0,
                        List.of(new Ingredient("Flour", 10000000, Unit.GRAMS)),
                        List.of()));
    }

    @Test
    void validate_acceptsIngredientQuantityAtMaxLength() {
        RecipeValidator validator = new RecipeValidator();
        assertDoesNotThrow(() ->
                validator.validate("u1", "Name", "Desc", 1, 0,
                        List.of(new Ingredient("Flour", 9999999, Unit.GRAMS)),
                        List.of()));
    }

    @Test
    void validate_throwsOnNegativeCalories() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 1, -1, List.of(), List.of()));
    }

    @Test
    void validate_acceptsZeroCalories() {
        RecipeValidator validator = new RecipeValidator();
        assertDoesNotThrow(() ->
                validator.validate("u1", "Name", "Desc", 1, 0, List.of(), List.of()));
    }

    @Test
    void validate_throwsOnCaloriesExceedingMaxLength() {
        RecipeValidator validator = new RecipeValidator();
        assertThrows(ValidationException.class, () ->
                validator.validate("u1", "Name", "Desc", 1, 10000000, List.of(), List.of()));
    }
}