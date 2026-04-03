package com.example.forkstack.EndToEndTests.helpers;

import android.app.Activity;
import android.content.Context;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;

import com.example.forkstack.application.DatabaseManager;
import com.example.forkstack.presentation.activities.RegisterActivity;

public class TestUtils {

    public static void launchFresh(Class<? extends Activity> activityClass) {
        Context context = ApplicationProvider.getApplicationContext();

        DatabaseManager.reset();
        DatabaseManager.initialize(context);

        ActivityScenario.launch(activityClass);
    }

    public static void launchLoggedInUser(String username, String email, String password) {

        launchFresh(RegisterActivity.class);

        new AuthRobot()
                .register(username, email, password)
                .verifyLoginScreen()
                .login(username, password)
                .verifyDashboard();
    }
}
