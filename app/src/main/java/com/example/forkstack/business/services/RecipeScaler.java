package com.example.forkstack.business.services;

import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.Recipe;

public class RecipeScaler {
    public Recipe scalePreview(Recipe original, double multiplier) {
        double newServings = ServingScaler.scaleServings(original.getServings(), multiplier);

        Recipe scaled = new Recipe(
                original.getUserId(),
                original.getName(),
                original.getDescription(),
                newServings
        );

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