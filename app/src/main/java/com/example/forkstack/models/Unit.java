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
    CUSTOM("");

    private String displayName;

    Unit(String displayName) { this.displayName = displayName; }

    // Getter
    public String getDisplayName() { return this.displayName; }

    /**
     * Sets a custom name for a unit.
     * @param customName - The custom name to set.
     */
    public void setCustomName(String customName) {
        if (this == CUSTOM) {
            this.displayName = customName;
        } else {
            throw new UnsupportedOperationException("Only CUSTOM unit can have a custom name.");
        }
    }

    @NonNull
    @Override
    public String toString() {
        return this.displayName;
    }
}