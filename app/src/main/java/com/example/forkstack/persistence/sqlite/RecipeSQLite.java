package com.example.forkstack.persistence.sqlite;

import android.database.Cursor;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

import com.example.forkstack.business.constants.RecipeSortOption;
import com.example.forkstack.models.Difficulty;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.Timestamps;
import com.example.forkstack.models.dtos.RecipeRequest;
import com.example.forkstack.persistence.IngredientPersistence;
import com.example.forkstack.persistence.InstructionStepPersistence;
import com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.persistence.sql.RecipeSQL;
import com.example.forkstack.persistence.sql.TagSQL;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RecipeSQLite implements RecipePersistence {


    private final SupportSQLiteOpenHelper dbHelper;
    private final IngredientPersistence ingredientRepo;
    private final InstructionStepPersistence stepRepo;

    public RecipeSQLite(SupportSQLiteOpenHelper dbHelper, IngredientPersistence ingredientRepo,
                        InstructionStepPersistence stepRepo) {
        this.dbHelper = dbHelper;
        this.ingredientRepo = ingredientRepo;
        this.stepRepo = stepRepo;
    }


    /**
     * retrevies every recipe associated with a given userID.
     * @param userId the target user's ID.
     * @return list of every recipe connected to a userID
     */
    @Override
    public List<Recipe> getRecipesByUser(String userId) {
        SupportSQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(RecipeSQL.GET_BY_USER, new Object[]{userId});

        List<Recipe> recipes = new ArrayList<>();
        while (cursor.moveToNext()) {
            recipes.add(mapRecipe(cursor));
        }

        cursor.close();
        return recipes;
    }


    /**
     * inserts a recipe into the database, along with all of it's associated steps and ingredient
     * and timestamp objects into the database. using transactions to ensure partial insertions
     * don't occur.
     * @param recipe recipe object to be added to database
     * @return recipe that was just inserted
     */
    @Override
    public Recipe insertRecipe(Recipe recipe) {

        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();
        db.beginTransaction();//transaciton to ensure everything is inserted correctly.
        try {
            db.execSQL(RecipeSQL.INSERT_RECIPE,
                    new Object[]{
                            recipe.getId(),
                            recipe.getUserId(),
                            recipe.getName(),
                            recipe.getDescription(),
                            recipe.getServings(),
                            recipe.getCalories(),
                            recipe.getDifficulty() != null ? recipe.getDifficulty().name() : null,
                            recipe.getTimestamps().getCreatedAt().toEpochSecond(java.time.ZoneOffset.UTC),
                            recipe.getTimestamps().getUpdatedAt().toEpochSecond(java.time.ZoneOffset.UTC),
                            null
                    }
            );

            // Insert ingredient of recipe.
            for (Ingredient ingredient : recipe.getIngredients()) {
                ingredientRepo.insertIngredient(recipe.getId(), ingredient);
            }

            // Insert steps of recipe.
            int stepNumber = 1;

            for (InstructionStep step : recipe.getSteps()) {
                stepRepo.insertStep(recipe.getId(), stepNumber, step);
                stepNumber++;
            }

            // Insert tags into recipe.
            insertTags(recipe.getId(), recipe.getTagNames());

            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }

        return recipe;
    }


    /**
     * finds a recipe with the ID and UserID of a given recipe
     * @param userId users ID for target recipe
     * @param recipeId recipe's primary key.
     * @return returns result of the queried recipe.
     */
    @Override
    public Recipe getRecipeById(String userId, String recipeId) {
        SupportSQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(RecipeSQL.GET_BY_ID,
                new Object[]{userId, recipeId}
        );

        Recipe recipe = null;

        if (cursor.moveToFirst()) {
            recipe = mapRecipe(cursor);
        }

        cursor.close();
        return recipe;
    }


    /**
     * updates a recipe in the database including every nested object contained in the recipe (
     * ingredients, steps and time stamps) utilizing a transaction ensuring no partial insertions occur.
     * @param recipe recipe you want to get updated.
     * @return the recipe object you just updated the database with.
     */
    @Override
    public Recipe updateRecipe(Recipe recipe) {
        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();
        db.beginTransaction();
        try {
            db.execSQL(RecipeSQL.UPDATE_RECIPE,
                    new Object[]{
                            recipe.getName(),
                            recipe.getDescription(),
                            recipe.getServings(),
                            recipe.getCalories(),
                            recipe.getDifficulty() != null ? recipe.getDifficulty().name() : null,
                            recipe.getTimestamps().getUpdatedAt().toEpochSecond(java.time.ZoneOffset.UTC),
                            recipe.getTimestamps().getLastViewedAt() == null ? null : recipe.getTimestamps().getLastViewedAt().toEpochSecond(java.time.ZoneOffset.UTC),
                            recipe.getId()
                    }
            );
            // Update ingredients.
            ingredientRepo.deleteIngredientsForRecipe(recipe.getId());
            for (Ingredient ingredient : recipe.getIngredients()) {
                ingredientRepo.insertIngredient(recipe.getId(), ingredient);
            }

            // Update steps.
            stepRepo.deleteStepsForRecipe(recipe.getId());
            int stepNumber = 1;
            for (InstructionStep step : recipe.getSteps()) {
                stepRepo.insertStep(recipe.getId(), stepNumber, step);
                stepNumber++;
            }

            // remove old tag mappings
            db.execSQL(
                    "DELETE FROM recipe_tags WHERE recipe_id = ?",
                    new Object[]{recipe.getId()}
            );

            // reinsert current tags
            insertTags(recipe.getId(), recipe.getTagNames());
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
        return recipe;
    }



    @Override
    public boolean deleteRecipe(String userId, String recipeId) {
        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();
        db.execSQL(RecipeSQL.DELETE_RECIPE,
                new Object[]{userId, recipeId}
        );
        return true;
    }


    /**
     * maps a recipe and its corresponding components from the database to an actual recipe objecct.
     * @param cursor cursor object to map a recipe from the database into a recipe object
     * @return recipe that was retrieved from the database
     */
    private Recipe mapRecipe(Cursor cursor) {

        String id = cursor.getString(cursor.getColumnIndexOrThrow("id"));
        String userId = cursor.getString(cursor.getColumnIndexOrThrow("user_id"));
        String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
        String description = cursor.getString(cursor.getColumnIndexOrThrow("description"));
        double servings = cursor.getDouble(cursor.getColumnIndexOrThrow("servings"));
        int calories = cursor.getInt(cursor.getColumnIndexOrThrow("calories"));

        long createdAt = cursor.getLong(cursor.getColumnIndexOrThrow("created_at"));
        long updatedAt = cursor.getLong(cursor.getColumnIndexOrThrow("updated_at"));

        int viewedIndex = cursor.getColumnIndexOrThrow("last_viewed_at");
        Long lastViewed = cursor.isNull(viewedIndex) ? null : cursor.getLong(viewedIndex);

        int difficultyIndex = cursor.getColumnIndexOrThrow("difficulty");
        Difficulty difficulty = cursor.isNull(difficultyIndex)
                ? null
                : Difficulty.valueOf(cursor.getString(difficultyIndex));

        //new time stamp object
        Timestamps timestamps = new Timestamps(createdAt, updatedAt, lastViewed);

        //new recipe object with the timestamps
        Recipe recipe = new Recipe(id, new RecipeRequest(userId, name, description, servings, calories), difficulty, null, timestamps);

        // load ingredients for this recipe.
        List<Ingredient> ingredients = ingredientRepo.getIngredientsForRecipe(id);
        ingredients.forEach(recipe::addIngredient);

        // Load steps for this recipe.
        List<InstructionStep> steps = stepRepo.getStepsForRecipe(id);
        steps.forEach(recipe::addStep);

        recipe.setTagNames(new HashSet<>(getTagsForRecipe(id)));//sets the tags for that recipe.
        return recipe;
    }



    //helper method to insert tags into a recipe.
    private void insertTags(String recipeId, Set<String> tags) {
        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();
        for (String tag : tags) {
            db.execSQL(TagSQL.INSERT_TAG, new Object[]{tag});
            db.execSQL(TagSQL.INSERT_RECIPE_TAG,
                    new Object[]{recipeId, tag}
            );
        }
    }

    //helper method to loop through and retrieve tags from a recipe.
    private List<String> getTagsForRecipe(String recipeId) {
        SupportSQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(TagSQL.GET_TAGS_FOR_RECIPE,
                new Object[]{recipeId}
        );

        List<String> tags = new ArrayList<>();
        while (cursor.moveToNext()) {
            tags.add(cursor.getString(cursor.getColumnIndexOrThrow("tag_name")));
        }

        cursor.close();
        return tags;
    }

    /**
     * gets a list of recipes, based upon a sort order and selected tag filters.
     * @param userId user id of the target user
     * @param tagFilter applied filter to look at
     * @param sortOption option selected on which sort ordering.
     * @return list of recipes given the specifications on order and tags.
     */
    @Override
    public List<Recipe> getRecipes(String userId, String tagFilter, RecipeSortOption sortOption) {
        SupportSQLiteDatabase db = dbHelper.getReadableDatabase();
        String orderBy = getOrderBy(sortOption);
        String query;
        Object[] args;

        if (tagFilter == null) {
            query = "SELECT * FROM recipes WHERE user_id = ? ORDER BY " + orderBy;
            args = new Object[]{userId};
        } else {
            query = "SELECT r.* FROM recipes r " +
                    "JOIN recipe_tags rt ON r.id = rt.recipe_id " +
                    "WHERE r.user_id = ? AND rt.tag_name = ? " +
                    "ORDER BY " + orderBy;
            args = new Object[]{userId, tagFilter};
        }

        Cursor cursor = db.query(query, args);
        List<Recipe> recipes = new ArrayList<>();
        while (cursor.moveToNext()) {
            recipes.add(mapRecipe(cursor));
        }

        cursor.close();
        return recipes;
    }


    //helper method to get a string for querying based upon enumeration.
    private String getOrderBy(RecipeSortOption sortOption) {
        switch (sortOption) {
            case CREATED_ASC:
                return "created_at ASC";
            case CREATED_DESC:
                return "created_at DESC";
            case VIEWED_ASC:
                return "last_viewed_at ASC";
            case VIEWED_DESC:
                return "last_viewed_at DESC";
            case CALORIES_ASC:
                return "calories ASC";
            case CALORIES_DESC:
                return "calories DESC";
            default:
                return "created_at DESC";
        }
    }
}