package com.example.forkstack.business.services;

import com.example.forkstack.business.utils.CookTimeEstimator;
import com.example.forkstack.business.utils.RecipeScaler;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.business.validation.TagValidator;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.models.dtos.RecipeRequest;
import com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.persistence.TagPersistence;
import com.example.forkstack.persistence.fake.RecipePersistenceStub;
import com.example.forkstack.persistence.fake.TagPersistenceStub;

abstract class RecipeManagerStubTestSupport {

    protected RecipeManagerImpl makeManager() {
        return new RecipeManagerImpl(
                createRecipePersistence(),
                createRecipeValidator(),
                createUserValidator(),
                createRecipeScaler(),
                createCookTimeEstimator(),
                createTagManager(),
                createTagValidator()
        );
    }

    protected RecipePersistence createRecipePersistence() {
        return new RecipePersistenceStub();
    }

    protected RecipeValidator createRecipeValidator() {
        return new RecipeValidator();
    }

    protected UserValidator createUserValidator() {
        return new UserValidator();
    }

    protected RecipeScaler createRecipeScaler() {
        return new RecipeScaler();
    }

    protected CookTimeEstimator createCookTimeEstimator() {
        return new CookTimeEstimator();
    }

    protected TagPersistence createTagPersistence() {
        return new TagPersistenceStub();
    }

    protected TagManager createTagManager() {
        return new TagManagerImpl(createTagPersistence());
    }

    protected TagValidator createTagValidator() {
        return new TagValidator();
    }

    protected RecipeRequest req(
            String userId,
            String name,
            String description,
            double servings,
            int calories
    ) {
        return new RecipeRequest(userId, name, description, servings, calories);
    }
}