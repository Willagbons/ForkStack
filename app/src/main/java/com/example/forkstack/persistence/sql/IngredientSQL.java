package com.example.forkstack.persistence.sql;

public class IngredientSQL {

    public static final String TABLE_NAME = "ingredients";

    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    "recipe_id TEXT NOT NULL," +
                    "name TEXT NOT NULL," +
                    "quantity REAL NOT NULL," +
                    "unit TEXT," +
                    "PRIMARY KEY(recipe_id, name)" +
                    "FOREIGN KEY(recipe_id) REFERENCES recipes(id) ON DELETE CASCADE" +
                    ");";

    public static final String INSERT_INGREDIENT =
            "INSERT INTO " + TABLE_NAME +
                    " (recipe_id, name, quantity, unit) VALUES (?, ?, ?, ?)";

    public static final String GET_BY_RECIPE =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE recipe_id = ?";

    public static final String DELETE_BY_RECIPE =
            "DELETE FROM " + TABLE_NAME +
                    " WHERE recipe_id = ?";
}