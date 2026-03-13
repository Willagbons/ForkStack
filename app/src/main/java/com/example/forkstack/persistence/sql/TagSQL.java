package com.example.forkstack.persistence.sql;

public class TagSQL {

    public static final String CREATE_TAG_TABLE =
            "CREATE TABLE tags (" +
                    "name TEXT PRIMARY KEY" +
                    ");";

    public static final String CREATE_RECIPE_TAG_TABLE =
            "CREATE TABLE recipe_tags (" +
                    "recipe_id TEXT NOT NULL," +
                    "tag_name TEXT NOT NULL," +
                    "PRIMARY KEY(recipe_id, tag_name)," +
                    "FOREIGN KEY(recipe_id) REFERENCES recipes(id) ON DELETE CASCADE," +
                    "FOREIGN KEY(tag_name) REFERENCES tags(name) ON DELETE CASCADE" +
                    ");";

    public static final String INSERT_TAG =
            "INSERT OR IGNORE INTO tags (name) VALUES (?)";

    public static final String INSERT_RECIPE_TAG =
            "INSERT INTO recipe_tags (recipe_id, tag_name) VALUES (?, ?)";

    public static final String GET_ALL_TAGS =
            "SELECT * FROM tags";

    public static final String GET_TAGS_FOR_RECIPE =
            "SELECT tag_name FROM recipe_tags WHERE recipe_id = ?";

    public static final String GET_RECIPES_BY_TAG =
            "SELECT r.* FROM recipes r " +
                    "JOIN recipe_tags rt ON r.id = rt.recipe_id " +
                    "WHERE r.user_id = ? AND rt.tag_name = ?";
}
