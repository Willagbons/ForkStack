package com.example.forkstack.business.services;

import java.util.ArrayList;
import java.util.List;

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

        scaled.setSteps(original.getSteps());

        List<Ingredient> scaledIngredients = new ArrayList<>();
        for (Ingredient ingredient : original.getIngredients()) {
            double newQuantity = ServingScaler.scaleAmount(
                    ingredient.getQuantity(),
                    original.getServings(),
                    newServings
            );
            scaledIngredients.add(
                    new Ingredient(
                            ingredient.getName(),
                            newQuantity,
                            ingredient.getUnit()
                    )
            );
        }

        scaled.setIngredients(scaledIngredients);
        return scaled;
    }
}