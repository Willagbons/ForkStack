package com.example.forkstack.presentation.helpers;

import com.example.forkstack.models.Difficulty;

import java.util.HashSet;
import java.util.Set;

public class RecipeFilter {
    private final Set<String> activeTags = new HashSet<>();
    private Difficulty difficulty;

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void addTag(String tag) {
        activeTags.add(tag);
    }

    public void clearTags() {
        activeTags.clear();
    }

    public Set<String> getActiveTags() {
        return activeTags;
    }
}
