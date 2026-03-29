package com.example.forkstack.persistence.sql;

public class RecipeSQL {

    public static final String TABLE_NAME = "recipes";

    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    "id TEXT PRIMARY KEY," +
                    "user_id TEXT NOT NULL," +
                    "name TEXT NOT NULL," +
                    "description TEXT," +
                    "servings REAL," +
                    "calories INTEGER NOT NULL DEFAULT 0," +
                    "difficulty TEXT," +
                    "image_path TEXT," +
                    "created_at INTEGER NOT NULL," +
                    "updated_at INTEGER NOT NULL," +
                    "last_viewed_at INTEGER" +
                    ");";

    public static final String INSERT_RECIPE =
            "INSERT INTO " + TABLE_NAME +
                    " (id, user_id, name, description, servings, calories, difficulty, image_path, created_at, updated_at, last_viewed_at) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    public static final String GET_BY_ID =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE user_id = ? AND id = ?";

    public static final String GET_BY_USER =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE user_id = ?";

    public static final String UPDATE_RECIPE =
            "UPDATE " + TABLE_NAME +
                    " SET name = ?, description = ?, servings = ?, calories = ?, difficulty = ?, image_path = ?, updated_at = ?, last_viewed_at = ?" +
                    " WHERE id = ?";

    public static final String DELETE_RECIPE =
            "DELETE FROM " + TABLE_NAME +
                    " WHERE user_id = ? AND id = ?";

    public static String getSortedQuery(String column, boolean ascending) {
        return "SELECT * FROM " + TABLE_NAME +
                " WHERE user_id = ? ORDER BY " + column + (ascending ? " ASC" : " DESC");
    }
}