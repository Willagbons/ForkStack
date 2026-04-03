package com.example.forkstack.presentation.activities;

import com.example.forkstack.R;
import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.dtos.RecipeFormData;
import com.example.forkstack.models.dtos.RecipeRequest;

public class AddRecipeActivity extends RecipeFormActivity {
    @Override
    protected int getLayoutResourceId() {
        return R.layout.activity_add_recipe;
    }

    @Override
    protected void onInitialized() {
        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
        ingredientsManager.addEmptyRow();
        stepsManager.addEmptyRow();
    }

    @Override
    protected void saveRecipe(RecipeFormData viewModel) {
        Recipe created = recipeManager.createRecipe(
                new RecipeRequest(userId, viewModel.getName(), viewModel.getDescription(), viewModel.getServingsAsDouble(), viewModel.getCaloriesAsInt()),
                viewModel.getIngredientList(),
                viewModel.getStepList(), viewModel.getImageUri()
        );

        for (String tagName : viewModel.getTagNames()) {
            recipeManager.addTag(userId, created.getId(), tagName);
        }
    }

    @Override
    protected String getSuccessMessage() {
        return ValidationMessages.RECIPE_CREATED;
    }
}