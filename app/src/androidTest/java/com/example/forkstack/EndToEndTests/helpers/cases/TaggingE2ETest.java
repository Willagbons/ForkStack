package com.example.forkstack.EndToEndTests.helpers.cases;

import com.example.forkstack.EndToEndTests.helpers.DashboardRobot;
import com.example.forkstack.EndToEndTests.helpers.TestUtils;

import org.junit.Test;

public class TaggingE2ETest {
    @Test
    public void userCanAddTagToRecipe() {

        String unique = java.util.UUID.randomUUID().toString().substring(0, 8);
        String username = "user" + unique;

        TestUtils.launchLoggedInUser(
                username,
                unique + "@test.com",
                "password123"
        );

        String recipeName = "Recipe " + unique;
        String tagName = "High-Calorie";

        DashboardRobot dashboard = new DashboardRobot();

        dashboard.addRecipe(recipeName, "desc", "2", "500")
                .verifyRecipeVisible(recipeName)

                .openFirstRecipe()
                .clickEditRecipe()

                .addTag(tagName)

                .saveEditedRecipe()
                .backToDashboard()

                .verifyRecipeHasTag(recipeName, tagName);
    }
}
