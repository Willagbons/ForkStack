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
                    "created_at INTEGER NOT NULL," +
                    "updated_at INTEGER NOT NULL," +
                    "last_viewed_at INTEGER" +
                    ");";

    public static final String INSERT_RECIPE =
            "INSERT INTO " + TABLE_NAME +
                    " (id, user_id, name, description, servings, created_at, updated_at, last_viewed_at) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    public static final String GET_BY_ID =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE user_id = ? AND id = ?";

    public static final String GET_BY_USER =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE user_id = ?";

    public static final String UPDATE_RECIPE =
            "UPDATE " + TABLE_NAME +
                    " SET name = ?, description = ?, servings = ?, updated_at = ?" +
                    " WHERE id = ?";

    public static final String DELETE_RECIPE =
            "DELETE FROM " + TABLE_NAME +
                    " WHERE user_id = ? AND id = ?";

    public static final String GET_BY_USER_AND_TAG =
            "SELECT r.* FROM recipes r " +
                    "JOIN recipe_tags rt ON r.id = rt.recipe_id " +
                    "WHERE r.user_id = ? AND rt.tag_name = ?";
}