package com.example.forkstack.presentation;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.forkstack.R;
import com.example.forkstack.application.AppServices;

import com.example.forkstack.business.services.RecipeManagerImpl;
import com.example.forkstack.models.Recipe;

import java.util.ArrayList;
import java.util.List;


public class RecipeListActivity extends AppCompatActivity {

    private static final String TEMP_USER_ID ="u1"; // temporary till we implement login then String userId = User.getCurrentUserId();

    private RecipeManagerImpl recipeManager;
    private ListView recipeListView;
    private Button addRecipeButton;

    // will store real objects here as delete/update need IDs
    private List<Recipe> currentRecipes = new ArrayList<>();

    /**
     * called when screen is created,
     * connects the java class to the XML layout
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_list);
        recipeManager = AppServices.getRecipeManager();
        recipeListView = findViewById(R.id.recipe_list);
        addRecipeButton = findViewById(R.id.btn_add_recipe);

         // add
        addRecipeButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddRecipeActivity.class);
            intent.putExtra("USER_ID", TEMP_USER_ID);
            startActivity(intent);
        });

        // update via a tap
        recipeListView.setOnItemClickListener((parent, view, position, id) -> {
            Recipe selected = currentRecipes.get(position);
            Intent intent = new Intent(this, EditRecipeActivity.class);
            intent.putExtra("USER_ID", TEMP_USER_ID);
            intent.putExtra("RECIPE_ID", selected.getId());
            startActivity(intent);
        });

        // delete via long press
        recipeListView.setOnItemLongClickListener((parent, view, position, id) -> {
            confirmDelete(currentRecipes.get(position));
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshList();
    }

    private void refreshList() {
        try {
            currentRecipes = recipeManager.getRecipesByUser(TEMP_USER_ID);

            List<String> display = new ArrayList<>();
            for (Recipe r : currentRecipes) {
                display.add(r.getName() + " (Servings: " + r.getServings() + ")");
            }

            recipeListView.setAdapter(new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    display
            ));
        } catch (Exception e) {
            Toast.makeText(this, "Could not load recipes", Toast.LENGTH_SHORT).show();
        }
    }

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
}