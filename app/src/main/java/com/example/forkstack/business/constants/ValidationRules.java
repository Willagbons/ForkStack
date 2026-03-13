package com.example.forkstack.business.constants;

public final class ValidationRules {
    private ValidationRules() { }

    public static final int USERNAME_MIN_LENGTH = 3;
    public static final int USERNAME_MAX_LENGTH = 20;

    public static final int EMAIL_MIN_LENGTH = 5;
    public static final int EMAIL_MAX_LENGTH = 50;

    public static final int PASSWORD_MIN_LENGTH = 8;
    public static final int PASSWORD_MAX_LENGTH = 50;

    public static final int MAX_TAGS_PER_RECIPE = 10;

    public static final int MAX_NUMERIC_INPUT_LENGTH = 7;
}