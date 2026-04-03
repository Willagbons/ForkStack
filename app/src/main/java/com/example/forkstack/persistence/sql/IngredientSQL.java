package com.example.forkstack.persistence.sql;

public class IngredientSQL {

    public static final String TABLE_NAME = "ingredients";

    //column names
    public static final String RECIPE_ID = "recipe_id";
    public static final String NAME = "name";
    public static final String QUANTITY = "quantity";
    public static final String UNIT = "unit";


    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    RECIPE_ID + " TEXT NOT NULL, " +
                    NAME + " TEXT NOT NULL, " +
                    QUANTITY + " REAL NOT NULL, " +
                    UNIT + " TEXT, " +
                    "PRIMARY KEY(" + RECIPE_ID + ", " + NAME + "), " +   // ✅ comma fixed here
                    "FOREIGN KEY(" + RECIPE_ID + ") REFERENCES " +
                    RecipeSQL.TABLE_NAME + "(" + RecipeSQL.ID + ") ON DELETE CASCADE" +
                    ");";


    public static final String INSERT_INGREDIENT =
            "INSERT INTO " + TABLE_NAME +
                    " (" + RECIPE_ID + ", " + NAME + ", " + QUANTITY + ", " + UNIT + ") " +
                    "VALUES (?, ?, ?, ?)";


    public static final String GET_BY_RECIPE =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE " + RECIPE_ID + " = ?";


    public static final String DELETE_BY_RECIPE =
            "DELETE FROM " + TABLE_NAME +
                    " WHERE " + RECIPE_ID + " = ?";
}