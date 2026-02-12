package com.example.forkstack.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.forkstack.R;
import com.example.forkstack.application.AppServices;
import com.example.forkstack.business.services.RecipeManagerImpl;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;

public class ViewRecipeActivity extends AppCompatActivity {

    private RecipeManagerImpl recipeManager;

    private ImageView recipeImage;
    private TextView title;
    private TextView description;
    private EditText servings;

    private LinearLayout ingredientsList;
    private LinearLayout stepsList;

    private String userId;
    private String recipeId;
    private TextView totalTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_recipe);

        Button editRecipeButton;

        // Get UI elements.
        recipeImage = findViewById(R.id.recipe_image);
        title = findViewById(R.id.recipe_title);
        description = findViewById(R.id.recipe_description);
        servings = findViewById(R.id.recipe_servings_input);
        ingredientsList = findViewById(R.id.ingredient_list);
        stepsList = findViewById(R.id.steps_list);
        editRecipeButton = findViewById(R.id.edit_recipe_button);
        totalTime = findViewById(R.id.recipe_total_time);

        recipeManager = AppServices.getRecipeManager();

        // Get IDs from intent.
        userId = getIntent().getStringExtra(DashboardActivity.EXTRA_USER_ID);
        if (userId == null || userId.isBlank()) {
            Toast.makeText(this, "Missing user session. Please log in again.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        String recipeId;
        recipeId = getIntent().getStringExtra(DashboardActivity.EXTRA_RECIPE_ID);
        if (recipeId == null || recipeId.isBlank()) {
            Toast.makeText(this, "Invalid recipe.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        loadRecipe(recipeId);

        editRecipeButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, EditRecipeActivity.class);
            intent.putExtra(DashboardActivity.EXTRA_USER_ID, userId);
            intent.putExtra(DashboardActivity.EXTRA_RECIPE_ID, recipeId);
            startActivity(intent);
        });
    }

    private void loadRecipe(String recipeId) {
        Recipe recipe = recipeManager.getRecipeById(userId, recipeId);

        if (recipe == null) {
            Toast.makeText(this, "Recipe not found!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        recipeImage.setImageResource(recipe.getImageResourceId());

        title.setText(recipe.getName());
        description.setText(recipe.getDescription());
        servings.setText(String.valueOf(recipe.getServings()));
        servings.setEnabled(false);

        // Ingredient list.
        ingredientsList.removeAllViews();
        for (Ingredient ing : recipe.getIngredients()) {
            TextView tv = new TextView(this);
            tv.setText(ing.getQuantity() + " " + ing.getUnit() + " " + ing.getName());
            tv.setTextSize(16);
            tv.setPadding(0, 8, 0, 8);
            ingredientsList.addView(tv);
        }

        // Steps list.
        stepsList.removeAllViews();
        for (InstructionStep step : recipe.getSteps()) {
            TextView tv = new TextView(this);
            if (step instanceof TimedInstructionStep) {
                int sec = ((TimedInstructionStep) step).getSeconds();
                int min = sec / 60;
                int remainingSec = sec % 60;
                tv.setText(step.getDescription() + " (" + min + "m " + remainingSec + "s)");
            } else {
                tv.setText(step.getDescription());
            }
            tv.setTextSize(16);
            tv.setPadding(0, 8, 0, 8);
            stepsList.addView(tv);
        }

        //total cook time.
        int totalMinutes = recipe.getTotalCookMinutes();
        totalTime.setText("Total cook time: " + totalMinutes + " min");
    }
}