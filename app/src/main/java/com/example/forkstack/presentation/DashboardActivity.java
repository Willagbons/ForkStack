package com.example.forkstack.presentation;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.forkstack.R;
import com.example.forkstack.application.AppServices;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.Unit;
import com.example.forkstack.models.User;
import com.example.forkstack.business.services.RecipeManager;
import com.example.forkstack.business.services.UserService;
import com.example.forkstack.models.Recipe;

import java.util.ArrayList;
import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    private String userId;

    public static final String EXTRA_USER_ID = "USER_ID";
    public static final String EXTRA_RECIPE_ID = "RECIPE_ID";

    private RecipeManager recipeManager;
    private RecipeAdapter adapter;

    private List<Recipe> currentRecipes = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        injectUserId();
        recipeManager = AppServices.getRecipeManager(); // Get recipe manager.

        RecyclerView recipeRecyclerView = findViewById(R.id.recipe_list);
        setupRecyclerView(recipeRecyclerView);

        setupEventListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshList();
    }

    private void injectUserId() {
        userId = getIntent().getStringExtra(EXTRA_USER_ID);
        if (userId == null || userId.isBlank()) {
            Toast.makeText(this, "No user logged in.", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void setupRecyclerView(RecyclerView recyclerView) {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RecipeAdapter(currentRecipes, new RecipeAdapter.OnRecipeClickListener() {
            @Override
            public void onOpenRecipe(Recipe recipe) {
                startRecipeFormActivity(ViewRecipeActivity.class, recipe.getId());
            }

            @Override
            public void onEditRecipe(Recipe recipe) {
                // Open edit recipe activity.
                startRecipeFormActivity(EditRecipeActivity.class, recipe.getId());
            }

            @Override
            public void onDeleteRecipe(Recipe recipe) {
                // Show confirmation dialog.
                confirmDelete(recipe);
            }
        });
        recyclerView.setAdapter(adapter);
    }

    private void startRecipeFormActivity(Class<?> activity, String recipeId) {
        Intent intent = new Intent(DashboardActivity.this, activity);
        intent.putExtra(EXTRA_USER_ID, userId);
        intent.putExtra(EXTRA_RECIPE_ID, recipeId);
        startActivity(intent);
    }

    private void setupEventListeners() {
        // Floating action button.
        findViewById(R.id.add_recipe_button).setOnClickListener(v -> {
            Intent intent = new Intent(this, AddRecipeActivity.class);
            intent.putExtra(EXTRA_USER_ID, userId);
            startActivity(intent);
        });

        // Account button.
        findViewById(R.id.account_button).setOnClickListener(v -> {
            confirmLogout();
        });

        populateRecipes();
    }

    // Refreshes the recipe list.
    private void refreshList() {
        try {
            currentRecipes = recipeManager.getRecipesByUser(userId);
            adapter.clearRecipes(); // Clears RecyclerView.
            adapter.setRecipes(currentRecipes); // Updates RecyclerView.
        } catch (Exception e) {
            Toast.makeText(this, "Could not load recipes", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Prompts the user to confirm deletion of a recipe.
     * @param recipe - The recipe to be deleted.
     */
    private void confirmDelete(Recipe recipe) {
        new AlertDialog.Builder(this)
                .setTitle("Delete recipe?")
                .setMessage("Delete \"" + recipe.getName() + "\"?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    try {
                        recipeManager.deleteRecipe(userId, recipe.getId());
                        Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
                        refreshList();
                    } catch (Exception e) {
                        Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Prompts the user for the confirmation of logging out.
    private void confirmLogout() {
        new AlertDialog.Builder(this)
                .setTitle("Logout?")
                .setMessage("Are you sure you want to logout of your account?")
                .setPositiveButton("Logout", (dialog, which) -> {
                    try {
                        UserService userService = AppServices.getUserService();
                        userService.logout(userId);

                        Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(this, RegisterActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    } catch (Exception e) {
                        Toast.makeText(this, "Could not logout: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void populateRecipes() {
        if (!recipeManager.getRecipesByUser(userId).isEmpty()) return;

        recipeManager.createRecipe(userId, "Pasta Carbonara", "A classic Italian pasta dish", 2,
                List.of(
                        new Ingredient("Spaghetti", 200, Unit.GRAMS),
                        new Ingredient("Eggs", 2, Unit.NONE),
                        new Ingredient("Parmesan", 100, Unit.GRAMS),
                        new Ingredient("Bacon", 150, Unit.GRAMS)
                ),
                List.of(
                        new TimedInstructionStep("Boil pasta until al dente", 600),
                        new InstructionStep("Fry bacon until crispy"),
                        new TimedInstructionStep("Mix eggs and parmesan, then combine all ingredients off the heat", 120)
                )
        );

        recipeManager.createRecipe(userId, "Scrambled Eggs", "Simple and fluffy scrambled eggs", 1,
                List.of(
                        new Ingredient("Eggs", 3, Unit.NONE),
                        new Ingredient("Butter", 10, Unit.GRAMS),
                        new Ingredient("Salt", 1, Unit.GRAMS)
                ),
                List.of(
                        new InstructionStep("Whisk eggs with salt"),
                        new TimedInstructionStep("Melt butter in pan on low heat", 60),
                        new TimedInstructionStep("Add eggs and stir slowly until just set", 180)
                )
        );
    }
}
