package com.example.forkstack.presentation;

import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.forkstack.R;
import com.example.forkstack.application.AppServices;
import com.example.forkstack.business.services.RecipeManagerImpl;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class ViewRecipeActivity extends AppCompatActivity {

    private RecipeManagerImpl recipeManager;

    private ImageView recipeImage;
    private TextView title;
    private TextView description;
    private EditText servings;

    private LinearLayout ingredientsList;
    private RecyclerView stepsList;

    Button editRecipeButton;

    private String userId;
    private String recipeId;

    private TextView totalTime;

    private boolean isFirstLoad = true;

    private LinearLayout tagsContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_recipe);

        initializeDependencies();
        initializeViews();

        if (!validateAndExtractIds()) return;

        loadRecipe(recipeId);

        setupEventListeners();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (!isFirstLoad && recipeId != null) {
            loadRecipe(recipeId);
        }
        isFirstLoad = false;
    }

    private void initializeDependencies() {
        recipeManager = AppServices.getRecipeManager();
    }

    private void initializeViews() {
        recipeImage = findViewById(R.id.recipe_image);
        title = findViewById(R.id.recipe_title);
        description = findViewById(R.id.recipe_description);
        servings = findViewById(R.id.recipe_servings_input);
        ingredientsList = findViewById(R.id.ingredient_list);
        stepsList = findViewById(R.id.steps_list);
        stepsList.setLayoutManager(new LinearLayoutManager(this));
        editRecipeButton = findViewById(R.id.edit_recipe_button);
        totalTime = findViewById(R.id.recipe_total_time);
        tagsContainer = findViewById(R.id.recipe_tags_container);
    }

    /**
     * Validates and extracts IDs (userId and recipeId) into class variables.
     * @return True if valid IDs.
     */
    private boolean validateAndExtractIds() {
        // Validate user session.
        userId = getIntent().getStringExtra(DashboardActivity.EXTRA_USER_ID);
        boolean isValid = validateId(userId, "Missing user session. Please log in again.");
        // Return false if it is invalid.
        if (!isValid) return false;

        // Validate recipeId.
        recipeId = getIntent().getStringExtra(DashboardActivity.EXTRA_RECIPE_ID);
        // Return false if it is invalid, or true if both are valid.
        return validateId(recipeId, "Invalid recipe.");
    }

    /**
     * Validates an ID by checking if it is null or blank.
     * @param id that needs to be validated.
     * @param message to show upon encountering an invalid ID.
     * @return True if ID is valid.
     */
    private boolean validateId(String id, String message) {
        if (id == null || id.isBlank()) {
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
            finish();
            return false;
        }

        return true;
    }

    /**
     * Loads a recipe from RecipeManager.
     * @param recipeId of the recipe that needs to be loaded.
     */
    private void loadRecipe(String recipeId) {
        try {
            Recipe recipe = recipeManager.getRecipeById(userId, recipeId);
            displayRecipe(recipe);
            setupServingsListener();
        } catch (Exception e) {
            showToast("Error loading recipe: " + e.getMessage());
            finish();
        }
    }

    /**
     * Displays a recipe by setting class variables to their respective values.
     * @param recipe that needs to be displayed.
     */
    private void displayRecipe(Recipe recipe) {
        recipeImage.setImageResource(recipe.getImageResourceId());
        title.setText(recipe.getName());
        description.setText(recipe.getDescription());
        servings.setText(String.valueOf(recipe.getServings()));

        displayIngredients(recipe);
        displaySteps(recipe);
        displayCookTime(recipe);
        displayTags(recipe);
    }

    /**
     * Displays all ingredients in a recipe.
     * @param recipe that needs to be displayed.
     */
    private void displayIngredients(Recipe recipe) {
        // Clear the ingredients list.
        ingredientsList.removeAllViews();

        // Iterate through each ingredient and display it.
        for (Ingredient ing : recipe.getIngredients()) {
            TextView tv = new TextView(this);
            String ingredientStr = formatIngredient(ing);
            tv.setText(ingredientStr);
            tv.setTextSize(16);
            tv.setPadding(0, 8, 0, 8);
            ingredientsList.addView(tv);
        }
    }

    private String formatIngredient(Ingredient ing) {
        String unit = ing.getUnit().toString() + " ";
        if (unit.equals("none ")) {
            unit = "";
        }

        return formatQuantity(ing.getQuantity()) + " " + unit + ing.getName();
    }

    private String formatQuantity(double qty) {
        if (qty == Math.floor(qty)) return String.valueOf((int) qty);
        return String.format(Locale.getDefault(), "%.1f", qty);
    }

    /**
     * Displays all steps in a recipe.
     * @param recipe to be displayed.
     */
    private void displaySteps(Recipe recipe) {
        StepAdapter stepAdapter = new StepAdapter(recipe.getSteps(), (step, timer) -> handleTimerClick(step, timer));
        stepsList.setAdapter(stepAdapter);
    }

    /**
     * Displays the total cook time for a recipe.
     * @param recipe to be displayed.
     */
    private void displayCookTime(Recipe recipe) {
        int totalMinutes = recipeManager.getEstimatedCookTime(recipe);
        String cookTimeStr = "Estimated cook time: " + totalMinutes + " min";
        totalTime.setText(cookTimeStr);
    }

    private void displayTags(Recipe recipe) {
        tagsContainer.removeAllViews();

        if (recipe.getTagNames().isEmpty()) {
            TextView emptyView = new TextView(this);
            emptyView.setText("No tags");
            emptyView.setTextSize(16);
            emptyView.setPadding(0,8,0,8);
            tagsContainer.addView(emptyView);
            return;
        }

        List<String> sortedTags = new ArrayList<>(recipe.getTagNames());
        Collections.sort(sortedTags);

        for (String tagName : sortedTags) {
            TextView tv = new TextView(this);
            tv.setText(tagName);
            tv.setTextSize(14);
            tv.setPadding(24, 12, 24, 12);

            GradientDrawable chipBackground = (GradientDrawable)
                    ContextCompat.getDrawable(this, R.drawable.tag_chip_background).mutate();
            chipBackground.setColor(ContextCompat.getColor(
                    this,
                    TagColorMapper.getBackgroundColorRes(tagName)
            ));

            tv.setBackground(chipBackground);
            tv.setTextColor(ContextCompat.getColor(
                    this,
                    TagColorMapper.getTextColorRes()
            ));

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 0, 12);
            tv.setLayoutParams(params);

            tagsContainer.addView(tv);
        }
    }

    /**
     * Sets up an event listener for when the number of servings is changed.
     */
    private void setupServingsListener() {
        servings.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {
                onServingsChanged(editable);
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // Not needed but required by interface.
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Not needed but required by interface.
            }
        });
    }

    /**
     * Displays a new ingredients list when the number of servings is changed.
     * @param editable The servings input field.
     */
    private void onServingsChanged(Editable editable) {
        // Validate servings input.
        String text = editable.toString().trim();
        if (text.isEmpty()) return;

        try {
            double newServings = Double.parseDouble(text);
            Recipe original = recipeManager.getRecipeById(userId, recipeId);
            double multiplier = newServings / original.getServings();

            // Get the new recipe with scaled ingredients.
            Recipe scaled = recipeManager.previewScaledRecipe(userId, recipeId, multiplier);
            updateRecipeView(scaled);
        } catch (NumberFormatException e) {
            Toast.makeText(ViewRecipeActivity.this, "Invalid number.", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(ViewRecipeActivity.this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Sets up all event listeners needed for this activity.
     */
    private void setupEventListeners() {
        editRecipeButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, EditRecipeActivity.class);
            intent.putExtra(DashboardActivity.EXTRA_USER_ID, userId);
            intent.putExtra(DashboardActivity.EXTRA_RECIPE_ID, recipeId);
            startActivity(intent);
        });
    }

    private void handleTimerClick(TimedInstructionStep step, ImageButton timerButton) {
        TimerDialogFragment dialog = TimerDialogFragment.newInstance(step.getSeconds(), timerButton);
        dialog.show(getSupportFragmentManager(), "timer");
    }

    private void updateRecipeView(Recipe recipe) {
        displayIngredients(recipe);
        displayCookTime(recipe);
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}