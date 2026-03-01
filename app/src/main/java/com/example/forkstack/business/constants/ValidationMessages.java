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
}
