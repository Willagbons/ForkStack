package com.example.forkstack.presentation;

import com.example.forkstack.R;

public class AddRecipeActivity extends RecipeFormActivity {
    @Override
    protected int getLayoutResourceId() {
        return R.layout.activity_add_recipe;
    }

    @Override
    protected void onInitialized() {
        ingredientsManager.addEmptyRow();
        stepsManager.addEmptyRow();
    }

    protected void saveRecipe(RecipeViewModel viewModel) {
        recipeManager.createRecipe(userId, viewModel.getName(), viewModel.getDescription(), viewModel.getServingsAsDouble(), viewModel.getIngredientList(), viewModel.getStepList());
    }
}