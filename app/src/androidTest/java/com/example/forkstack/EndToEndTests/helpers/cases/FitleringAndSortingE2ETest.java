package com.example.forkstack.EndToEndTests.helpers.cases;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import android.os.SystemClock;

import com.example.forkstack.EndToEndTests.helpers.DashboardRobot;
import com.example.forkstack.EndToEndTests.helpers.TestUtils;
import com.example.forkstack.R;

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

    @Test
    public void userCanFilterRecipesByTag() {

        String unique = java.util.UUID.randomUUID().toString().substring(0, 6);

        TestUtils.launchLoggedInUser(
                "user" + unique,
                unique + "@test.com",
                "password123"
        );

        DashboardRobot dashboard = new DashboardRobot();

        String highCal = "HighCal " + unique;
        String lowCal = "LowCal " + unique;

        String highTag = "High-Calorie";
        String lowTag = "Low-Fat";


        dashboard.addRecipe(highCal, "desc", "2", "900")
                .openFirstRecipe()
                .clickEditRecipe()
                .addTag(highTag)
                .saveEditedRecipe()
                .backToDashboard();

        dashboard.addRecipe(lowCal, "desc", "2", "100")
                .openFirstRecipe()
                .clickEditRecipe()
                .addTag(lowTag)
                .saveEditedRecipe()
                .backToDashboard();

        dashboard.openTagFilter()
                .selectTagInFilter(highTag)
                .confirmFilter();


        onView(withId(R.id.recipe_list))
                .check(matches(isDisplayed()));


        dashboard.assertRecipeVisible(highCal);
        dashboard.assertRecipeNotVisible(lowCal);
    }
}
