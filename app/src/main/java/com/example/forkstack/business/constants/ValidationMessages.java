package com.example.forkstack.business.constants;

public class ValidationMessages {
    private ValidationMessages() { }

    public static final String INVALID_USER_ID = "Invalid userId.";
    public static final String USER_ALREADY_EXISTS = "User already exists.";
    public static final String USER_NOT_FOUND = "User not found.";

    public static final String USERNAME_REQUIRED = "Username is required.";
    public static final String EMAIL_REQUIRED = "Email is required.";
    public static final String PASSWORD_REQUIRED = "Password is required.";

    public static final String INCORRECT_EMAIL_FORMAT = "Incorrect email format.";

    public static final String USERNAME_TOO_SHORT = "Username must be at least %d characters long.";
    public static final String USERNAME_TOO_LONG = "Username cannot be more than %d characters.";

    public static final String EMAIL_TOO_SHORT = "Email must be at least %d characters long.";
    public static final String EMAIL_TOO_LONG = "Email cannot be more than %d characters.";

    public static final String PASSWORD_TOO_SHORT = "Password must be at least %d characters long.";
    public static final String PASSWORD_TOO_LONG = "Password cannot be more than %d characters.";


    public static final String RECIPE_CREATED = "Recipe created!";
    public static final String RECIPE_UPDATED = "Recipe updated!";
    public static final String INVALID_RECIPE_ID = "Invalid recipeId.";
    public static final String USER_ID_REQUIRED = "User ID is required.";
    public static final String RECIPE_NOT_FOUND = "Recipe not found.";
    public static final String RECIPE_NO_STEPS = "Recipe does not have any steps.";
    public static final String RECIPE_NAME_REQUIRED = "Recipe name is required.";
    public static final String RECIPE_DESCRIPTION_REQUIRED = "Recipe description is required.";
    public static final String SERVINGS_INVALID = "Servings must be greater than 0.";
    public static final String CALORIES_INVALID = "Calories must be non-negative.";
    public static final String INGREDIENT_ID_REQUIRED = "Ingredient ID is required.";
    public static final String INGREDIENT_INVALID = "Ingredient entry is invalid.";
    public static final String INGREDIENT_NAME_REQUIRED = "Ingredient name is required.";
    public static final String INGREDIENT_QUANTITY_REQUIRED = "Ingredient quantity is required.";
    public static final String INGREDIENT_QUANTITY_INVALID = "Ingredient quantity must be greater than 0.";
    public static final String INGREDIENT_QUANTITY_NOT_NUMBER = "Ingredient quantity must be a valid number.";
    public static final String INGREDIENT_UNIT_REQUIRED = "Ingredient unit is required.";
    public static final String STEP_ID_REQUIRED = "Step ID is required.";

    public static final String STEP_INVALID = "Instruction step is invalid.";
    public static final String STEP_DESCRIPTION_REQUIRED = "Instruction step description is required.";
    public static final String STEP_TIME_INVALID = "Step time must be 0 seconds or more.";
    public static final String STEP_SECONDS_NOT_NUMBER = "Step seconds must be a valid number.";

    public static final String TAG_REQUIRED = "Tag is required.";
    public static final String TAG_NOT_PREBUILT = "Tag must be chosen from the prebuilt list.";
    public static final String TAG_ALREADY_ON_RECIPE = "Recipe already has this tag.";
    public static final String TAG_NOT_ON_RECIPE = "Recipe does not contain that tag.";
    public static final String TOO_MANY_TAGS = "Recipe has too many tags.";

    public static final String SERVINGS_TOO_LARGE = "Servings must be 7 digits or fewer.";
    public static final String CALORIES_TOO_LARGE = "Calories must be 7 digits or fewer.";
    public static final String INGREDIENT_QUANTITY_TOO_LARGE = "Ingredient quantity must be 7 digits or fewer.";

    public static final String LLM_NOT_INITIALIZED = "LlmService not initialized.";

    public static final String INTERNAL_ERROR = "An internal error occurred, please try again.";
}