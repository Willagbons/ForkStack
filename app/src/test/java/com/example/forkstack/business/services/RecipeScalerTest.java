package com.example.forkstack.business.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

import com.example.forkstack.business.utils.RecipeScaler;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.Unit;
import com.example.forkstack.models.dtos.RecipeRequest;

import org.junit.jupiter.api.Test;

public class RecipeScalerTest {

    @Test
    void scalePreview_scalesServingsAndIngredientQuantities() {
        RecipeScaler scaler = new RecipeScaler();

        RecipeRequest req = new RecipeRequest("u1", "Pancakes", "Yummy Pancakes", 2, 67);
        Recipe original = new Recipe(req);

        original.addIngredient(new Ingredient("Flour", 100, Unit.GRAMS));
        original.addIngredient(new Ingredient("Milk", 1, Unit.CUPS));

        original.addStep(new InstructionStep("Mix"));
        original.addStep(new InstructionStep("Cook"));

        Recipe scaled = scaler.scalePreview(original, 2.0);

        assertEquals(4, scaled.getServings());
        assertEquals("Pancakes", scaled.getName());
        assertEquals("Yummy Pancakes", scaled.getDescription());

        assertEquals(2, scaled.getIngredients().size());
        assertEquals(200.0, scaled.getIngredients().get(0).getQuantity());
        assertEquals(2.0, scaled.getIngredients().get(1).getQuantity());

        assertEquals(2, scaled.getSteps().size());
        assertEquals("Mix", scaled.getSteps().get(0).getDescription());
    }

    @Test
    void scalePreview_returnsNewRecipeInstance() {
        RecipeScaler scaler = new RecipeScaler();

        RecipeRequest req = new RecipeRequest("u1", "Rice cakes", "uhhh", 2, 5);
        Recipe original = new Recipe(req);

        original.addIngredient(new Ingredient("Sugar", 10, Unit.GRAMS));
        original.addStep(new InstructionStep("Do thing"));

        Recipe scaled = scaler.scalePreview(original, 2.0);

        assertNotSame(original, scaled);
        assertNotSame(original.getIngredients(), scaled.getIngredients());
    }

    @Test
    void scalePreview_preservesIngredientNameAndUnit() {
        RecipeScaler scaler = new RecipeScaler();

        RecipeRequest req = new RecipeRequest("u1", "Pancakes", "Desc", 2, 100);
        Recipe original = new Recipe(req);

        original.addIngredient(new Ingredient("Flour", 100, Unit.GRAMS));
        original.addStep(new InstructionStep("Mix"));

        Recipe scaled = scaler.scalePreview(original, 2.0);

        assertEquals("Flour", scaled.getIngredients().get(0).getName());
        assertEquals(Unit.GRAMS, scaled.getIngredients().get(0).getUnit());
    }
}