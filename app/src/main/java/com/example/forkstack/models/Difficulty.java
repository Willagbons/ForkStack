package com.example.forkstack.models;

import androidx.annotation.NonNull;

public enum Difficulty {
    BEGINNER("Beginner"),
    EASY("Easy"),
    MEDIUM("Medium"),
    HARD("Hard"),
    EXPERT("Expert");

    private final String label;
    Difficulty(String label) { this.label = label; }

    @NonNull
    public String toString() { return this.label; }
}
