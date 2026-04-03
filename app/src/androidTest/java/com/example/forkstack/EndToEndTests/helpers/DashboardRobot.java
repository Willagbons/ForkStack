package com.example.forkstack.EndToEndTests.helpers;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.RootMatchers.isDialog;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.isAssignableFrom;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isRoot;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.CoreMatchers.anything;

import android.view.View;

import androidx.test.espresso.UiController;
import androidx.test.espresso.ViewAction;
import androidx.test.espresso.contrib.RecyclerViewActions;

import com.example.forkstack.R;

import org.hamcrest.Matcher;

public class DashboardRobot {

    //create recipe
    public DashboardRobot clickAddRecipe() {
        onView(withId(R.id.add_recipe_button))
                .perform(click());

        onView(withId(R.id.input_recipe_name))
                .check(matches(isDisplayed()));

        return this;
    }

    public DashboardRobot typeRecipeName(String name) {
        onView(withId(R.id.input_recipe_name))
                .perform(typeText(name), closeSoftKeyboard());
        return this;
    }

    public DashboardRobot typeDescription(String description) {
        onView(withId(R.id.input_recipe_description))
                .perform(typeText(description), closeSoftKeyboard());
        return this;
    }

    public DashboardRobot typeServings(String servings) {
        onView(withId(R.id.input_servings))
                .perform(typeText(servings), closeSoftKeyboard());
        return this;
    }

    public DashboardRobot typeCalories(String calories) {
        onView(withId(R.id.input_calories))
                .perform(typeText(calories), closeSoftKeyboard());
        return this;
    }

    public DashboardRobot clickSaveRecipe() {
        onView(withId(R.id.btn_save_recipe))
                .perform(scrollTo(), click());

        onView(withId(R.id.recipe_list))
                .check(matches(isDisplayed()));

        return this;
    }

    public DashboardRobot verifyRecipeVisible(String name) {
        onView(withText(name))
                .check(matches(isDisplayed()));
        return this;
    }

    public DashboardRobot addRecipe(String name, String description, String servings, String calories) {
        clickAddRecipe();

        typeRecipeName(name);
        typeDescription(description);
        typeServings(servings);
        typeCalories(calories);

        fillFirstIngredient("Salt", "1", "g");


        fillFirstStep("Mix everything", "60");

        clickSaveRecipe();

        return this;
    }

    public DashboardRobot verifyOnDashboard() {
        onView(withId(R.id.recipe_list))
                .check(matches(isDisplayed()));
        return this;
    }

    public DashboardRobot openFirstRecipe() {
        onView(withId(R.id.recipe_list))
                .perform(RecyclerViewActions.actionOnItemAtPosition(0, click()));

        onView(withId(R.id.edit_recipe_button))
                .check(matches(isDisplayed()));

        return this;
    }

    public DashboardRobot clickEditRecipe() {
        onView(withId(R.id.edit_recipe_button))
                .perform(scrollTo(), click());

        onView(withId(R.id.input_recipe_name))
                .check(matches(isDisplayed()));

        return this;
    }

    public DashboardRobot updateRecipeName(String name) {
        onView(withId(R.id.input_recipe_name))
                .perform(replaceText(name), closeSoftKeyboard());
        return this;
    }

    public DashboardRobot saveEditedRecipe() {
        onView(withId(R.id.btn_save_recipe))
                .perform(scrollTo(), click());

        onView(withId(R.id.edit_recipe_button))
                .check(matches(isDisplayed()));

        return this;
    }

    public DashboardRobot editRecipe(String newName) {
        return openFirstRecipe()
                .clickEditRecipe()
                .updateRecipeName(newName)
                .fillFirstIngredient("Salt", "2", "g")
                .fillFirstStep("Updated step", "30")
                .saveEditedRecipe();
    }

    public DashboardRobot backToDashboard() {
        onView(withId(R.id.btn_back))
                .perform(click());

        onView(withId(R.id.recipe_list))
                .check(matches(isDisplayed()));

        return this;
    }

    public DashboardRobot fillFirstIngredient(String name, String qty, String unit) {
        onView(withId(R.id.ing_name))
                .perform(scrollTo(), replaceText(name), closeSoftKeyboard());

        onView(withId(R.id.ing_qty))
                .perform(scrollTo(), replaceText(qty), closeSoftKeyboard());

        onView(withId(R.id.ing_unit))
                .perform(scrollTo(), click());

        onData(anything())
                .atPosition(0)
                .perform(click());

        return this;
    }

    public DashboardRobot fillFirstStep(String desc, String seconds) {
        onView(withId(R.id.step_desc))
                .perform(scrollTo(), replaceText(desc), closeSoftKeyboard());

        onView(withId(R.id.step_seconds))
                .perform(scrollTo(), replaceText(seconds), closeSoftKeyboard());

        return this;
    }

    public void assertRecipeNotVisible(String recipeName) {
        onView(withText(recipeName))
                .check(doesNotExist());
    }

