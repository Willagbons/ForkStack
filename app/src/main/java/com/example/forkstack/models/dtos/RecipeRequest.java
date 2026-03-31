package com.example.forkstack.models.dtos;

import com.example.forkstack.models.Difficulty;

public class RecipeRequest {
    private final String userId;
    private String name;
    private String description;
    private double servings;
    private int calories;

    public RecipeRequest(String userId, String name, String description, double servings, int calories) {
        this.userId = userId != null ? userId.trim() : null;
        this.name = name != null ? name.trim() : null;
        this.description = description != null ? description.trim() : null;
        this.servings = servings;
        this.calories = calories;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public double getServings() {
        return this.servings;
    }

    public int getCalories() {
        return this.calories;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setServings(double servings) {
        this.servings = servings;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }
}