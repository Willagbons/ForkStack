package com.example.forkstack.presentation.activities;

import com.example.forkstack.R;
import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.business.services.RecipeFormatter;
import com.example.forkstack.business.validation.RecipeNotFoundException;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.dtos.RecipeFormData;
import com.example.forkstack.models.dtos.RecipeRequest;
import com.example.forkstack.presentation.constants.UIMessages;

import java.util.List;
import java.util.Set;

public class EditRecipeActivity extends RecipeFormActivity {
    private String recipeId;
    private String existingImagePath;
    @Override
    protected int getLayoutResourceId() {
        return R.layout.activity_edit_recipe;
    }

    @Override
    protected void onInitialized() {
        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
        recipeId = getIntent().getStringExtra(DashboardActivity.EXTRA_RECIPE_ID);

        if (recipeId == null || recipeId.isBlank()) {
            showToast(UIMessages.INVALID_RECIPE);
            finish();
            return;
        }

        loadRecipe();
    }

    @Override
    protected void saveRecipe(RecipeFormData viewModel) {
        String imageUriToSave;
        if (viewModel.isImageRemoved()) {
            imageUriToSave = null;
        } else if (viewModel.getImageUri() != null) {
            imageUriToSave = viewModel.getImageUri();
        } else {
            imageUriToSave = existingImagePath;
        }
        recipeManager.updateRecipe(
                recipeId,
                new RecipeRequest(userId, viewModel.getName(), viewModel.getDescription(), viewModel.getServingsAsDouble(), viewModel.getCaloriesAsInt()),
                viewModel.getIngredientList(),
                viewModel.getStepList(),
                imageUriToSave
        );

        recipeManager.syncTags(userId, recipeId, viewModel.getTagNames());
    }

    /**
     * Loads the recipe from the RecipeManager into the UI.
     */
    private void loadRecipe() {
        try {
            Recipe recipe = recipeManager.getRecipeById(userId, recipeId);
            existingImagePath = recipe.getImagePath();
            populateForm(
                    recipe.getName(),
                    recipe.getDescription(),
                    recipe.getServings(),
                    recipe.getCalories(),
                    recipe.getIngredients(),
                    recipe.getSteps(),
                    recipe.getTagNames(),
                    recipe.getImagePath()
            );
        } catch (RecipeNotFoundException e) {
            showToast(UIMessages.ERROR_FETCHING_RECIPE + e.getMessage());
            finish();
        }
    }

    /**
     * Populates the recipe form with the original recipe values.
     * @param name of the recipe.
     * @param description of the recipe.
     * @param servings of the recipe.
     * @param calories of the recipe.
     * @param ingredients of the recipe.
     * @param steps of the recipe.
     */
    private void populateForm(String name, String description, double servings, int calories, List<Ingredient> ingredients, List<InstructionStep> steps, Set<String> tagNames, String imagePath) {
        nameInput.setText(name);
        descriptionInput.setText(description);
        servingsInput.setText(RecipeFormatter.formatQuantity(servings));
        caloriesInput.setText(String.valueOf(calories));

        setImageUri(imagePath);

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