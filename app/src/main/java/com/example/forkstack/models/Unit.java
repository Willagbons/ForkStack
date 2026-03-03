package com.example.forkstack.models;

import androidx.annotation.NonNull;

public enum Unit {
    GRAMS("g"),
    KILOGRAMS("kg"),
    CUPS("cups"),
    TEASPOONS("tsp"),
    TABLESPOONS("tbsp"),
    LITERS("l"),
    MILLILITERS("ml"),
    NONE("none");

    private final String displayName;

    Unit(String displayName) { this.displayName = displayName; }

    @NonNull
    @Override
    public String toString() {
        return this.displayName;
    }
}