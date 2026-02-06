package com.example.forkstack.business.validation;

public class UserValidator {
    public void validateRegister(String username, String email, String password) {
        validateUsername(username);
        validateEmail(email);
        validatePassword(password);
    }

    public void validateLogin(String usernameOrEmail, String password) {
        try {
            validateEmail(usernameOrEmail);
        } catch (Exception e) {
            validateUsername(usernameOrEmail);
        } finally {
            validatePassword(password);
        }
    }

    private void validateUsername(String username) {
        int USERNAME_MIN_LENGTH = 4;
        int USERNAME_MAX_LENGTH = 20;

        if (username == null || username.isBlank()) {
            throw new ValidationException("Username is required.");
        } else if (username.length() < USERNAME_MIN_LENGTH) {
            throw new ValidationException("Username must be more than " + USERNAME_MIN_LENGTH + " characters long.");
        } else if (username.length() > USERNAME_MAX_LENGTH) {
            throw new ValidationException("Username can not have more than " + USERNAME_MAX_LENGTH + " characters.");
        }
    }

    private void validateEmail(String email) {
        int EMAIL_MIN_LENGTH = 5;
        int EMAIL_MAX_LENGTH = 50;

        if (email == null || email.isEmpty()) {
            throw new ValidationException("Email is required.");
        } else if (!email.contains("@")) {
            throw new ValidationException("Incorrect email format.");
        } else if (email.length() < EMAIL_MIN_LENGTH) {
            throw new ValidationException("Email must be more than " + EMAIL_MIN_LENGTH + " characters long.");
        } else if (email.length() > EMAIL_MAX_LENGTH) {
            throw new ValidationException("Email can not have more than " + EMAIL_MAX_LENGTH + " characters.");
        }
    }

    private void validatePassword(String password) {
        int PASSWORD_MIN_LENGTH = 8;
        int PASSWORD_MAX_LENGTH = 50;

        if (password == null || password.isEmpty()) {
            throw new ValidationException("Password is required.");
        } else if (password.length() < PASSWORD_MIN_LENGTH) {
            throw new ValidationException("Password must be more than " + PASSWORD_MIN_LENGTH + " characters long.");
        } else if (password.length() > PASSWORD_MAX_LENGTH) {
<<<<<<< HEAD
            throw new ValidationException("Email can not have more than " + PASSWORD_MAX_LENGTH + " characters.");
=======
            throw new ValidationException("Password  can not have more than " + PASSWORD_MAX_LENGTH + " characters.");
>>>>>>> develop
        }
    }
}
