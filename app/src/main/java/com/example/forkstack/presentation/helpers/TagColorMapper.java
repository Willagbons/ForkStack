package com.example.forkstack.presentation.helpers;

import com.example.forkstack.R;

public class TagColorMapper {
    private TagColorMapper() { }

    public static int getBackgroundColorRes(String tagName) {
        if (tagName == null) return R.color.tag_blue;

        return switch (tagName.trim()) {
            case "Vegetarian", "Vegan" -> R.color.tag_green;
            case "Under 30 Minutes" -> R.color.tag_yellow;
            case "High-Calorie" -> R.color.tag_orange;
            case "Low-Fat" -> R.color.tag_blue;
            case "Gluten-Free" -> R.color.tag_purple;
            default -> R.color.tag_pink;
        };
    }

    public static int getTextColorRes() {
        return R.color.tag_text_dark;
    }
}