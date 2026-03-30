package com.example.forkstack.persistence.sqlite;

import android.database.Cursor;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.Unit;
import com.example.forkstack.persistence.IngredientPersistence;
import com.example.forkstack.persistence.sql.IngredientSQL;

import java.util.ArrayList;
import java.util.List;

public class IngredientSQLite implements IngredientPersistence {
    private final SupportSQLiteOpenHelper dbHelper;
    public IngredientSQLite(SupportSQLiteOpenHelper dbHelper) {
        this.dbHelper = dbHelper;
    }


    //loops through and gets a list of Ingredients associated with a recipe
    @Override
    public List<Ingredient> getIngredientsForRecipe(String recipeId) {
        SupportSQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(IngredientSQL.GET_BY_RECIPE,
                new Object[]{recipeId}
        );

        List<Ingredient> ingredients = new ArrayList<>();
        while(cursor.moveToNext()) {
            String name = cursor.getString(
                    cursor.getColumnIndexOrThrow(IngredientSQL.NAME)
            );

            double quantity = cursor.getDouble(
                    cursor.getColumnIndexOrThrow(IngredientSQL.QUANTITY)
            );

            String unitString = cursor.getString(
                    cursor.getColumnIndexOrThrow(IngredientSQL.UNIT)
            );

            //converts unit if not null
            Unit unit = null;
            if (unitString != null) {
                unit = Unit.valueOf(unitString);
            }

            ingredients.add(new Ingredient(name, quantity, unit));
        }

        cursor.close();
        return ingredients;
    }

    //inserts ingredients.
    @Override
    public void insertIngredient(String recipeId, Ingredient ingredient) {
        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();
        db.execSQL(IngredientSQL.INSERT_INGREDIENT,
                new Object[]{
                        recipeId,
                        ingredient.getName(),
                        ingredient.getQuantity(),
                        ingredient.getUnit() == null ? null : ingredient.getUnit().name()
                }
        );
    }

    @Override
    public void deleteIngredientsForRecipe(String recipeId) {
        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();
        db.execSQL(
                IngredientSQL.DELETE_BY_RECIPE,
                new Object[]{recipeId}
        );
    }
}