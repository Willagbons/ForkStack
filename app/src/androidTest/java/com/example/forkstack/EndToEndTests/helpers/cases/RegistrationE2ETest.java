package com.example.forkstack.EndToEndTests.helpers.cases;

import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.forkstack.EndToEndTests.helpers.AuthRobot;
import com.example.forkstack.EndToEndTests.helpers.TestUtils;
import com.example.forkstack.presentation.activities.RegisterActivity;

import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class RegistrationE2ETest {


    @Test
    public void userCanRegister_successfully() {

        TestUtils.launchFresh(RegisterActivity.class);
        String unique = java.util.UUID.randomUUID().toString().substring(0, 8);

        new AuthRobot()
                .register("user" + unique, unique + "@test.com", "password123")
                .verifyLoginScreen();
    }

    @Test
    public void userCanLogin_successfully() {

        TestUtils.launchFresh(RegisterActivity.class);

        String unique = java.util.UUID.randomUUID().toString().substring(0, 8);
        String username = "user" + unique;
        String password = "password123";

        new AuthRobot()
                .register(username, unique + "@test.com", password)
                .verifyLoginScreen()
                .login(username, password)
                .verifyDashboard();
    }

}