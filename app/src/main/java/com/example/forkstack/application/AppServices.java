package com.example.forkstack.application;

import com.example.forkstack.business.services.RecipeManagerImpl;
import com.example.forkstack.business.services.TagManagerImpl;
import com.example.forkstack.business.services.UserServiceImpl;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.business.validation.TagValidator;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.persistence.TagPersistence;
import com.example.forkstack.persistence.UserPersistence;
import com.example.forkstack.persistence.fake.RecipePersistenceStub;
import com.example.forkstack.persistence.fake.TagPersistenceStub;
import com.example.forkstack.persistence.fake.UserPersistenceStub;

/**
 * Makes sure each screen uses the same instance of the core objects.
 * Keeps a single RecipePersistenceStub instance shared across activities.
 */
public class AppServices {
    private static UserServiceImpl userService;
    private static UserPersistence userPersistence;
    private static RecipeManagerImpl recipeManager;
    private static RecipePersistence recipePersistence;
    private static TagManagerImpl tagManager;
    private static TagPersistence tagPersistence;

    public static UserPersistence getUserPersistence() {
        if (userPersistence == null) {
            userPersistence = new UserPersistenceStub();
        }
        return userPersistence;
    }

    public static UserServiceImpl getUserService() {
        if (userService == null) {
            userService = new UserServiceImpl(getUserPersistence(), new UserValidator());
        }
        return userService;
    }

    public static RecipePersistence getRecipePersistence() {
        if (recipePersistence == null) {
            recipePersistence = new RecipePersistenceStub();
        }
        return recipePersistence;
    }

    public static RecipeManagerImpl getRecipeManager() {
        if (recipeManager == null) {
            recipeManager = new RecipeManagerImpl(
                    getRecipePersistence(),
                    new RecipeValidator(),
                    new UserValidator(),
                    getTagManager(),
                    new TagValidator()
            );
        }
        return recipeManager;
    }

    public static TagPersistence getTagPersistence() {
        if (tagPersistence == null) {
            tagPersistence = new TagPersistenceStub();
        }
        return tagPersistence;
    }

    public static TagManagerImpl getTagManager() {
        if (tagManager == null) {
            tagManager = new TagManagerImpl(getTagPersistence(), new TagValidator());
        }
        return tagManager;
    }
}
