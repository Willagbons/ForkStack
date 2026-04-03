package com.example.forkstack.presentation.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.forkstack.R;
import com.example.forkstack.application.AppServices;
import com.example.forkstack.business.services.RecipeManager;
import com.example.forkstack.business.services.TagManager;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.dtos.RecipeFormData;
import com.example.forkstack.presentation.constants.UIMessages;
import com.example.forkstack.presentation.managers.IngredientsViewManager;
import com.example.forkstack.presentation.managers.StepsViewManager;
import com.example.forkstack.presentation.managers.TagsViewManager;
import com.example.forkstack.presentation.managers.ViewManagerFactory;
import com.google.android.flexbox.FlexboxLayout;

import java.util.List;
import java.util.Set;

public abstract class RecipeFormActivity extends AppCompatActivity {
    protected RecipeManager recipeManager;
    protected RecipeValidator recipeValidator;

    protected IngredientsViewManager ingredientsManager;
    protected StepsViewManager stepsManager;
    protected TagManager tagManager;
    protected TagsViewManager tagsManager;
    protected EditText nameInput;
    protected EditText descriptionInput;
    protected EditText servingsInput;
    protected EditText caloriesInput;
    protected Button saveButton;
    protected ImageView recipeImagePreview;

    private Uri imageUri = null;
    private boolean imageRemoved = false;
    private ActivityResultLauncher<String> imagePicker;

    protected String userId;
    protected abstract String getSuccessMessage();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        imagePicker = registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
            if (uri != null) {
                getContentResolver().takePersistableUriPermission(
                        uri, Intent.FLAG_GRANT_READ_URI_PERMISSION
                );
                imageUri = uri;
                recipeImagePreview.setImageURI(uri);
            }
        });

        setContentView(getLayoutResourceId());

        initializeDependencies();
        initializeViews();

        if (!validateUserSession()) return;

        onInitialized();

        setupEventListeners();
    }

    /**
     * Subclasses must implement to get their layout resource ID.
     * @return the layout resource ID for the subclass's activity.
     */
    protected abstract int getLayoutResourceId();

    /**
     * Called after basic initialization is complete.
     * Allows subclasses to do additional initialization.
     * Empty method since AddRecipeActivity does no additional initialization.
     */
    protected abstract void onInitialized();

    /**
     * Uses RecipeManager to save a recipe.
     * @param viewModel for building a Recipe object.
     */
    protected abstract void saveRecipe(RecipeFormData viewModel);

    /**
     * Allows subclasses to pre-populate the image preview when editing an existing recipe.
     */
    protected void setImageUri(String uriString) {
        imageRemoved = false;
        if (uriString != null) {
            imageUri = Uri.parse(uriString);
            recipeImagePreview.setImageURI(imageUri);
        }
    }

    /**
     * Display a toast with a message.
     * @param message to display.
     */
    protected void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void initializeDependencies() {
        recipeManager = AppServices.getRecipeManager();
        recipeValidator = AppServices.getRecipeValidator();
        tagManager = AppServices.getTagManager();
    }

    /**
     * Initializes views on the add recipe screen.
     * Includes setting up ingredients and steps managers.
     */
    private void initializeViews() {
        nameInput = findViewById(R.id.input_recipe_name);
        descriptionInput = findViewById(R.id.input_recipe_description);
        servingsInput = findViewById(R.id.input_servings);
        caloriesInput = findViewById(R.id.input_calories);
        saveButton = findViewById(R.id.btn_save_recipe);
        recipeImagePreview = findViewById(R.id.recipe_image_preview);

        servingsInput.setFilters(new InputFilter[]{ new InputFilter.LengthFilter(7) });
        caloriesInput.setFilters(new InputFilter[]{ new InputFilter.LengthFilter(7) });

        LinearLayout ingredientContainer = findViewById(R.id.container_ingredients);
        LinearLayout stepContainer = findViewById(R.id.container_steps);
        ImageButton addIngredientButton = findViewById(R.id.btn_add_ingredient);
        ImageButton addStepButton = findViewById(R.id.btn_add_step);
        FlexboxLayout tagContainer = findViewById(R.id.container_tags);
        ImageButton addTagButton = findViewById(R.id.btn_add_tag);

        ingredientsManager = ViewManagerFactory.createIngredientsManager(this, ingredientContainer, addIngredientButton);
        stepsManager = ViewManagerFactory.createStepsManager(this, stepContainer, addStepButton);
        tagsManager = ViewManagerFactory.createTagsManager(this, tagContainer, addTagButton, tagManager);
    }

    /**
     * Validates if user is logged in.
     * @return true if user session is valid.
     */
    private boolean validateUserSession() {
        userId = getIntent().getStringExtra(DashboardActivity.EXTRA_USER_ID);

        if (userId == null || userId.isBlank()) {
            showToast(UIMessages.MISSING_USER_SESSION);
            finish();
            return false;
        }

        return true;
    }

    private void setupEventListeners() {
        saveButton.setOnClickListener(v -> handleSaveRecipe());

        View chooseImageBtn = findViewById(R.id.btn_choose_image);
        if (chooseImageBtn != null) {
            chooseImageBtn.setOnClickListener(v ->
                    imagePicker.launch("image/*")
            );
        }

        View removeImageBtn = findViewById(R.id.btn_remove_image);
        if (removeImageBtn != null) {
            removeImageBtn.setOnClickListener(v -> {
                imageUri = null;
                imageRemoved = true;
                recipeImagePreview.setImageResource(R.drawable.placeholder);
            });
        }
    }

    /**
     * Collects recipe information from user input.
     * @return A new recipe view model object with user input information.
     */
    private RecipeFormData collectRecipeInformation() {
        String name = getTrimmedTextInput(nameInput);
        String description = getTrimmedTextInput(descriptionInput);
        String servingsStr = getTrimmedTextInput(servingsInput);
        String caloriesStr = getTrimmedTextInput(caloriesInput);
        String imageUriStr;
        if (imageRemoved) {
            imageUriStr = "";
        }else {
            imageUriStr =   imageUri != null ? imageUri.toString() : null;
        }

        List<Ingredient> ingredients = ingredientsManager.collectItems();
        List<InstructionStep> steps = stepsManager.collectItems();
        Set<String> tagNames = tagsManager.getSelectedTagNames();

        return new RecipeFormData(name, description, servingsStr, caloriesStr, imageUriStr, ingredients, steps, tagNames);
    }

    private String getTrimmedTextInput(EditText input) {
        return input.getText().toString().trim();
    }

    /**
     * Creates a recipe object using RecipeManager.
     */
    private void handleSaveRecipe() {
        try {
            RecipeFormData model = collectRecipeInformation();
            saveRecipe(model);
            showToast(getSuccessMessage());
            finish();
        } catch (IllegalArgumentException e) {
            showToast(e.getMessage());
        }
    }
}