    public void openMenuForRecipe(String recipeName) {
        onView(withId(R.id.recipe_list))
                .perform(RecyclerViewActions.actionOnItem(
                        hasDescendant(withText(recipeName)),
                        clickChildViewWithId(R.id.recipe_menu)
                ));
    }

    public static ViewAction clickChildViewWithId(int id) {
        return new ViewAction() {
            @Override
            public Matcher<View> getConstraints() {
                return isAssignableFrom(View.class);
            }

            @Override
            public String getDescription() {
                return "Click on a child view with specified id.";
            }

            @Override
            public void perform(UiController uiController, View view) {
                View v = view.findViewById(id);
                if (v != null) {
                    v.performClick();
                }
            }
        };
    }

    public void deleteRecipeFromMenu() {
        onData(anything())
                .inRoot(isPlatformPopup())
                .atPosition(2)
                .perform(click());

        onView(withText("DELETE"))
                .inRoot(isDialog())
                .perform(click());

        onView(isRoot()).perform(waitFor(300));
        onView(withId(R.id.recipe_list))
                .check(matches(isDisplayed()));
    }

    public void clickDuplicateFromMenu() {
        onData(anything())
                .inRoot(isPlatformPopup())
                .atPosition(1)
                .perform(click());

        onView(isRoot()).perform(waitFor(300));
        onView(withId(R.id.recipe_list))
                .check(matches(isDisplayed()));
    }

    public void assertRecipeVisible(String recipeName) {
        onView(withText(recipeName))
                .check(matches(isDisplayed()));
    }

    public void changeServings(String value) {
        onView(withId(R.id.recipe_servings_input))
                .perform(replaceText(value), closeSoftKeyboard());

        onView(isRoot()).perform(waitFor(300));
    }

    public void assertIngredientVisible(String text) {
        onView(withText(text))
                .check(matches(isDisplayed()));
    }

    public DashboardRobot addTag(String tagName) {
        onView(withId(R.id.btn_add_tag))
                .perform(scrollTo(), click());

        onView(withText(tagName))
                .check(matches(isDisplayed()))
                .perform(click());

        return this;
    }

    public DashboardRobot verifyRecipeHasTag(String recipeName, String tagName) {
        onView(withId(R.id.recipe_list))
                .check(matches(hasDescendant(allOf(
                        hasDescendant(withText(recipeName)),
                        hasDescendant(withText(tagName))
                ))));
        return this;
    }

    public DashboardRobot openSortMenu() {
        onView(withId(R.id.sort_button))
                .perform(click());

        onView(withText("Calories (Highest First)"))
                .check(matches(isDisplayed()));

        return this;
    }

    public DashboardRobot selectSortOption(String optionText) {
        onView(withText(optionText))
                .check(matches(isDisplayed()))
                .perform(click());

        onView(withId(R.id.recipe_list))
                .check(matches(isDisplayed()));

        return this;
    }

    public DashboardRobot assertRecipeAtPosition(int position, String recipeName) {
        onView(withId(R.id.recipe_list))
                .perform(RecyclerViewActions.scrollToPosition(position));

        onView(withId(R.id.recipe_list))
                .perform(RecyclerViewActions.actionOnItemAtPosition(
                        position,
                        new ViewAction() {
                            @Override
                            public Matcher<View> getConstraints() {
                                return isAssignableFrom(View.class);
                            }

                            @Override
                            public String getDescription() {
                                return "Check item at position";
                            }

                            @Override
                            public void perform(UiController uiController, View view) {
                                if (!hasDescendant(withText(recipeName)).matches(view)) {
                                    throw new AssertionError("Expected recipe not found at position " + position);
                                }
                            }
                        }
                ));

        return this;
    }

    public static ViewAction waitFor(long millis) {
        return new ViewAction() {
            @Override
            public Matcher<View> getConstraints() {
                return isRoot();
            }

            @Override
            public String getDescription() {
                return "wait for " + millis + " milliseconds";
            }

            @Override
            public void perform(UiController uiController, View view) {
                uiController.loopMainThreadForAtLeast(millis);
            }
        };
    }



    public DashboardRobot confirmFilter() {
        onView(withText("OK"))
                .inRoot(isDialog())
                .perform(click());
        return this;
    }

    public DashboardRobot selectTagInFilter(String tag) {
        onView(withText(tag))
                .inRoot(isDialog())
                .perform(click());
        return this;
    }

    public DashboardRobot openTagFilter() {
        onView(withId(R.id.tag_filter_selector))
                .perform(click());
        return this;
    }

    public DashboardRobot addTagToRecipe(String recipeName, String tag) {


        onView(withId(R.id.recipe_list))
                .perform(RecyclerViewActions.actionOnItem(
                        hasDescendant(withText(recipeName)),
                        click()
                ));


        onView(withId(R.id.edit_recipe_button))
                .check(matches(isDisplayed()));


        clickEditRecipe();


        addTag(tag);


        clickSaveRecipe();


        backToDashboard();

        return this;
    }


}