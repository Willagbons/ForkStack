package com.example.forkstack.persistence.sql;

public class InstructionStepSQL {

    public static final String TABLE_NAME = "instruction_steps";

    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    "id TEXT PRIMARY KEY," +
                    "recipe_id TEXT NOT NULL," +
                    "step_number INTEGER NOT NULL," +
                    "description TEXT NOT NULL," +
                    "seconds INTEGER, " +
                    "UNIQUE(recipe_id, step_number), " +
                    "FOREIGN KEY(recipe_id) REFERENCES recipes(id) ON DELETE CASCADE " +
                    ");";

    public static final String INSERT_STEP =
            "INSERT INTO " + TABLE_NAME +
                    " (id, recipe_id, step_number, description, seconds) VALUES (?, ?, ?, ?, ?)";

    public static final String GET_STEPS_BY_RECIPE =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE recipe_id = ? ORDER BY step_number";

    public static final String DELETE_STEPS_BY_RECIPE =
            "DELETE FROM " + TABLE_NAME +
                    " WHERE recipe_id = ?";
}