package com.example.forkstack.persistence.sqlite;

import android.database.Cursor;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

import com.example.forkstack.models.Recipe;
import com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.persistence.sql.RecipeSQL;

import java.util.ArrayList;
import java.util.List;

public class RecipeSQLite implements RecipePersistence {

    private final SupportSQLiteOpenHelper dbHelper;

    public RecipeSQLite(SupportSQLiteOpenHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    @Override
    public List<Recipe> getRecipesByUser(String userId) {

        SupportSQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                RecipeSQL.GET_BY_USER,
                new Object[]{userId}
        );

        List<Recipe> recipes = new ArrayList<>();

        while (cursor.moveToNext()) {
            recipes.add(mapRecipe(cursor));
        }

        cursor.close();
        return recipes;
    }

    @Override
    public Recipe insertRecipe(Recipe recipe) {

        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();

        db.execSQL(
                RecipeSQL.INSERT_RECIPE,
                new Object[]{
                        recipe.getId(),
                        recipe.getUserId(),
                        recipe.getName(),
                        recipe.getDescription(),
                        recipe.getImageResourceId(),
                        recipe.getServings(),
                        recipe.getTimestamps().getCreatedAt().toEpochSecond(java.time.ZoneOffset.UTC),
                        recipe.getTimestamps().getUpdatedAt().toEpochSecond(java.time.ZoneOffset.UTC),
                        null
                }
        );

        return recipe;
    }

    @Override
    public Recipe getRecipeById(String userId, String recipeId) {

        SupportSQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                RecipeSQL.GET_BY_ID,
                new Object[]{userId, recipeId}
        );

        Recipe recipe = null;

        if (cursor.moveToFirst()) {
            recipe = mapRecipe(cursor);
        }

        cursor.close();
        return recipe;
    }

    @Override
    public Recipe updateRecipe(Recipe recipe) {

        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();

        db.execSQL(
                RecipeSQL.UPDATE_RECIPE,
                new Object[]{
                        recipe.getName(),
                        recipe.getDescription(),
                        recipe.getImageResourceId(),
                        recipe.getServings(),
                        recipe.getTimestamps().getUpdatedAt().toEpochSecond(java.time.ZoneOffset.UTC),
                        recipe.getId()
                }
        );

        return recipe;
    }

    @Override
    public boolean deleteRecipe(String userId, String recipeId) {

        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();

        db.execSQL(
                RecipeSQL.DELETE_RECIPE,
                new Object[]{userId, recipeId}
        );

        return true;
    }

    private Recipe mapRecipe(Cursor cursor) {

        String id = cursor.getString(cursor.getColumnIndexOrThrow("id"));
        String userId = cursor.getString(cursor.getColumnIndexOrThrow("user_id"));
        String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
        String description = cursor.getString(cursor.getColumnIndexOrThrow("description"));
        double servings = cursor.getDouble(cursor.getColumnIndexOrThrow("servings"));

        Recipe recipe = new Recipe(userId, name, description, servings);

        return recipe;
    }
}