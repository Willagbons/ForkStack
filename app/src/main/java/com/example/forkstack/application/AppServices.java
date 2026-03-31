package com.example.forkstack.application;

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
import com.example.forkstack.models.Difficulty;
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
    private static UserPersistence userPersistence;
    private static RecipeManager recipeManager;
    private static RecipePersistence recipePersistence;
    private static TagManager tagManager;
    private static TagPersistence tagPersistence;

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
            userService = new UserServiceImpl(getUserPersistence(), new UserValidator());
        }
        return userService;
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
                    new RecipeValidator(),
                    new UserValidator(),
                    new RecipeScaler(),
                    new CookTimeEstimator(),
                    getTagManager(),
                    new TagValidator()
            );
        }
        return recipeManager;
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

    public static TagManager getTagManager() {
        if (tagManager == null) {
            tagManager = new TagManagerImpl(getTagPersistence());
        }
        return tagManager;
    }

    public static void reset() {
        userService = null;
        userPersistence = null;
        recipeManager = null;
        recipePersistence = null;
        tagManager = null;
        tagPersistence = null;
    }

    public static void seedSampleRecipesIfEmpty(String userId, String pastaImage, String eggsImage) {
        RecipeManager manager = getRecipeManager();

        if (!manager.getRecipesByUser(userId).isEmpty()) return;

        Recipe default1 = manager.createRecipe(
                new RecipeRequest(userId, "Pasta Carbonara", "A classic Italian pasta dish", 2, 670),
                List.of(
                        new Ingredient("Spaghetti", 200, Unit.GRAMS),
                        new Ingredient("Eggs", 2, Unit.NONE),
                        new Ingredient("Parmesan", 100, Unit.GRAMS),
                        new Ingredient("Bacon", 150, Unit.GRAMS)
                ),
                List.of(
                        new TimedInstructionStep("Boil pasta until al dente", 600),
                        new InstructionStep("Fry bacon until crispy"),
                        new TimedInstructionStep("Mix eggs and parmesan, then combine all ingredients off the heat", 120)
                ),
                pastaImage
        );

        default1.setDifficulty(Difficulty.MEDIUM);

        Recipe default2 = manager.createRecipe(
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

        default2.setDifficulty(Difficulty.BEGINNER);
    }

}
