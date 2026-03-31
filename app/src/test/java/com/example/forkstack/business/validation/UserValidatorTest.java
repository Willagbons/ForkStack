package com.example.forkstack.business.validation;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class UserValidatorTest {

    @Test
    void validateUserId_throwsOnNull() {
        UserValidator validator = new UserValidator();
        assertThrows(ValidationException.class, () -> validator.validateUserId(null));
    }

    @Test
    void validateUserId_throwsOnBlank() {
        UserValidator validator = new UserValidator();
        assertThrows(ValidationException.class, () -> validator.validateUserId("   "));
    }

    @Test
    void validateUserId_acceptsValidId() {
        UserValidator validator = new UserValidator();
        assertDoesNotThrow(() -> validator.validateUserId("user-123"));
    }

    @Test
    void validateLogin_acceptsValidUsername() {
        UserValidator validator = new UserValidator();
        assertDoesNotThrow(() -> validator.validateLogin("username", "password123"));
    }

    @Test
    void validateLogin_throwsOnNullUsername() {
        UserValidator validator = new UserValidator();
        assertThrows(ValidationException.class, () -> validator.validateLogin(null, "password123"));
    }

    @Test
    void validateLogin_throwsOnShortUsername() {
        UserValidator validator = new UserValidator();
        assertThrows(ValidationException.class, () -> validator.validateLogin("u", "password123"));
    }

    @Test
    void validateLogin_acceptsValidEmail() {
        UserValidator validator = new UserValidator();
        assertDoesNotThrow(() -> validator.validateLogin("user@example.com", "password123"));
    }

    @Test
    void validateLogin_throwsOnNullPassword() {
        UserValidator validator = new UserValidator();
        assertThrows(ValidationException.class, () -> validator.validateLogin("username", null));
    }

    @Test
    void validateLogin_throwsOnShortPassword() {
        UserValidator validator = new UserValidator();
        assertThrows(ValidationException.class, () -> validator.validateLogin("username", "short"));
    }

    @Test
    void validateRegister_acceptsValidInput() {
        UserValidator validator = new UserValidator();
        assertDoesNotThrow(() -> validator.validateRegister("username", "user@example.com", "password123"));
    }

    @Test
    void validateRegister_throwsOnNullUsername() {
        UserValidator validator = new UserValidator();
        assertThrows(ValidationException.class, () -> validator.validateRegister(null, "user@example.com", "password123"));
    }

    @Test
    void validateRegister_throwsOnNullEmail() {
        UserValidator validator = new UserValidator();
        assertThrows(ValidationException.class, () -> validator.validateRegister("username", null, "password123"));
    }

    @Test
    void validateRegister_throwsOnNullPassword() {
        UserValidator validator = new UserValidator();
        assertThrows(ValidationException.class, () -> validator.validateRegister("username", "user@example.com", null));
    }

    @Test
    void validateRegister_throwsOnInvalidEmailFormat() {
        UserValidator validator = new UserValidator();
        assertThrows(ValidationException.class, () -> validator.validateRegister("username", "invalidemail", "password123"));
    }

    @Test
    void validateRegister_throwsOnLongPassword() {
        UserValidator validator = new UserValidator();
        assertThrows(ValidationException.class, () -> validator.validateRegister("username", "user@example.com", "p".repeat(51)));
    }
}