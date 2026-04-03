package com.example.forkstack.EndToEndTests.helpers.cases;

import com.example.forkstack.EndToEndTests.helpers.DashboardRobot;
import com.example.forkstack.EndToEndTests.helpers.TestUtils;

import org.junit.Test;

public class ServingScalarE2ETest {
    @Test
    public void userCanScaleRecipeServings() {

        String unique = java.util.UUID.randomUUID().toString().substring(0, 8);

        TestUtils.launchLoggedInUser(
                "user" + unique,
                unique + "@test.com",
                "password123"
        );

        DashboardRobot dashboard = new DashboardRobot();


        dashboard.openFirstRecipe();



        dashboard.assertIngredientVisible("220 g Spaghetti");

        dashboard.changeServings("4");


        dashboard.assertIngredientVisible("440 g Spaghetti");
    }
}
