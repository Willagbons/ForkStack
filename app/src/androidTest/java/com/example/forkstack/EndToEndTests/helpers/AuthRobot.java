package com.example.forkstack.EndToEndTests.helpers;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.action.ViewActions.replaceText;

import androidx.test.espresso.ViewAction;

import com.example.forkstack.R;

public class AuthRobot {

    public AuthRobot register(String username, String email, String password) {

        onView(withId(R.id.register_username_field))
                .perform(click(), replaceText(username), closeSoftKeyboard());

        onView(withId(R.id.register_email_field))
                .perform(click(), replaceText(email), closeSoftKeyboard());

        onView(withId(R.id.register_password_field))
                .perform(click(), replaceText(password), closeSoftKeyboard());

        onView(withId(R.id.register_button))
                .perform(click());

        return this;
    }



    public AuthRobot login(String username, String password) {

        onView(withId(R.id.login_username_field))
                .perform(click(), replaceText(username), closeSoftKeyboard());

        onView(withId(R.id.login_password_field))
                .perform(click(), replaceText(password), closeSoftKeyboard());

        onView(withId(R.id.login_button))
                .perform(click());

        return this;
    }

    public AuthRobot verifyLoginScreen() {
        onView(withId(R.id.login_button))
                .check(matches(isDisplayed()));
        return this;
    }

    public AuthRobot verifyDashboard() {
        onView(withId(R.id.recipe_list))
                .check(matches(isDisplayed()));
        return this;
    }
}
