package com.example.forkstack.business.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.forkstack.business.validation.UserNotFoundException;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.business.validation.ValidationException;
import com.example.forkstack.models.User;
import com.example.forkstack.models.dtos.LoginRequest;
import com.example.forkstack.models.dtos.RegisterRequest;
import com.example.forkstack.persistence.UserPersistence;
import com.example.forkstack.persistence.fake.UserPersistenceStub;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
/**
 * Unit tests for {@link UserServiceImpl}.
 *
 * These tests verify that the UserServiceImpl correctly handles
 * user registration, login, logout, and validation logic.
 */

public class UserServiceTest {
    private UserServiceImpl service;
    private UserValidator validator;
    private UserPersistenceStub repo;

    @BeforeEach
    public void setup() {
        repo = new UserPersistenceStub();
        validator = new UserValidator();
        service = new UserServiceImpl(repo, validator);
    }

    @Test
    public void register_assignsFieldsCorrectly() {
        RegisterRequest req = new RegisterRequest("username", "example@email.com", "password");
        User created = service.register(req);

        assertNotNull(created);
        assertNotEquals(0, created.getId().length());

        // Check if fields are set correctly.
        assertEquals("username", created.getUsername());
        assertEquals("example@email.com", created.getEmail());
        assertEquals("password", created.getPassword());
    }

    @Test
    public void register_failsOnNullUsername() {
        assertThrows(ValidationException.class, () -> validator.validateRegister(null, "email@example.com", "password"));
    }

    @Test
    public void register_failsOnNullEmail() {
        assertThrows(ValidationException.class, () -> validator.validateRegister("username", null, "password"));
    }

    @Test
    public void register_failsOnNullPassword() {
        assertThrows(ValidationException.class, () -> validator.validateRegister("username", "example@email.com", null));
    }

    @Test
    public void register_failsOnShortUsername() {
        assertThrows(ValidationException.class, () -> validator.validateRegister("u", "example@email.com", "password"));
    }

    @Test
    public void register_failsOnLongUsername() {
        assertThrows(ValidationException.class, () -> validator.validateRegister("u".repeat(21), "example@email.com", "password"));
    }

    @Test
    public void register_failsOnIncorrectEmail() {
        assertThrows(ValidationException.class, () -> validator.validateRegister("username", "exampleemail.com", "password"));
    }

    @Test
    public void register_failsOnShortEmail() {
        assertThrows(ValidationException.class, () -> validator.validateRegister("username", "e@g.", "password"));
    }

    @Test
    public void register_failsOnLongEmail() {
        assertThrows(ValidationException.class, () -> validator.validateRegister("username", "@".repeat(51), "password"));
    }

    @Test
    public void register_failsOnShortPassword() {
        assertThrows(ValidationException.class, () -> validator.validateRegister("username", "example@email.com", "passwor"));
    }

    @Test
    public void register_failsOnLongPassword() {
        assertThrows(ValidationException.class, () -> validator.validateRegister("username", "example@email.com", "p".repeat(51)));
    }

    @Test
    public void register_failsOnDuplicateUsernameOrEmail() {
        RegisterRequest req = new RegisterRequest("username", "example@email.com", "password");
        service.register(req);

        assertThrows(IllegalArgumentException.class, () -> service.register(req));
    }

    @Test
    public void register_trimsFields() {
        RegisterRequest req = new RegisterRequest("  username  ", "  example@email.com  ", "  password  ");
        User created = service.register(req);

        assertEquals("username", created.getUsername());
        assertEquals("example@email.com", created.getEmail());
        assertEquals("password", created.getPassword());
    }

    @Test
    public void login_ChecksUserExists() {
        LoginRequest req = new LoginRequest("user2", "password");
        assertThrows(UserNotFoundException.class, () -> service.login(req));
    }

    @Test
    public void login_FindsUserWithUsername() {
        RegisterRequest registerRequest = new RegisterRequest("username", "example@email.com", "password");
        service.register(registerRequest);

        LoginRequest loginRequest = new LoginRequest("username", "password");
        User loggedIn = service.login(loginRequest);

        assertFalse(loggedIn.getId().isEmpty());
    }

    @Test
    public void login_FindsUserWithEmail() {
        RegisterRequest registerRequest = new RegisterRequest("username", "example@email.com", "password");
        service.register(registerRequest);

        LoginRequest loginRequest = new LoginRequest("example@email.com", "password");
        User loggedIn = service.login(loginRequest);

        assertFalse(loggedIn.getId().isEmpty());
    }

    @Test
    public void login_FailsOnWrongPassword() {
        RegisterRequest registerRequest = new RegisterRequest("username", "example@email.com", "password");
        service.register(registerRequest);

        LoginRequest loginRequest = new LoginRequest("example@email.com", "password1");
        assertThrows(UserNotFoundException.class, () -> service.login(loginRequest));
    }

    @Test
    public void login_SetsUserLoggedIn() {
        RegisterRequest registerRequest = new RegisterRequest("username", "example@email.com", "password");
        service.register(registerRequest);

        LoginRequest loginRequest = new LoginRequest("example@email.com", "password");
        User loggedIn = service.login(loginRequest);

        assertTrue(loggedIn.getIsLoggedIn());
    }

    @Test
    public void logout_failsIfUserDoesNotExist() {
        assertThrows(UserNotFoundException.class, () -> service.logout("0"));
    }

    @Test
    public void logout_SetsUserLoggedOut() {
        RegisterRequest registerRequest = new RegisterRequest("username", "example@email.com", "password");
        service.register(registerRequest);

        LoginRequest loginRequest = new LoginRequest("example@email.com", "password");
        User loggedIn = service.login(loginRequest);

        assertTrue(loggedIn.getIsLoggedIn());

        User loggedOut = service.logout(loggedIn.getId());

        assertFalse(loggedOut.getIsLoggedIn());
    }
}
