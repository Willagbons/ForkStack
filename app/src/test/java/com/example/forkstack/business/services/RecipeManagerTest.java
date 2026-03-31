package com.example.forkstack.business.services;

import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.business.validation.TagValidator;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.models.dtos.RecipeRequest;
import com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.persistence.TagPersistence;
import com.example.forkstack.persistence.fake.RecipePersistenceStub;
import com.example.forkstack.persistence.fake.TagPersistenceStub;

abstract class RecipeManagerTest {

    protected RecipeManagerImpl makeManager() {
        RecipePersistence persistence = new RecipePersistenceStub();
        RecipeValidator recipeValidator = new RecipeValidator();
        UserValidator userValidator = new UserValidator();
        RecipeScaler recipeScaler = new RecipeScaler();
        CookTimeEstimator cookTimeEstimator = new CookTimeEstimator();
        TagPersistence tagPersistence = new TagPersistenceStub();
        TagValidator tagValidator = new TagValidator();
        TagManager tagManager = new TagManagerImpl(tagPersistence);
        return new RecipeManagerImpl(persistence,recipeValidator,userValidator,recipeScaler, cookTimeEstimator,tagManager, tagValidator);
    }

    protected RecipeRequest req(String userId,String name,String description,double servings,int calories) {
        return new RecipeRequest(userId, name, description, servings, calories);
    }
}