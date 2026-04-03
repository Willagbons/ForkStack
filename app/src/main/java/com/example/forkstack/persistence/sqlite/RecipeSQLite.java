package com.example.forkstack.persistence.sqlite;

import android.database.Cursor;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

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
        db.beginTransaction();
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
                            recipe.getImagePath(),
                            recipe.getTimestamps().getCreatedAt().toEpochSecond(java.time.ZoneOffset.UTC),
                            recipe.getTimestamps().getUpdatedAt().toEpochSecond(java.time.ZoneOffset.UTC),
                            null
                    }
            );

            replaceIngredients(recipe.getId(), recipe.getIngredients());
            replaceSteps(recipe.getId(), recipe.getSteps());
            replaceTags(recipe.getId(), recipe.getTagNames());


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
                            recipe.getImagePath(),
                            recipe.getTimestamps().getUpdatedAt().toEpochSecond(java.time.ZoneOffset.UTC),
                            recipe.getTimestamps().getLastViewedAt() == null ? null : recipe.getTimestamps().getLastViewedAt().toEpochSecond(java.time.ZoneOffset.UTC),
                            recipe.getId()
                    }
            );

            replaceIngredients(recipe.getId(), recipe.getIngredients());
            replaceSteps(recipe.getId(), recipe.getSteps());
            replaceTags(recipe.getId(), recipe.getTagNames());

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

        String id = cursor.getString(cursor.getColumnIndexOrThrow(RecipeSQL.ID));
        String userId = cursor.getString(cursor.getColumnIndexOrThrow(RecipeSQL.USER_ID));
        String name = cursor.getString(cursor.getColumnIndexOrThrow(RecipeSQL.NAME));
        String description = cursor.getString(cursor.getColumnIndexOrThrow(RecipeSQL.DESCRIPTION));
        double servings = cursor.getDouble(cursor.getColumnIndexOrThrow(RecipeSQL.SERVINGS));
        int calories = cursor.getInt(cursor.getColumnIndexOrThrow(RecipeSQL.CALORIES));
        int imageIndex = cursor.getColumnIndexOrThrow(RecipeSQL.IMAGE_PATH);
        String imagePath = cursor.isNull(imageIndex) ? null : cursor.getString(imageIndex);

        long createdAt = cursor.getLong(cursor.getColumnIndexOrThrow(RecipeSQL.CREATED_AT));
        long updatedAt = cursor.getLong(cursor.getColumnIndexOrThrow(RecipeSQL.UPDATED_AT));

        int viewedIndex = cursor.getColumnIndexOrThrow(RecipeSQL.LAST_VIEWED_AT);
        Long lastViewed = cursor.isNull(viewedIndex) ? null : cursor.getLong(viewedIndex);

        int difficultyIndex = cursor.getColumnIndexOrThrow(RecipeSQL.DIFFICULTY);
        Difficulty difficulty = cursor.isNull(difficultyIndex)
                ? null
                : Difficulty.valueOf(cursor.getString(difficultyIndex));

        //new time stamp object
        Timestamps timestamps = new Timestamps(createdAt, updatedAt, lastViewed);

        //new recipe object with the timestamps
        Recipe recipe = new Recipe(id, new RecipeRequest(userId, name, description, servings, calories), difficulty, timestamps);
        recipe.setImagePath(imagePath);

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
            tags.add(cursor.getString(cursor.getColumnIndexOrThrow(TagSQL.TAG_NAME)));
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
    public List<Recipe> getRecipes(String userId, Set<String> tags, Difficulty difficulty, RecipeSortType sortOption) {
        SupportSQLiteDatabase db = dbHelper.getReadableDatabase();

        boolean hasTag = tags != null && !tags.isEmpty();
        boolean hasDifficulty = difficulty != null;
        int tagCount = hasTag ? tags.size() : 0;

        String query = RecipeSQL.getRecipesQuery(hasTag, hasDifficulty, tagCount, sortOption);

        List<Object> argsList = new ArrayList<>();
        argsList.add(userId);

        if (hasDifficulty) {
            argsList.add(difficulty.name());
        }

        if (hasTag) {
            argsList.addAll(tags);
        }

        Cursor cursor = db.query(query, argsList.toArray());
        List<Recipe> recipes = new ArrayList<>();

        try {
            while (cursor.moveToNext()) {
                recipes.add(mapRecipe(cursor));
            }
        } finally {
            cursor.close();
        }

        return recipes;
    }

    private void replaceIngredients(String recipeId, List<Ingredient> ingredients) {
        ingredientRepo.deleteIngredientsForRecipe(recipeId);

        for (Ingredient ingredient : ingredients) {
            ingredientRepo.insertIngredient(recipeId, ingredient);
        }
    }

    private void replaceSteps(String recipeId, List<InstructionStep> steps) {
        stepRepo.deleteStepsForRecipe(recipeId);

        int stepNumber = 1;
        for (InstructionStep step : steps) {
            stepRepo.insertStep(recipeId, stepNumber, step);
            stepNumber++;
        }
    }

    private void replaceTags(String recipeId, Set<String> tags) {
        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();

        db.execSQL(TagSQL.DELETE_RECIPE_TAGS, new Object[]{recipeId});

        insertTags(recipeId, tags);
    }

    @Override
    public List<Recipe> searchRecipes(String userId, String query) {
        SupportSQLiteDatabase db = dbHelper.getReadableDatabase();

        String sql = RecipeSQL.getSearchQuery();

        String likeQuery = "%" + query + "%";

        Cursor cursor = db.query(sql, new Object[]{userId, likeQuery, likeQuery});

        List<Recipe> recipes = new ArrayList<>();
        while (cursor.moveToNext()) {
            recipes.add(mapRecipe(cursor));
        }

        cursor.close();
        return recipes;
    }



}