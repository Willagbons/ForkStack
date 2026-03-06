package com.example.forkstack.business.constants;

import java.util.List;

public final class TagCatalog {
    private TagCatalog() { }

    public static final List<String> PREBUILT_TAGS = List.of(
            "Under 30 Minutes",
            "High-Calorie",
            "Low-Fat",
            "Vegetarian",
            "Vegan",
            "Gluten-Free"
    );

    public static String normalizeTagName(String raw) {
        if (raw == null) return "";
        return raw.trim();
    }

    public static boolean isPrebuiltTag(String tagName) {
        String normalized = normalizeTagName(tagName);
        return PREBUILT_TAGS.contains(normalized);
    }
}