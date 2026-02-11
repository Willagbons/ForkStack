package com.example.forkstack.application;

import com.example.forkstack.business.services.RecipeManagerImpl;
import com.example.forkstack.business.services.UserServiceImpl;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.persistence.UserPersistence;
import com.example.forkstack.persistence.fake.RecipePersistenceStub;
import com.example.forkstack.persistence.fake.UserPersistenceStub;

/**
 * Makes sure each screen uses the same instance of the core objects.
 * Keeps a single RecipePersistenceStub instance shared across activities.
 */
public class AppServices {

    private static UserServiceImpl userService;
    private static RecipeManagerImpl recipeManager;

    public static UserServiceImpl getUserService() {
        if (userService == null) {
            UserPersistence persistence = new UserPersistenceStub();
            UserValidator validator = new UserValidator();
            userService = new UserServiceImpl(persistence, validator);

        }
        return userService;
    }
    public static RecipeManagerImpl getRecipeManager() {
        if (recipeManager == null) {
            RecipePersistence persistence = new RecipePersistenceStub();
            RecipeValidator validator = new RecipeValidator();
            recipeManager = new RecipeManagerImpl(persistence, validator);
        }
        return recipeManager;
    }
}
