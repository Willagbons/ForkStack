package com.example.forkstack.presentation.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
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

import com.example.forkstack.R;
import com.example.forkstack.application.AppServices;
import com.example.forkstack.business.services.RecipeFormatter;
import com.example.forkstack.business.services.RecipeManager;
import com.example.forkstack.business.validation.RecipeNotFoundException;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.presentation.helpers.DifficultyColorMapper;
import com.example.forkstack.presentation.adapters.StepAdapter;
import com.example.forkstack.presentation.helpers.TagChipHelper;
import com.example.forkstack.presentation.helpers.TimerDialogFragment;
import com.example.forkstack.presentation.helpers.WrappingRecyclerView;
import com.example.forkstack.presentation.constants.UIMessages;
import com.google.android.flexbox.FlexboxLayout;

public class ViewRecipeActivity extends AppCompatActivity {

    private RecipeManager recipeManager;

    private TextView title;
    private TextView description;
    private View difficultyBadge;
    private TextView difficulty;
    private EditText servings;
    private TextView calories;

    private LinearLayout ingredientsList;
    private WrappingRecyclerView stepsList;
    private TextView totalTime;
    private FlexboxLayout tagsContainer;

    Button editRecipeButton;

    private String userId;
    private String recipeId;
    private ImageView recipeImage;

    private boolean isFirstLoad = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_recipe);

        initializeDependencies();
        initializeViews();

        if (!validateAndExtractIds()) return;

        loadRecipe(recipeId);
        setupServingsListener();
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
        recipeImage = findViewById(R.id.recipe_image_preview);
        title = findViewById(R.id.recipe_title);
        description = findViewById(R.id.recipe_description);
        difficultyBadge = findViewById(R.id.recipe_difficulty_badge);
        difficulty = findViewById(R.id.recipe_difficulty);
        servings = findViewById(R.id.recipe_servings_input);
        calories = findViewById(R.id.recipe_calories);
        ingredientsList = findViewById(R.id.ingredient_list);
        stepsList = findViewById(R.id.steps_list);
        stepsList.setLayoutManager(new LinearLayoutManager(this));
        editRecipeButton = findViewById(R.id.edit_recipe_button);
        totalTime = findViewById(R.id.recipe_total_time);
        tagsContainer = findViewById(R.id.recipe_tags_container);

        servings.setFilters(new InputFilter[]{ new InputFilter.LengthFilter(7) });
    }

    /**
     * Validates and extracts IDs (userId and recipeId) into class variables.
     * @return true if both IDs are valid.
     */
    private boolean validateAndExtractIds() {
        // Validate user session.
        userId = getIntent().getStringExtra(DashboardActivity.EXTRA_USER_ID);
        if (!validateId(userId, UIMessages.MISSING_USER_SESSION)) return false;

        recipeId = getIntent().getStringExtra(DashboardActivity.EXTRA_RECIPE_ID);
        return validateId(recipeId, UIMessages.INVALID_RECIPE);
    }

    private boolean validateId(String id, String message) {
        if (id == null || id.isBlank()) {
            showToast(message);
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
        } catch (RecipeNotFoundException e) {
            showToast(UIMessages.ERROR_LOADING_RECIPE + e.getMessage());
            finish();
        }
    }

    /**
     * Displays a recipe by setting class variables to their respective values.
     * @param recipe that needs to be displayed.
     */
    private void displayRecipe(Recipe recipe) {
        title.setText(recipe.getName());
        description.setText(recipe.getDescription());
        difficultyBadge.getBackground().setTint(ContextCompat.getColor(this, DifficultyColorMapper.getBgColorRes(recipe.getDifficulty())));
        difficulty.setText(recipe.getDifficulty().name());
        difficulty.setTextColor(ContextCompat.getColor(this, DifficultyColorMapper.getTextColorRes(recipe.getDifficulty())));
        servings.setText(RecipeFormatter.formatQuantity(recipe.getServings()));
        calories.setText(recipe.getCalories() + UIMessages.CALORIES_SUFFIX);

        if (recipe.getImagePath() != null) {
            recipeImage.setImageURI(Uri.parse(recipe.getImagePath()));
        } else {
            recipeImage.setImageResource(R.drawable.placeholder);
        }


        displayIngredients(recipe);
        displaySteps(recipe);
        displayCookTime(recipe);
        TagChipHelper.renderTags(tagsContainer, recipe.getTagNames());
    }

    /**
     * Renders each ingredient using RecipeFormatter so formatting logic stays in the business layer.
     */
    private void displayIngredients(Recipe recipe) {
        ingredientsList.removeAllViews();

        for (Ingredient ing : recipe.getIngredients()) {
            TextView tv = new TextView(this);
            tv.setText(RecipeFormatter.formatIngredient(ing));
            tv.setTextSize(16);
            tv.setPadding(0, 8, 0, 8);
            ingredientsList.addView(tv);
        }
    }

    private void displaySteps(Recipe recipe) {
        StepAdapter stepAdapter = new StepAdapter(recipe.getSteps(),
                this::handleTimerClick);
        stepsList.setAdapter(stepAdapter);
    }

    private void displayCookTime(Recipe recipe) {
        int totalMinutes = recipeManager.getEstimatedCookTime(recipe);
        totalTime.setText(UIMessages.COOK_TIME_PREFIX + totalMinutes + UIMessages.COOK_TIME_SUFFIX);
    }

    private void setupServingsListener() {
        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
        servings.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {
                onServingsChanged(editable);
            }

            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { }
        });
    }

    private void onServingsChanged(Editable editable) {
        String text = editable.toString().trim();
        if (text.isEmpty()) return;

        try {
            double newServings = Double.parseDouble(text);

            if (newServings <= 0) {
                newServings = 1;
                editable.clear();
                editable.append("1");
            }

            Recipe original = recipeManager.getRecipeById(userId, recipeId);
            double multiplier = newServings / original.getServings();

            Recipe scaled = recipeManager.previewScaledRecipe(userId, recipeId, multiplier);
            updateRecipeView(scaled);
        } catch (NumberFormatException e) {
            showToast(UIMessages.INVALID_NUMBER);
        } catch (RecipeNotFoundException e) {
            showToast(e.getMessage());
        }
    }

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
        dialog.show(getSupportFragmentManager(), UIMessages.TIMER);
    }

    private void updateRecipeView(Recipe recipe) {
        displayIngredients(recipe);
        displayCookTime(recipe);
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}