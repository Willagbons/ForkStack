package com.example.forkstack.application;

import com.example.forkstack.R;
import com.example.forkstack.business.services.CookTimeEstimator;
import com.example.forkstack.business.services.RecipeManager;
import com.example.forkstack.business.services.RecipeManagerImpl;
import com.example.forkstack.business.services.RecipeScaler;
import com.example.forkstack.business.services.TagManager;
import com.example.forkstack.business.services.TagManagerImpl;
import com.example.forkstack.business.services.UserService;
import com.example.forkstack.business.services.UserServiceImpl;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.business.validation.TagValidator;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.Unit;
import com.example.forkstack.models.dtos.RecipeRequest;
import com.example.forkstack.persistence.IngredientPersistence;
import com.example.forkstack.persistence.InstructionStepPersistence;
import com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.persistence.TagPersistence;
import com.example.forkstack.persistence.UserPersistence;
import com.example.forkstack.persistence.fake.RecipePersistenceStub;
import com.example.forkstack.persistence.fake.TagPersistenceStub;
import com.example.forkstack.persistence.fake.UserPersistenceStub;
import com.example.forkstack.persistence.sqlite.IngredientSQLite;
import com.example.forkstack.persistence.sqlite.InstructionStepSQLite;
import com.example.forkstack.persistence.sqlite.RecipeSQLite;
import com.example.forkstack.persistence.sqlite.TagSQLite;
import com.example.forkstack.persistence.sqlite.UserSQLite;

import java.util.List;

/**
 * Makes sure each screen uses the same instance of the core objects.
 * Keeps a single RecipePersistenceStub instance shared across activities.
 */
public class AppServices {
    private static UserService userService;
    private static UserValidator userValidator;
    private static UserPersistence userPersistence;
    private static RecipeManager recipeManager;
    private static RecipeValidator recipeValidator;
    private static RecipePersistence recipePersistence;
    private static RecipeScaler recipeScaler;
    private static TagManager tagManager;
    private static TagValidator tagValidator;
    private static TagPersistence tagPersistence;
    private static CookTimeEstimator cookTimeEstimator;

    private static final boolean USE_STUBS = false;

    public static UserPersistence getUserPersistence() {
        if (userPersistence == null) {
            if(USE_STUBS){
                userPersistence = new UserPersistenceStub();
            }else{
                userPersistence = new UserSQLite(DatabaseManager.getHelper());
            }

        }
        return userPersistence;
    }

    public static UserService getUserService() {
        if (userService == null) {
            userService = new UserServiceImpl(getUserPersistence(), getUserValidator());
        }
        return userService;
    }

    public static UserValidator getUserValidator() {
        if (userValidator == null) {
            userValidator = new UserValidator();
        }

        return userValidator;
    }

    public static RecipePersistence getRecipePersistence() {
        if (recipePersistence == null) {
            if(USE_STUBS){
                recipePersistence = new RecipePersistenceStub();
            }else{
                IngredientPersistence ingredientRepo = new IngredientSQLite(DatabaseManager.getHelper());

                InstructionStepPersistence stepRepo = new InstructionStepSQLite(DatabaseManager.getHelper());

                recipePersistence = new RecipeSQLite(
                        DatabaseManager.getHelper(),
                        ingredientRepo,
                        stepRepo
                );
            }

        }
        return recipePersistence;
    }

    public static RecipeManager getRecipeManager() {
        if (recipeManager == null) {
            recipeManager = new RecipeManagerImpl(
                    getRecipePersistence(),
                    getRecipeValidator(),
                    getUserValidator(),
                    getRecipeScaler(),
                    getCookTimeEstimator(),
                    getTagManager(),
                    getTagValidator()
            );
        }
        return recipeManager;
    }

    public static RecipeValidator getRecipeValidator() {
        if (recipeValidator == null) {
            recipeValidator = new RecipeValidator();
        }

        return recipeValidator;
    }

    public static RecipeScaler getRecipeScaler() {
        if (recipeScaler == null) {
            recipeScaler = new RecipeScaler();
        }

        return recipeScaler;
    }

    public static TagPersistence getTagPersistence() {
        if (tagPersistence == null) {

            if (USE_STUBS) {
                tagPersistence = new TagPersistenceStub();
            } else {
                tagPersistence = new TagSQLite(DatabaseManager.getHelper());
            }
        }
        return tagPersistence;
    }

