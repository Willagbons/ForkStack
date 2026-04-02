package com.example.forkstack.EndToEndTests.helpers.cases;

import android.os.SystemClock;

import com.example.forkstack.EndToEndTests.helpers.DashboardRobot;
import com.example.forkstack.EndToEndTests.helpers.TestUtils;

import org.junit.Test;

public class FitleringAndSortingE2ETest {
    @Test
    public void userCanSortRecipesByCalories() {

        String unique = java.util.UUID.randomUUID().toString().substring(0, 8);
        String username = "user" + unique;

        TestUtils.launchLoggedInUser(
                username,
                unique + "@test.com",
                "password123"
        );

        DashboardRobot dashboard = new DashboardRobot();

        String lowCal = "LowCal " + unique;
        String highCal = "HighCal " + unique;


        dashboard.addRecipe(lowCal, "desc", "2", "50")
                .addRecipe(highCal, "desc", "2", "900");

        dashboard.openSortMenu()
                .selectSortOption("Calories (Highest First)");

        SystemClock.sleep(600);
        dashboard.assertRecipeAtPosition(0, highCal);

        dashboard.openSortMenu()
                .selectSortOption("Calories (Lowest First)");
        SystemClock.sleep(600);

        dashboard.assertRecipeAtPosition(0, lowCal);

        dashboard.openSortMenu()
                .selectSortOption("Created (Oldest First)");
        SystemClock.sleep(600);

        dashboard.assertRecipeAtPosition(0, "Pasta Carbonara");
    }
}
