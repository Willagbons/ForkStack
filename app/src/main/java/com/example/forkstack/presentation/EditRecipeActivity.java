package com.example.forkstack.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.forkstack.R;
import com.example.forkstack.application.AppServices;
import com.example.forkstack.business.services.RecipeManagerImpl;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.Unit;

import java.util.ArrayList;
import java.util.List;

public class EditRecipeActivity extends RecipeFormActivity {
    private String recipeId;

    @Override
    protected int getLayoutResourceId() {
        return R.layout.activity_edit_recipe;
    }

    @Override
    protected void onInitialized() {
        recipeId = getIntent().getStringExtra(DashboardActivity.EXTRA_RECIPE_ID);

        if (recipeId == null || recipeId.isBlank()) {
            showToast("Invalid recipe.");
            finish();
            return;
        }

        loadRecipe();
    }

    @Override
    protected void saveRecipe(RecipeViewModel viewModel) {
        recipeManager.updateRecipe(userId, recipeId, viewModel.getName(), viewModel.getDescription(), viewModel.getServingsAsDouble(), viewModel.getIngredientList(), viewModel.getStepList());
    }

    /**
     * Loads the recipe from the RecipeManager into the UI.
     */
    private void loadRecipe() {
        try {
            Recipe recipe = recipeManager.getRecipeById(userId, recipeId);

            populateForm(
                    recipe.getName(),
                    recipe.getDescription(),
                    recipe.getServings(),
                    recipe.getIngredients(),
                    recipe.getSteps()
            );
        } catch (Exception e) {
            showToast("Failed to get recipe: " + e.getMessage());
            finish();
        }
    }

    /**
     * Populates the recipe form with the original recipe values.
     * @param name of the recipe.
     * @param description of the recipe.
     * @param servings of the recipe.
     * @param ingredients of the recipe.
     * @param steps of the recipe.
     */
    private void populateForm(String name, String description, double servings, List<Ingredient> ingredients, List<InstructionStep> steps) {
        nameInput.setText(name);
        descriptionInput.setText(description);
        servingsInput.setText(String.valueOf(servings));

        // Clear existing rows.
        ingredientsManager.clear();
        stepsManager.clear();

        // Add rows for each ingredient.
        for (Ingredient ingredient : ingredients) {
            ingredientsManager.addRow(ingredient);
        }

        // Add rows for each step.
        for (InstructionStep step : steps) {
            stepsManager.addRow(step);
        }
    }
}
