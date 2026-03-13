package com.example.forkstack.integration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.forkstack.application.AppServices;
import com.example.forkstack.application.DatabaseManager;
import com.example.forkstack.business.services.UserService;
import com.example.forkstack.business.validation.UserNotFoundException;
import com.example.forkstack.models.User;
import com.example.forkstack.models.dtos.LoginRequest;
import com.example.forkstack.models.dtos.RegisterRequest;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class UserServiceSQLiteIntegrationTest extends BaseSQLiteIntegrationTest{

    private UserService userService;

    @Before
    public void initServices() {
        userService = AppServices.getUserService();
    }

    @Test
    public void testUserSaved_WhenRegister_ThenCanLoginWithPersistedCredentials() {
        RegisterRequest registerRequest = new RegisterRequest("will", "will@test.com", "password123");
        User registered = userService.register(registerRequest);
        User loggedIn = userService.login( new LoginRequest("will", "password123") );

        assertNotNull(registered); assertNotNull(loggedIn);
        assertEquals(registered.getId(), loggedIn.getId());
        assertEquals("will", loggedIn.getUsername());
        assertEquals("will@test.com", loggedIn.getEmail());
        assertTrue(loggedIn.getIsLoggedIn());
    }

    @Test
    public void testDuplicateUserRejected_WhenRegisteringSameCredentials_ThenThrowsException() {
        userService.register( new RegisterRequest("amir", "amir@test.com", "password123") );
        assertThrows( IllegalArgumentException.class, () -> userService.register( new RegisterRequest("amir", "amir@test.com", "password123") ) );

    }

    @Test public void testLoginRejected_WhenWrongPassword_ThenThrowsException() {
        userService.register( new RegisterRequest("hayyan", "hayyan@test.com", "password123") );
        assertThrows( UserNotFoundException.class, () -> userService.login( new LoginRequest("hayyan", "wrongpassword") ) );
    }

    @Test
    public void testLogoutPersists_WhenUserLogsOut_ThenLoggedInStateBecomesFalse() {
        User registered = userService.register( new RegisterRequest("chef", "chef@test.com", "password123") );
        User loggedIn = userService.login( new LoginRequest("chef", "password123") );

        assertTrue(loggedIn.getIsLoggedIn());

        User loggedOut = userService.logout(registered.getId());

        assertFalse(loggedOut.getIsLoggedIn());
    }

    @Test
    public void testUserPersists_WhenServicesAndDatabaseAreRecreated_ThenLoginStillWorks() {
        userService.register( new RegisterRequest("persistuser", "persist@test.com", "password123") );
        AppServices.reset();
        DatabaseManager.reset();
        DatabaseManager.initialize(context);
        userService = AppServices.getUserService();
        User loggedIn = userService.login( new LoginRequest("persistuser", "password123") );

        assertNotNull(loggedIn);
        assertEquals("persistuser", loggedIn.getUsername());
        assertEquals("persist@test.com", loggedIn.getEmail());
        assertTrue(loggedIn.getIsLoggedIn());
    }

}