    public static TagValidator getTagValidator() {
        if (tagValidator == null) {
            tagValidator = new TagValidator();
        }

        return tagValidator;
    }

    public static TagManager getTagManager() {
        if (tagManager == null) {
            tagManager = new TagManagerImpl(getTagPersistence());
        }
        return tagManager;
    }

    public static CookTimeEstimator getCookTimeEstimator() {
        if (cookTimeEstimator == null) {
            cookTimeEstimator = new CookTimeEstimator();
        }

        return cookTimeEstimator;
    }

    public static void reset() {
        userService = null;
        userPersistence = null;
        recipeManager = null;
        recipePersistence = null;
        tagManager = null;
        tagPersistence = null;
        recipeScaler = null;
        cookTimeEstimator = null;
        userValidator = null;
        recipeValidator = null;
        tagValidator = null;
    }

    public static void seedSampleRecipesIfEmpty(String userId) {
        RecipeManager manager = getRecipeManager();

        if (!manager.getRecipesByUser(userId).isEmpty()) return;

        String pastaImage = "android.resource://com.example.forkstack/" + R.drawable.recipe_pasta;
        String eggsImage = "android.resource://com.example.forkstack/" + R.drawable.recipe_eggs;

        Recipe carbonara = manager.createRecipe(
                new RecipeRequest(userId, "Pasta Carbonara",
                        "A refined Roman carbonara using proper emulsification, temperature control, and traditional ingredients",
                        2, 780),
                List.of(
                        new Ingredient("Spaghetti", 220, Unit.GRAMS),
                        new Ingredient("Guanciale", 180, Unit.GRAMS),
                        new Ingredient("Egg Yolks", 4, Unit.NONE),
                        new Ingredient("Whole Egg", 1, Unit.NONE),
                        new Ingredient("Pecorino Romano", 120, Unit.GRAMS),
                        new Ingredient("Parmesan", 40, Unit.GRAMS),
                        new Ingredient("Black Pepper (freshly ground)", 5, Unit.GRAMS),
                        new Ingredient("Salt", 10, Unit.GRAMS),
                        new Ingredient("Reserved Pasta Water", 200, Unit.MILLILITERS)
                ),
                List.of(
                        new InstructionStep("Bring a large pot of salted water to a rolling boil"),
                        new TimedInstructionStep("Add spaghetti and cook until just under al dente", 540),
                        new InstructionStep("Cut guanciale into small strips"),
                        new TimedInstructionStep("Render guanciale slowly in a pan over medium-low heat", 600),
                        new InstructionStep("Separate egg yolks and combine with whole egg in a bowl"),
                        new InstructionStep("Finely grate pecorino and parmesan"),
                        new InstructionStep("Whisk eggs with cheese and black pepper until thick and smooth"),
                        new InstructionStep("Reserve a cup of pasta water before draining"),
                        new InstructionStep("Transfer pasta directly into the pan with guanciale"),
                        new InstructionStep("Toss pasta in the fat to coat evenly"),
                        new TimedInstructionStep("Remove pan from heat and let cool slightly", 30),
                        new InstructionStep("Slowly add egg mixture while tossing vigorously"),
                        new InstructionStep("Gradually add reserved pasta water to emulsify"),
                        new InstructionStep("Continue tossing until sauce thickens"),
                        new InstructionStep("Adjust consistency with more pasta water if needed"),
                        new InstructionStep("Plate immediately and finish with extra pecorino")
                ),
                pastaImage
        );

        manager.addTag(userId, carbonara.getId(), "High-Calorie");
        manager.addTag(userId, carbonara.getId(), "Under 30 Minutes");

        Recipe eggs = manager.createRecipe(
                new RecipeRequest(userId, "Scrambled Eggs", "Simple and fluffy scrambled eggs", 1, 100),
                List.of(
                        new Ingredient("Eggs", 3, Unit.NONE),
                        new Ingredient("Butter", 10, Unit.GRAMS),
                        new Ingredient("Salt", 1, Unit.GRAMS)
                ),
                List.of(
                        new InstructionStep("Whisk eggs with salt"),
                        new TimedInstructionStep("Melt butter in pan on low heat", 60),
                        new TimedInstructionStep("Add eggs and stir slowly until just set", 180)
                ),
                eggsImage
        );

        manager.addTag(userId, eggs.getId(), "Vegetarian");
        manager.addTag(userId, eggs.getId(), "Under 30 Minutes");
        manager.addTag(userId, eggs.getId(), "Low-Fat");
    }

}
