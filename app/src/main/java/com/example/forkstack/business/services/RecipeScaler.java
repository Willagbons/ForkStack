package com.example.forkstack.business.services;

import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.dtos.RecipeRequest;

public class RecipeScaler {
    public Recipe scalePreview(Recipe original, double multiplier) {
        double newServings = ServingScaler.scaleServings(original.getServings(), multiplier);

        RecipeRequest req = new RecipeRequest(original.getUserId(), original.getName(), original.getDescription(), newServings, original.getCalories());
        Recipe scaled = new Recipe(req);

        original.getSteps().forEach(scaled::addStep);

        for (Ingredient ingredient : original.getIngredients()) {
            double newQuantity = ServingScaler.scaleAmount(
                    ingredient.getQuantity(),
                    original.getServings(),
                    newServings
            );
            scaled.addIngredient(ingredient.withQuantity(newQuantity));
        }

        return scaled;
    }
}