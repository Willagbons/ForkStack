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

import java.util.ArrayList;
import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    private static final String TEMP_USER_ID ="u1"; // temporary until login is implemented

    private RecipeManagerImpl recipeManager;
    private RecipeAdapter adapter;

    private List<Recipe> currentRecipes = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        recipeManager = AppServices.getRecipeManager(); // Get recipe manager.

        // Get recycler view element.
        RecyclerView recipeRecyclerView = findViewById(R.id.recipe_list);

        // Set up recycler view.
        recipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RecipeAdapter(currentRecipes, new RecipeAdapter.OnRecipeClickListener() {
            @Override
            public void onOpenRecipe(Recipe recipe) {
                Intent intent = new Intent(DashboardActivity.this, ViewRecipeActivity.class);
                intent.putExtra("USER_ID", TEMP_USER_ID);
                intent.putExtra("RECIPE_ID", recipe.getId());
                startActivity(intent);
            }

            @Override
            public void onEditRecipe(Recipe recipe) {
                // Open edit recipe activity.
                Intent intent = new Intent(DashboardActivity.this, EditRecipeActivity.class);
                intent.putExtra("USER_ID", TEMP_USER_ID);
                intent.putExtra("RECIPE_ID", recipe.getId());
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
            intent.putExtra("USER_ID", TEMP_USER_ID);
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
            currentRecipes = recipeManager.getRecipesByUser(TEMP_USER_ID);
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
                        recipeManager.deleteRecipe(TEMP_USER_ID, recipe.getId());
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
//                        user.setLoggedIn(false);
                        Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(this, RegisterActivity.class);
                        startActivity(intent);
                        finish();
                    } catch (Exception e) {
                        throw new RuntimeException("Could not logout. " + e);
                    }
                }).setNegativeButton("Cancel", null)
                .show();
    }
}
