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
    private static UserPersistence userPersistence;
    private static RecipeManagerImpl recipeManager;

    public static UserServiceImpl getUserService() {
        if (userService == null) {
            userPersistence = getUserPersistence();
            UserValidator validator = new UserValidator();
            userService = new UserServiceImpl(userPersistence, validator);

        }
        return userService;
    }

    public static UserPersistence getUserPersistence() {
        if (userPersistence == null) return new UserPersistenceStub();
        return userPersistence;
    }

    public static RecipeManagerImpl getRecipeManager() {
        if (recipeManager == null) {
            RecipePersistence persistence = new RecipePersistenceStub();
            RecipeValidator recipeValidator = new RecipeValidator();
            UserValidator userValidator = new UserValidator();
            recipeManager = new RecipeManagerImpl(persistence, recipeValidator, userValidator);
        }
        return recipeManager;
    }
}
