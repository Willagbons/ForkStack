package com.example.forkstack.business.services;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.Unit;

import org.junit.jupiter.api.Test;

public class RecipeFormatterTest {

    @Test
    void formatIngredient_wholeQuantityWithUnit() {
        Ingredient ing = new Ingredient("Flour", 100, Unit.GRAMS);
        assertEquals("100 g Flour", RecipeFormatter.formatIngredient(ing));
    }

    @Test
    void formatIngredient_fractionalQuantityWithUnit() {
        Ingredient ing = new Ingredient("Milk", 1.5, Unit.CUPS);
        assertEquals("1.5 cups Milk", RecipeFormatter.formatIngredient(ing));
    }

    @Test
    void formatIngredient_unitNoneOmitsUnitFromString() {
        Ingredient ing = new Ingredient("Eggs", 2, Unit.NONE);
        assertEquals("2 Eggs", RecipeFormatter.formatIngredient(ing));
    }

    // formatQuantity tests

    @Test
    void formatQuantity_wholeNumberReturnsInteger() {
        assertEquals("5", RecipeFormatter.formatQuantity(5.0));
    }

    @Test
    void formatQuantity_fractionalReturnsOneDecimalPlace() {
        assertEquals("2.5", RecipeFormatter.formatQuantity(2.5));
    }

    @Test
    void formatQuantity_zeroReturnsZero() {
        assertEquals("0", RecipeFormatter.formatQuantity(0.0));
    }

    @Test
    void formatQuantity_largeNumberDoesNotUseExponentialNotation() {
        assertEquals("10000000", RecipeFormatter.formatQuantity(10000000.0));
    }


    // formatTime tests

    @Test
    void formatTime_underOneMinuteShowsSecondsOnly() {
        TimedInstructionStep step = new TimedInstructionStep("Stir", 45);
        assertEquals("45s", RecipeFormatter.formatTime(step));
    }

    @Test
    void formatTime_exactlyOneMinuteShowsMinutesAndZeroSeconds() {
        TimedInstructionStep step = new TimedInstructionStep("Boil", 60);
        assertEquals("1m 0s", RecipeFormatter.formatTime(step));
    }

    @Test
    void formatTime_minutesAndRemainingSeconds() {
        TimedInstructionStep step = new TimedInstructionStep("Simmer", 90);
        assertEquals("1m 30s", RecipeFormatter.formatTime(step));
    }

    @Test
    void formatTime_multipleMinutes() {
        TimedInstructionStep step = new TimedInstructionStep("Bake", 125);
        assertEquals("2m 5s", RecipeFormatter.formatTime(step));
    }

    @Test
    void formatTime_zeroSecondsShowsZeroS() {
        TimedInstructionStep step = new TimedInstructionStep("Wait", 0);
        assertEquals("0s", RecipeFormatter.formatTime(step));
    }
}
