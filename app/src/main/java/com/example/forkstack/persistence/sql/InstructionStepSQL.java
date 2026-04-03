package com.example.forkstack.persistence.sql;

public class InstructionStepSQL {

    public static final String TABLE_NAME = "instruction_steps";

    //column names
    public static final String ID = "id";
    public static final String RECIPE_ID = "recipe_id";
    public static final String STEP_NUMBER = "step_number";
    public static final String DESCRIPTION = "description";
    public static final String SECONDS = "seconds";


    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    ID + " TEXT PRIMARY KEY, " +
                    RECIPE_ID + " TEXT NOT NULL, " +
                    STEP_NUMBER + " INTEGER NOT NULL, " +
                    DESCRIPTION + " TEXT NOT NULL, " +
                    SECONDS + " INTEGER, " +
                    "UNIQUE(" + RECIPE_ID + ", " + STEP_NUMBER + "), " +
                    "FOREIGN KEY(" + RECIPE_ID + ") REFERENCES " +
                    RecipeSQL.TABLE_NAME + "(" + RecipeSQL.ID + ") ON DELETE CASCADE " +
                    ");";


    public static final String INSERT_STEP =
            "INSERT INTO " + TABLE_NAME +
                    " (" + ID + ", " + RECIPE_ID + ", " + STEP_NUMBER + ", " + DESCRIPTION + ", " + SECONDS + ") " +
                    "VALUES (?, ?, ?, ?, ?)";


    public static final String GET_STEPS_BY_RECIPE =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE " + RECIPE_ID + " = ? " +
                    "ORDER BY " + STEP_NUMBER;


    public static final String DELETE_STEPS_BY_RECIPE =
            "DELETE FROM " + TABLE_NAME +
                    " WHERE " + RECIPE_ID + " = ?";
}