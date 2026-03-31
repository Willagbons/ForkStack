package com.example.forkstack.presentation;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.forkstack.R;
import com.example.forkstack.business.services.RecipeFormatter;
import com.example.forkstack.models.Difficulty;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.presentation.constants.UIMessages;
import com.google.android.flexbox.FlexboxLayout;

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

        /**
         *  Duplicate a recipe.
         * @param recipe to duplicate
         */
        void onDuplicateRecipe(Recipe recipe);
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

    @NonNull
    @Override
    public RecipeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View card = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recipe, parent, false);
        return new RecipeViewHolder(card);
    }

    @Override
    public void onBindViewHolder(@NonNull RecipeViewHolder holder, int position) {
        Recipe recipe = recipes.get(position);
        Difficulty difficulty = recipe.getDifficulty();

        // Set UI values.
        holder.title.setText(recipe.getName());
        holder.description.setText(recipe.getDescription());

        if (difficulty != null) {
            holder.difficulty.setText(difficulty.name());
            holder.difficulty.setTextColor(
                    ContextCompat.getColor(holder.itemView.getContext(),
                            DifficultyColorMapper.getTextColorRes(difficulty))
            );
            holder.difficultyBadge.getBackground().setTint(
                    ContextCompat.getColor(holder.itemView.getContext(),
                            DifficultyColorMapper.getBgColorRes(difficulty))
            );
        } else {
            holder.difficulty.setText(UIMessages.DIFFICULTY_UNKNOWN);
        }

        holder.servings.setText(RecipeFormatter.formatQuantity(recipe.getServings()) + UIMessages.SERVINGS_SUFFIX);
        holder.calories.setText(recipe.getCalories() + UIMessages.CALORIES_SUFFIX);

        if (recipe.getImagePath() != null) {
            holder.recipeImage.setImageURI(Uri.parse(recipe.getImagePath()));
        } else {
            holder.recipeImage.setImageResource(R.drawable.placeholder);
        }

        TagChipHelper.renderTags(holder.tagsContainer, recipe.getTagNames());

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
                //Duplicate option.
                } else if (id == R.id.menu_duplicate) {
                    listener.onDuplicateRecipe(recipe);
                }
                return false;
            });

            // Render context menu.
            popup.show();
        });
    }


    @Override
    public int getItemCount() { return recipes.size(); }

    protected void clearRecipes() {
        recipes.clear();
        notifyDataSetChanged();
    }

    static class RecipeViewHolder extends RecyclerView.ViewHolder {
        final ImageView recipeImage;
        final TextView title;
        final TextView description;
        final View difficultyBadge;
        final TextView difficulty;
        final TextView servings;
        final TextView calories;
        final ImageButton menu;
        final FlexboxLayout tagsContainer;

        RecipeViewHolder(@NonNull View recipeView) {
            super(recipeView);
            recipeImage = recipeView.findViewById(R.id.recipe_image);
            title = recipeView.findViewById(R.id.recipe_title);
            description = recipeView.findViewById(R.id.recipe_description);
            difficultyBadge = recipeView.findViewById(R.id.recipe_difficulty_badge);
            difficulty = recipeView.findViewById(R.id.recipe_difficulty);
            servings = recipeView.findViewById(R.id.recipe_servings);
            calories = recipeView.findViewById(R.id.recipe_calories);
            menu = recipeView.findViewById(R.id.recipe_menu);
            tagsContainer = recipeView.findViewById(R.id.recipe_tags_container);
        }
    }


}
