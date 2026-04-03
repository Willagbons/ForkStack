package com.example.forkstack.business.services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.forkstack.business.utils.RecipeFormatter;
import com.example.forkstack.models.Ingredient;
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

    @Test
    void formatTime_underOneMinuteShowsSecondsOnly() {
        assertEquals("45s", RecipeFormatter.formatTime(45));
    }

    @Test
    void formatTime_exactlyOneMinuteShowsMinutesOnly() {
        assertEquals("1m", RecipeFormatter.formatTime(60));
    }

    @Test
    void formatTime_minutesAndRemainingSeconds() {
        assertEquals("1m 30s", RecipeFormatter.formatTime(90));
    }

    @Test
    void formatTime_multipleMinutes() {
        assertEquals("2m 5s", RecipeFormatter.formatTime(125));
    }

    @Test
    void formatTime_zeroSecondsShowsZeroS() {
        assertEquals("0s", RecipeFormatter.formatTime(0));
    }
}