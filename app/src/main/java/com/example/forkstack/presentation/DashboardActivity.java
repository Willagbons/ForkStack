package com.example.forkstack.presentation;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.SearchView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.forkstack.R;
import com.example.forkstack.application.AppServices;
import com.example.forkstack.business.constants.RecipeSortOption;
import com.example.forkstack.business.constants.TagCatalog;
import com.example.forkstack.business.services.RecipeManager;
import com.example.forkstack.business.services.UserService;
import com.example.forkstack.business.validation.RecipeNotFoundException;
import com.example.forkstack.business.validation.UserNotFoundException;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.presentation.constants.UIMessages;

import java.util.ArrayList;
import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    private String userId;

    public static final String EXTRA_USER_ID = "USER_ID";
    public static final String EXTRA_RECIPE_ID = "RECIPE_ID";

    private RecipeManager recipeManager;
    private RecipeAdapter adapter;

    private List<Recipe> currentRecipes = new ArrayList<>();

    private RecipeSortOption currentSort = RecipeSortOption.CREATED_DESC;

    private String currentSearchQuery = "";
    private String activeTagFilter = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        injectUserId();
        recipeManager = AppServices.getRecipeManager();
        AppServices.seedSampleRecipesIfEmpty(userId); // Initialize sample recipes.

        setupTagFilterSpinner();

        RecyclerView recipeRecyclerView = findViewById(R.id.recipe_list);
        setupRecyclerView(recipeRecyclerView);

        setupSearchView();
        setupEventListeners();
    }

    private void setupSearchView() {
        SearchView searchView = findViewById(R.id.search_view);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                currentSearchQuery = query;
                refreshList();
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                currentSearchQuery = newText;
                refreshList();
                return true;
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshList();
    }

    private void injectUserId() {
        userId = getIntent().getStringExtra(EXTRA_USER_ID);
        if (userId == null || userId.isBlank()) {
            Toast.makeText(this, UIMessages.NO_USER_LOGGED_IN, Toast.LENGTH_SHORT).show();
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
                startRecipeFormActivity(EditRecipeActivity.class, recipe.getId());
            }

            @Override
            public void onDeleteRecipe(Recipe recipe) {
                confirmDelete(recipe);
            }

            @Override
            public void onDuplicateRecipe(Recipe recipe) {duplicateRecipe(recipe); }
        });
        recyclerView.setAdapter(adapter);
    }

    private void duplicateRecipe(Recipe recipe) {
        try {
            Recipe duplicated = recipeManager.duplicateRecipe(userId, recipe.getId());
            Toast.makeText(
                    this,
                    "Duplicated \"" + recipe.getName() + "\" as \"" + duplicated.getName() + "\"",
                    Toast.LENGTH_SHORT
            ).show();
            refreshList();
        } catch (RecipeNotFoundException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void startRecipeFormActivity(Class<?> activity, String recipeId) {
        Intent intent = new Intent(DashboardActivity.this, activity);
        intent.putExtra(EXTRA_USER_ID, userId);
        intent.putExtra(EXTRA_RECIPE_ID, recipeId);
        startActivity(intent);
    }

    private void setupEventListeners() {
        findViewById(R.id.add_recipe_button).setOnClickListener(v -> {
            Intent intent = new Intent(this, AddRecipeActivity.class);
            intent.putExtra(EXTRA_USER_ID, userId);
            startActivity(intent);
        });
        findViewById(R.id.sort_button).setOnClickListener(this::showSortMenu);
        findViewById(R.id.logout_button).setOnClickListener(v -> confirmLogout());
    }

    private void refreshList() {
        try {
            List<Recipe> results;
            if (currentSearchQuery == null || currentSearchQuery.isBlank()) {
                results = recipeManager.getRecipes(userId, activeTagFilter, currentSort);
            } else {
                results = recipeManager.searchRecipes(userId, currentSearchQuery);
            }
            currentRecipes = results;
            adapter.setRecipes(results);

        } catch (RecipeNotFoundException e) {
            Toast.makeText(this, UIMessages.ERROR_LOADING_RECIPES, Toast.LENGTH_SHORT).show();
        }
    }

    private void confirmDelete(Recipe recipe) {
        new AlertDialog.Builder(this)
                .setTitle(UIMessages.DIALOG_DELETE_TITLE)
                .setMessage("Delete \"" + recipe.getName() + "\"?")
                .setPositiveButton(UIMessages.BUTTON_DELETE, (dialog, which) -> {
                    try {
                        recipeManager.deleteRecipe(userId, recipe.getId());
                        Toast.makeText(this, UIMessages.RECIPE_DELETED, Toast.LENGTH_SHORT).show();
                        refreshList();
                    } catch (RecipeNotFoundException e) {
                        Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton(UIMessages.BUTTON_CANCEL, null)
                .show();
    }

    private void confirmLogout() {
        new AlertDialog.Builder(this)
                .setTitle(UIMessages.DIALOG_LOGOUT_TITLE)
                .setMessage(UIMessages.DIALOG_LOGOUT_MESSAGE)
                .setPositiveButton(UIMessages.BUTTON_LOGOUT, (dialog, which) -> {
                    try {
                        UserService userService = AppServices.getUserService();
                        userService.logout(userId);

                        Toast.makeText(this, UIMessages.LOGGED_OUT, Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(this, RegisterActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    } catch (UserNotFoundException e) {
                        Toast.makeText(this, UIMessages.ERROR_LOGOUT + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton(UIMessages.BUTTON_CANCEL, null)
                .show();
    }

    private void showSortMenu(android.view.View view) {
        android.widget.PopupMenu menu = new android.widget.PopupMenu(this, view);

        menu.getMenu().add(UIMessages.SORT_CREATED_NEWEST);
        menu.getMenu().add(UIMessages.SORT_CREATED_OLDEST);
        menu.getMenu().add(UIMessages.SORT_VIEWED_RECENT);
        menu.getMenu().add(UIMessages.SORT_VIEWED_OLDEST);
        menu.getMenu().add(UIMessages.SORT_CALORIES_HIGHEST);
        menu.getMenu().add(UIMessages.SORT_CALORIES_LOWEST);

        menu.setOnMenuItemClickListener(item -> {
            switch(item.getTitle().toString()) {
                case UIMessages.SORT_CREATED_NEWEST:
                    currentSort = RecipeSortOption.CREATED_DESC;
                    break;
                case UIMessages.SORT_CREATED_OLDEST:
                    currentSort = RecipeSortOption.CREATED_ASC;
                    break;
                case UIMessages.SORT_VIEWED_RECENT:
                    currentSort = RecipeSortOption.VIEWED_DESC;
                    break;
                case UIMessages.SORT_VIEWED_OLDEST:
                    currentSort = RecipeSortOption.VIEWED_ASC;
                    break;
                case UIMessages.SORT_CALORIES_HIGHEST:
                    currentSort = RecipeSortOption.CALORIES_DESC;
                    break;
                case UIMessages.SORT_CALORIES_LOWEST:
                    currentSort = RecipeSortOption.CALORIES_ASC;
                    break;
            }
            refreshList();
            return true;
        });
        menu.show();
    }


    private void setupTagFilterSpinner() {
        Spinner spinner = findViewById(R.id.tag_filter_spinner);

        List<String> options = new ArrayList<>();
        options.add("All");
        options.addAll(TagCatalog.PREBUILT_TAGS);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, options);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                activeTagFilter = selected.equals("All") ? null : selected;
                refreshList();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }


}