package com.example.forkstack.business.services;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;

import com.example.forkstack.business.utils.CookTimeEstimator;
import com.example.forkstack.business.utils.RecipeScaler;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.business.validation.TagValidator;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.models.dtos.RecipeRequest;
import com.example.forkstack.persistence.RecipePersistence;

import org.junit.jupiter.api.BeforeEach;

abstract class RecipeManagerMockitoTestSupport {

    protected RecipePersistence recipePersistence;
    protected RecipeValidator recipeValidator;
    protected UserValidator userValidator;
    protected TagManager tagManager;
    protected TagValidator tagValidator;

    @BeforeEach
    void setupRecipeManagerMocks() {
        recipePersistence = mock(RecipePersistence.class);
        recipeValidator = mock(RecipeValidator.class);
        userValidator = mock(UserValidator.class);
        tagManager = mock(TagManager.class);
        tagValidator = mock(TagValidator.class);

        doNothing().when(userValidator).validateUserId(any());
        doNothing().when(recipeValidator).validateRecipeId(any());
    }

    protected RecipeManagerImpl makeManager() {
        return new RecipeManagerImpl(
                recipePersistence,
                recipeValidator,
                userValidator,
                new RecipeScaler(),
                new CookTimeEstimator(),
                tagManager,
                tagValidator
        );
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