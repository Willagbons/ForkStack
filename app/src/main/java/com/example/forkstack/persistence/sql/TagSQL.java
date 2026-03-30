package com.example.forkstack.persistence.sql;

public class TagSQL {

    //table name:
    public static final String TAGS_TABLE = "tags";
    public static final String RECIPE_TAGS_TABLE = "recipe_tags";

    //column names:
    public static final String NAME = "name";
    public static final String RECIPE_ID = "recipe_id";
    public static final String TAG_NAME = "tag_name";


    public static final String CREATE_TAG_TABLE =
            "CREATE TABLE " + TAGS_TABLE + " (" +
                    NAME + " TEXT PRIMARY KEY" +
                    ");";


    public static final String CREATE_RECIPE_TAG_TABLE =
            "CREATE TABLE " + RECIPE_TAGS_TABLE + " (" +
                    RECIPE_ID + " TEXT NOT NULL, " +
                    TAG_NAME + " TEXT NOT NULL, " +
                    "PRIMARY KEY(" + RECIPE_ID + ", " + TAG_NAME + "), " +
                    "FOREIGN KEY(" + RECIPE_ID + ") REFERENCES " +
                    RecipeSQL.TABLE_NAME + "(" + RecipeSQL.ID + ") ON DELETE CASCADE, " +
                    "FOREIGN KEY(" + TAG_NAME + ") REFERENCES " +
                    TAGS_TABLE + "(" + NAME + ") ON DELETE CASCADE" +
                    ");";


    public static final String INSERT_TAG =
            "INSERT OR IGNORE INTO " + TAGS_TABLE +
                    " (" + NAME + ") VALUES (?)";


    public static final String INSERT_RECIPE_TAG =
            "INSERT INTO " + RECIPE_TAGS_TABLE +
                    " (" + RECIPE_ID + ", " + TAG_NAME + ") VALUES (?, ?)";


    public static final String GET_ALL_TAGS =
            "SELECT * FROM " + TAGS_TABLE;


    public static final String GET_TAGS_FOR_RECIPE =
            "SELECT " + TAG_NAME +
                    " FROM " + RECIPE_TAGS_TABLE +
                    " WHERE " + RECIPE_ID + " = ?";


    public static final String GET_RECIPES_BY_TAG =
            "SELECT r.* FROM " + RecipeSQL.TABLE_NAME + " r " +
                    "JOIN " + RECIPE_TAGS_TABLE + " rt ON r." + RecipeSQL.ID + " = rt." + RECIPE_ID + " " +
                    "WHERE r." + RecipeSQL.USER_ID + " = ? AND rt." + TAG_NAME + " = ?";

    public static final String DELETE_RECIPE_TAGS =
            "DELETE FROM " + RECIPE_TAGS_TABLE +
                    " WHERE " + RECIPE_ID + " = ?";
}

