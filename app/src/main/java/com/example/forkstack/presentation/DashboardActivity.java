package com.example.forkstack.presentation;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.forkstack.R;
import com.example.forkstack.application.AppServices;
import com.example.forkstack.business.services.RecipeManagerImpl;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.User;
import com.example.forkstack.persistence.UserPersistence;

import java.util.ArrayList;
import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    private String userId;

    public static final String EXTRA_USER_ID = "USER_ID";
    public static final String EXTRA_RECIPE_ID = "RECIPE_ID";

    private RecipeManagerImpl recipeManager;
    private RecipeAdapter adapter;

    private List<Recipe> currentRecipes = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Get user id.
        userId = getIntent().getStringExtra(EXTRA_USER_ID);
        if (userId == null || userId.isBlank()) {
            Toast.makeText(this, "No user logged in.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        recipeManager = AppServices.getRecipeManager(); // Get recipe manager.

        // Get recycler view element.
        RecyclerView recipeRecyclerView = findViewById(R.id.recipe_list);

        // Set up recycler view.
        recipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RecipeAdapter(currentRecipes, new RecipeAdapter.OnRecipeClickListener() {
            @Override
            public void onOpenRecipe(Recipe recipe) {
                Intent intent = new Intent(DashboardActivity.this, ViewRecipeActivity.class);
                intent.putExtra(EXTRA_USER_ID, userId);
                intent.putExtra(EXTRA_RECIPE_ID, recipe.getId());
                startActivity(intent);
            }

            @Override
            public void onEditRecipe(Recipe recipe) {
                // Open edit recipe activity.
                Intent intent = new Intent(DashboardActivity.this, EditRecipeActivity.class);
                intent.putExtra(EXTRA_USER_ID, userId);
                intent.putExtra(EXTRA_RECIPE_ID, recipe.getId());
                startActivity(intent);
            }

            @Override
            public void onDeleteRecipe(Recipe recipe) {
                // Show confirmation dialog.
                confirmDelete(recipe);
            }
        });
        recipeRecyclerView.setAdapter(adapter);

        // Floating action button.
        findViewById(R.id.add_recipe_button).setOnClickListener(v -> {
            Intent intent = new Intent(this, AddRecipeActivity.class);
            intent.putExtra(EXTRA_USER_ID, userId);
            startActivity(intent);
        });

        // Account button.
        findViewById(R.id.account_button).setOnClickListener(v -> {
//            confirmLogout(user);
            // CHANGE SIGNATURE
            confirmLogout();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshList();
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
        UserPersistence userPersistence = AppServices.getUserPersistence();
        User user = userPersistence.getUserById(userId);

        if (user == null) {
            Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Logout?")
                .setMessage("Are you sure you want to logout of your account?")
                .setPositiveButton("Logout", (dialog, which) -> {
                    try {
                        user.setIsLoggedIn(false);
                        userPersistence.updateUser(user);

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
}
