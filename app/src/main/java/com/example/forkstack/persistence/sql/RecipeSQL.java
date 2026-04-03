package com.example.forkstack.persistence.sql;

import com.example.forkstack.persistence.sqlite.RecipeSortType;

public class RecipeSQL {

    public static final String TABLE_NAME = "recipes";


    //column constants:
    public static final String ID = "id";
    public static final String USER_ID = "user_id";
    public static final String NAME = "name";
    public static final String DESCRIPTION = "description";
    public static final String SERVINGS = "servings";
    public static final String CALORIES = "calories";
    public static final String IMAGE_PATH = "image_path";
    public static final String CREATED_AT = "created_at";
    public static final String UPDATED_AT = "updated_at";
    public static final String LAST_VIEWED_AT = "last_viewed_at";
    public static final String DIFFICULTY = "difficulty";

    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    ID + " TEXT PRIMARY KEY, " +
                    USER_ID + " TEXT NOT NULL, " +
                    NAME + " TEXT NOT NULL, " +
                    DESCRIPTION + " TEXT, " +
                    SERVINGS + " REAL, " +
                    CALORIES + " INTEGER NOT NULL DEFAULT 0, " +
                    DIFFICULTY + " TEXT, " +
                    IMAGE_PATH + " TEXT, " +
                    CREATED_AT + " INTEGER NOT NULL, " +
                    UPDATED_AT + " INTEGER NOT NULL, " +
                    LAST_VIEWED_AT + " INTEGER" +
                    ");";

    public static final String INSERT_RECIPE =
            "INSERT INTO " + TABLE_NAME + " (" +
                    ID + ", " +
                    USER_ID + ", " +
                    NAME + ", " +
                    DESCRIPTION + ", " +
                    SERVINGS + ", " +
                    CALORIES + ", " +
                    DIFFICULTY + ", " +
                    IMAGE_PATH + ", " +
                    CREATED_AT + ", " +
                    UPDATED_AT + ", " +
                    LAST_VIEWED_AT +
                    ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    public static final String GET_BY_ID =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE " + USER_ID + " = ? AND " + ID + " = ?";
    public static final String GET_BY_USER =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE " + USER_ID + " = ?";

    public static final String UPDATE_RECIPE =
            "UPDATE " + TABLE_NAME +
                    " SET " +
                    NAME + " = ?, " +
                    DESCRIPTION + " = ?, " +
                    SERVINGS + " = ?, " +
                    CALORIES + " = ?, " +
                    DIFFICULTY + " = ?, " +
                    IMAGE_PATH + " = ?, " +
                    UPDATED_AT + " = ?, " +
                    LAST_VIEWED_AT + " = ? " +
                    "WHERE " + ID + " = ?";

    public static final String DELETE_RECIPE =
            "DELETE FROM " + TABLE_NAME +
                    " WHERE " + USER_ID + " = ? AND " + ID + " = ?";



    public static String getRecipesQuery(boolean hasTagFilter, boolean hasDifficultyFilter, int tagCount, RecipeSortType sortOption) {
        StringBuilder query = new StringBuilder("SELECT DISTINCT r.* FROM " + TABLE_NAME + " r");

        if (hasTagFilter) {
            query.append(" JOIN ").append(TagSQL.RECIPE_TAGS_TABLE).append(" rt ")
                    .append("ON r.").append(ID).append(" = rt.").append(TagSQL.RECIPE_ID);
        }

        query.append(" WHERE r.").append(USER_ID).append(" = ?");

        if (hasDifficultyFilter) {
            query.append(" AND r.").append(DIFFICULTY).append(" = ?");
        }

        if (hasTagFilter) {
            query.append(" AND rt.").append(TagSQL.TAG_NAME).append(" IN (");
            for (int i = 0; i < tagCount; i++) {
                query.append("?");
                if (i < tagCount - 1) {
                    query.append(",");
                }
            }
            query.append(")");
        }

        return query.append(" ORDER BY ").append(getOrderBy(sortOption)).toString();
    }

    public static String getOrderBy(RecipeSortType sortOption) {
        switch (sortOption) {
            case CREATED_ASC:
                return CREATED_AT + " ASC";
            case CREATED_DESC:
                return CREATED_AT + " DESC";
            case VIEWED_ASC:
                return LAST_VIEWED_AT + " ASC";
            case VIEWED_DESC:
                return LAST_VIEWED_AT + " DESC";
            case CALORIES_ASC:
                return CALORIES + " ASC";
            case CALORIES_DESC:
                return CALORIES + " DESC";
            default:
                return CREATED_AT + " DESC";
        }
    }

    public static String getSearchQuery() {
        return "SELECT DISTINCT * FROM " + TABLE_NAME + " WHERE "
                + USER_ID + " = ? AND (LOWER(" + NAME + ") LIKE LOWER(?) OR LOWER("
                + DESCRIPTION + ") LIKE LOWER(?))";
    }
}