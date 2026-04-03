package com.example.forkstack.presentation.constants;

public final class UIMessages {
        private UIMessages() { }

    public static final String MISSING_USER_SESSION   = "Missing user session. Please log in again.";
    public static final String INVALID_RECIPE         = "Invalid recipe.";
    public static final String NO_USER_LOGGED_IN      = "No user logged in.";

    public static final String ERROR_LOADING_RECIPE   = "Error loading recipe: ";
    public static final String ERROR_FETCHING_RECIPE  = "Failed to get recipe: ";
    public static final String ERROR_LOADING_RECIPES  = "Could not load recipes.";
    public static final String ERROR_LOGOUT           = "Could not logout: ";

    public static final String RECIPE_DELETED         = "Deleted.";
    public static final String LOGGED_OUT             = "Logged out.";

    public static final String DIALOG_DELETE_TITLE    = "Delete recipe?";
    public static final String DIALOG_LOGOUT_TITLE    = "Logout?";
    public static final String DIALOG_LOGOUT_MESSAGE  = "Are you sure you want to logout of your account?";

    public static final String COOK_TIME_PREFIX       = "Estimated cook time: ";
    public static final String COOK_TIME_SUFFIX       = " min";
    public static final String SERVINGS_SUFFIX        = " Serving(s)";
    public static final String CALORIES_SUFFIX        = " calories per serving";
    public static final String INVALID_NUMBER         = "Invalid number.";

    public static final String DIALOG_SELECT_TAG      = "Select a tag";

    public static final String BUTTON_DELETE          = "Delete";
    public static final String BUTTON_LOGOUT          = "Logout";
    public static final String BUTTON_CANCEL          = "Cancel";

    public static final String TIMER = "timer";

    public static final String DIFFICULTY_UNKNOWN = "Unknown";

    public static final String SORT_CREATED_NEWEST    = "Created (Newest First)";
    public static final String SORT_CREATED_OLDEST    = "Created (Oldest First)";
    public static final String SORT_VIEWED_RECENT     = "Recently Viewed";
    public static final String SORT_VIEWED_OLDEST     = "Least Recently Viewed";
    public static final String SORT_CALORIES_HIGHEST  = "Calories (Highest First)";
    public static final String SORT_CALORIES_LOWEST   = "Calories (Lowest First)";

    public static final String FILTER_BY_TAGS         = "Filter by Tags";
    public static final String OK                     = "OK";
    public static final String ALL_DIFFICULTIES       = "All Difficulties";
}