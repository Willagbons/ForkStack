package com.example.forkstack.presentation;

import com.example.forkstack.R;

public class TagColorMapper {
    private TagColorMapper() { }

    public static int getBackgroundColorRes(String tagName) {
        if (tagName == null) return R.color.tag_blue;

        switch (tagName.trim()) {
            case "Vegetarian":
            case "Vegan":
                return R.color.tag_green;

            case "Under 30 Minutes":
                return R.color.tag_yellow;

            case "High-Calorie":
                return R.color.tag_orange;

            case "Low-Fat":
                return R.color.tag_blue;

            case "Gluten-Free":
                return R.color.tag_purple;

            default:
                return R.color.tag_pink;
        }
    }

    public static int getTextColorRes() {
        return R.color.tag_text_dark;
    }
}