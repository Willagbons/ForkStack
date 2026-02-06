package com.example.forkstack.business.services;

<<<<<<< HEAD
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
=======

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
>>>>>>> develop

import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.business.validation.ValidationException;
import com.example.forkstack.models.User;
<<<<<<< HEAD
import com.example.forkstack.models.dtos.LoginRequest;
import com.example.forkstack.models.dtos.RegisterRequest;
import com.example.forkstack.persistence.fake.FakeUserRepository;

import org.junit.Before;
import org.junit.Test;
import org.junit.function.ThrowingRunnable;
=======
import com.example.forkstack.models.dtos.RegisterRequest;
import com.example.forkstack.models.dtos.LoginRequest;
import com.example.forkstack.persistence.fake.FakeUserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
>>>>>>> develop

public class UserServiceImplTest {
    private FakeUserRepository repo;
    private UserServiceImpl service;
    private UserValidator validator;

<<<<<<< HEAD
    @Before
=======
    @BeforeEach
>>>>>>> develop
    public void setup() {
        repo = new FakeUserRepository();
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
        assertThrows(IllegalArgumentException.class, () -> service.login(req));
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
        assertThrows(IllegalArgumentException.class, () -> service.login(loginRequest));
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
