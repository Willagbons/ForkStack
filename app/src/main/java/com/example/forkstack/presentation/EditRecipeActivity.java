package com.example.forkstack.presentation;

import com.example.forkstack.R;
import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;

import java.util.List;
import java.util.Set;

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
       Recipe updated =  recipeManager.updateRecipe(userId, recipeId, viewModel.getName(), viewModel.getDescription(), viewModel.getServingsAsDouble(), viewModel.getIngredientList(), viewModel.getStepList());


        // Sync tags.
        Set<String> existingTags = updated.getTagNames();
        Set<String> selectedTags = viewModel.getTagNames();

        // Remove tags that were unselected.
        for (String tag : existingTags) {
            if (!selectedTags.contains(tag)) {
                recipeManager.removeTag(userId, recipeId, tag);
            }
        }

        // Add new tags.
        for (String tag : selectedTags) {
            if (!existingTags.contains(tag)) {
                recipeManager.addTag(userId, recipeId, tag);
            }
        }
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
                    recipe.getSteps(),
                    recipe.getTagNames()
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
    private void populateForm(String name, String description, double servings, List<Ingredient> ingredients, List<InstructionStep> steps, Set<String> tagNames) {
        nameInput.setText(name);
        descriptionInput.setText(description);
        servingsInput.setText(String.valueOf(servings));
        tagsManager.setTags(tagNames);

        // Clear existing rows.
        ingredientsManager.clear();
        stepsManager.clear();
        tagsManager.setTags(tagNames);

        // Add rows for each ingredient.
        for (Ingredient ingredient : ingredients) {
            ingredientsManager.addRow(ingredient);
        }

        // Add rows for each step.
        for (InstructionStep step : steps) {
            stepsManager.addRow(step);
        }
    }
    @Override
    protected String getSuccessMessage() {
        return ValidationMessages.RECIPE_UPDATED;
    }
}
