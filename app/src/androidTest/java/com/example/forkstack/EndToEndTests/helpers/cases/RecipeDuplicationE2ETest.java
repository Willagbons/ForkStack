package com.example.forkstack.EndToEndTests.helpers.cases;

import android.os.SystemClock;

import com.example.forkstack.EndToEndTests.helpers.DashboardRobot;
import com.example.forkstack.EndToEndTests.helpers.TestUtils;

import org.junit.Test;

public class RecipeDuplicationE2ETest {
    @Test
    public void userCanDuplicateRecipe() {

        String unique = java.util.UUID.randomUUID().toString().substring(0, 8);

        TestUtils.launchLoggedInUser(
                "user" + unique,
                unique + "@test.com",
                "password123"
        );

        DashboardRobot dashboard = new DashboardRobot();

        String original = "Pasta Carbonara";
        String copy = "Copy of " + original;


        dashboard.openMenuForRecipe(original);
        SystemClock.sleep(500);

        dashboard.clickDuplicateFromMenu();
        SystemClock.sleep(500);

        dashboard.assertRecipeVisible(copy);
    }
}
