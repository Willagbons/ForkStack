package com.example.forkstack.presentation;

import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.forkstack.R;
import com.example.forkstack.models.Recipe;

import java.util.ArrayList;
import java.util.List;

public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder> {
    private final List<Recipe> recipes = new ArrayList<>();
    private final OnRecipeClickListener listener;

    public RecipeAdapter(List<Recipe> initialRecipes, OnRecipeClickListener listener) {
        this.listener = listener;
        setRecipes(initialRecipes);
    }

    /**
     * Interface for handling click events on recipes.
     * Includes methods for opening, editing, and deleting a recipe.
     */
    public interface OnRecipeClickListener {
        /**
         * Opens a recipe in a new activity that shows its details.
         * @param recipe to open.
         */
        void onOpenRecipe(Recipe recipe);

        /**
         * Opens an activity for editing a recipe.
         * @param recipe to edit.
         */
        void onEditRecipe(Recipe recipe);

        /**
         * Deletes a recipe.
         * @param recipe to delete.
         */
        void onDeleteRecipe(Recipe recipe);
    }

    /**
     * Sets the recipes to be displayed in the adapter.
     * @param newRecipes to set.
     */
    protected void setRecipes(List<Recipe> newRecipes) {
        recipes.clear();
        if (newRecipes != null) {
            recipes.addAll(newRecipes);
        }
        notifyDataSetChanged();
    }

    protected Recipe getRecipeAt(int position) {
        return recipes.get(position);
    }

    @NonNull
    @Override
    public RecipeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View card = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recipe, parent, false);
        return new RecipeViewHolder(card);
    }

    @Override
    public void onBindViewHolder(@NonNull RecipeViewHolder holder, int position) {
        Recipe recipe = recipes.get(position);

        // Set UI values.
        holder.title.setText(recipe.getName());
        holder.description.setText(recipe.getDescription());
        holder.servings.setText("Servings: " + recipe.getServings());
        holder.tags.setText(formatTags(recipe));

        displayTags(holder.tagsContainer, recipe);

        // Set open recipe on click listener.
        holder.itemView.setOnClickListener(v -> listener.onOpenRecipe(recipe));

        // Set menu on click listener.
        holder.menu.setOnClickListener(v -> {
            // Create a context menu.
            PopupMenu popup = new PopupMenu(v.getContext(), v);
            popup.getMenuInflater().inflate(R.menu.recipe_item_menu, popup.getMenu());

            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();

                // Edit option.
                if (id == R.id.menu_edit) {
                    listener.onEditRecipe(recipe);
                    return true;
                // Delete option.
                } else if (id == R.id.menu_delete) {
                    listener.onDeleteRecipe(recipe);
                    return true;
                }
                return false;
            });

            // Render context menu.
            popup.show();
        });
    }

    private String formatTags(Recipe recipe) {
        if (recipe.getTagNames().isEmpty()) {
            return "Tags: None";
        }

        return "Tags: " + String.join(", ", recipe.getTagNames());
    }

    @Override
    public int getItemCount() { return recipes.size(); }

    protected void clearRecipes() {
        recipes.clear();
        notifyDataSetChanged();;
    }

    static class RecipeViewHolder extends RecyclerView.ViewHolder {
        final TextView title;
        final TextView description;
        final TextView servings;
        final ImageButton menu;
        final LinearLayout tagsContainer;

        RecipeViewHolder(@NonNull View recipeView) {
            super(recipeView);
            title = recipeView.findViewById(R.id.recipe_title);
            description = recipeView.findViewById(R.id.recipe_description);
            servings = recipeView.findViewById(R.id.recipe_servings);
            menu = recipeView.findViewById(R.id.recipe_menu);
            tagsContainer = recipeView.findViewById(R.id.recipe_tags_container);
        }
    }

    private void displayTags(LinearLayout container, Recipe recipe) {
        container.removeAllViews();

        if (recipe.getTagNames().isEmpty()) {
            TextView tv = new TextView(container.getContext());
            tv.setText("Tags: None");
            tv.setTextSize(14);
            container.addView(tv);
            return;
        }

        for (String tagName : recipe.getTagNames()) {
            TextView tv = new TextView(container.getContext());
            tv.setText(tagName);
            tv.setTextSize(12);
            tv.setPadding(24, 12, 24, 12);

            GradientDrawable chipBackground = (GradientDrawable)
                    ContextCompat.getDrawable(container.getContext(), R.drawable.tag_chip_background).mutate();
            chipBackground.setColor(ContextCompat.getColor(
                    container.getContext(),
                    TagColorMapper.getBackgroundColorRes(tagName)
            ));

            tv.setBackground(chipBackground);
            tv.setTextColor(ContextCompat.getColor(
                    container.getContext(),
                    TagColorMapper.getTextColorRes()
            ));

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 0, 12);
            tv.setLayoutParams(params);

            container.addView(tv);
        }
    }
}
