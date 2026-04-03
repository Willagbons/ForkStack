package com.example.forkstack.EndToEndTests.helpers.cases;

import com.example.forkstack.EndToEndTests.helpers.DashboardRobot;
import com.example.forkstack.EndToEndTests.helpers.TestUtils;

import org.junit.Test;

public class RecipeCRUDE2ETest {
    @Test
    public void userCanAddRecipe() {

        String unique = java.util.UUID.randomUUID().toString().substring(0, 8);
        String username = "user" + unique;

        TestUtils.launchLoggedInUser(
                username,
                unique + "@test.com",
                "password123"
        );

        String recipeName = "Recipe " + unique;

        new DashboardRobot()
                .addRecipe(recipeName, "Test description", "2", "500")
                .verifyOnDashboard()
                .verifyRecipeVisible(recipeName);
    }

    @Test
    public void userCanEditRecipe() {

        String unique = java.util.UUID.randomUUID().toString().substring(0, 8);
        String username = "user" + unique;

        TestUtils.launchLoggedInUser(
                username,
                unique + "@test.com",
                "password123"
        );

        String originalName = "Recipe " + unique;
        String updatedName = "Updated " + unique;

        DashboardRobot dashboard = new DashboardRobot();

        dashboard.addRecipe(originalName, "desc", "2", "500")
                .verifyRecipeVisible(originalName)

                .editRecipe(updatedName)

                .backToDashboard()

                .verifyRecipeVisible(updatedName);
    }

    @Test
    public void userCanDeleteDefaultRecipe() {

        String unique = java.util.UUID.randomUUID().toString().substring(0, 8);

        TestUtils.launchLoggedInUser(
                "user" + unique,
                unique + "@test.com",
                "password123"
        );

        DashboardRobot dashboard = new DashboardRobot();

        String recipeName = "Pasta Carbonara";

        dashboard.openMenuForRecipe(recipeName);

        dashboard.deleteRecipeFromMenu();

        dashboard.assertRecipeNotVisible(recipeName);
    }



}
