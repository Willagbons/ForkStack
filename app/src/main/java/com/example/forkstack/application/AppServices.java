package com.example.forkstack.application;

import com.example.forkstack.business.services.RecipeManager;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.persistence.fake.RecipePersistenceStub;

/**
 * Makes sure each screen uses the same instance of the core objects.
 * Keeps a single RecipePersistenceStub instance shared across activities.
 */
public class AppServices {

    private static RecipeManager recipeManager;

    public static RecipeManager getRecipeManager() {
        if (recipeManager == null) {
            RecipePersistence persistence = new RecipePersistenceStub();
            RecipeValidator validator = new RecipeValidator();
            recipeManager = new RecipeManager(persistence,validator);
        }
        return recipeManager;
    }
}
