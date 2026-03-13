package com.example.forkstack.business.validation;

import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.business.constants.ValidationRules;

import java.util.regex.Pattern;

public class UserValidator {

    private static final Pattern BASIC_EMAIL = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

    public void validateUserId(String id) {
        if (id == null || id.isBlank()) throw new ValidationException(ValidationMessages.INVALID_USER_ID);
    }

    public void validateRegister(String username, String email, String password) {
        validateUsername(username);
        validateEmail(email);
        validatePassword(password);
    }

    public void validateLogin(String usernameOrEmail, String password) {
        if (looksLikeEmail(usernameOrEmail)) {
            validateEmail(usernameOrEmail);
        } else {
            validateUsername(usernameOrEmail);
        }
        validatePassword(password);
    }

    private boolean looksLikeEmail(String value) {
        if (value == null) {
            return false;
        }
        return BASIC_EMAIL.matcher(value.trim()).matches();
    }

    private void validateUsername(String username) {
        if (username == null || username.isBlank()) {
            throw new ValidationException(ValidationMessages.USERNAME_REQUIRED);
        }

        int len = username.length();
        if (len < ValidationRules.USERNAME_MIN_LENGTH) {
            throw new ValidationException(String.format(
                    ValidationMessages.USERNAME_TOO_SHORT,
                    ValidationRules.USERNAME_MIN_LENGTH
            ));
        }
        if (len > ValidationRules.USERNAME_MAX_LENGTH) {
            throw new ValidationException(String.format(
                    ValidationMessages.USERNAME_TOO_LONG,
                    ValidationRules.USERNAME_MAX_LENGTH
            ));
        }
    }

    private void validateEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new ValidationException(ValidationMessages.EMAIL_REQUIRED);
        }

        String trimmed = email.trim();
        int len = trimmed.length();
        if (len < ValidationRules.EMAIL_MIN_LENGTH) {
            throw new ValidationException(String.format(
                    ValidationMessages.EMAIL_TOO_SHORT,
                    ValidationRules.EMAIL_MIN_LENGTH
            ));
        }
        if (len > ValidationRules.EMAIL_MAX_LENGTH) {
            throw new ValidationException(String.format(
                    ValidationMessages.EMAIL_TOO_LONG,
                    ValidationRules.EMAIL_MAX_LENGTH
            ));
        }
        if (!BASIC_EMAIL.matcher(trimmed).matches()) {
            throw new ValidationException(ValidationMessages.INCORRECT_EMAIL_FORMAT);
        }
    }

    private void validatePassword(String password) {
        if (password == null || password.isBlank()) {
            throw new ValidationException(ValidationMessages.PASSWORD_REQUIRED);
        }

        int len = password.length();
        if (len < ValidationRules.PASSWORD_MIN_LENGTH) {
            throw new ValidationException(String.format(
                    ValidationMessages.PASSWORD_TOO_SHORT,
                    ValidationRules.PASSWORD_MIN_LENGTH
            ));
        }
        if (len > ValidationRules.PASSWORD_MAX_LENGTH) {
            throw new ValidationException(String.format(
                    ValidationMessages.PASSWORD_TOO_LONG,
                    ValidationRules.PASSWORD_MAX_LENGTH
            ));
        }
    }
}
