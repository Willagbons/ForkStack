package com.example.forkstack.cases;

import com.example.forkstack.helpers.DashboardRobot;
import com.example.forkstack.helpers.TestUtils;

import org.junit.Test;

public class RecipeDuplicationE2ETest {
    @Test
    public void userCanDuplicateRecipe() {

        String unique = String.valueOf(System.currentTimeMillis());

        TestUtils.launchLoggedInUser(
                "user" + unique,
                unique + "@test.com",
                "password123"
        );

        DashboardRobot dashboard = new DashboardRobot();

        String original = "Pasta Carbonara";
        String copy = "Copy of " + original;


        dashboard.openMenuForRecipe(original);


        dashboard.clickDuplicateFromMenu();


        dashboard.assertRecipeVisible(copy);
    }
}
