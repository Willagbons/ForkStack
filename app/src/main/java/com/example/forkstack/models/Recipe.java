package com.example.forkstack.models;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Recipe {
    private int id;
    private final String userId;
    private String name;
    private String description;
    private int imageResourceId; // Recipe image.
    private int servings;

    private final Timestamps timestamps = new Timestamps();

    private List<Ingredient> ingredients = new ArrayList<>();
    private List<InstructionStep> steps = new ArrayList<>();

    public Recipe(int id, String userId, String name, String description, int servings){
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.description = description;
        this.servings = servings;
    }

    // Constructor for testing before persistence assigns id
     public Recipe(String userId, String name, String description, int servings) {
        this(-1, userId, name, description, servings);
    }

    public Recipe duplicate() {
        Recipe clonedRecipe = new Recipe(this.id, this.userId, this.name, this.description, this.servings);
        clonedRecipe.ingredients = new ArrayList<>(this.ingredients);
        clonedRecipe.steps = new ArrayList<>(this.steps);
        return clonedRecipe;
    }

    public int getTotalCookMinutes() {
        int total = 0;
        for (InstructionStep s : steps) {
            if (s instanceof TimedInstructionStep) {
                int minutes = ((TimedInstructionStep) s).getSeconds() / 60;
                total += minutes;
            }
        }
        return total;
    }

    // Getters
    public int getId() {
        return this.id;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() { return this.description; }

    public int getImageResourceId() { return this.imageResourceId; }

    public int getServings() {
        return this.servings;
    }

    public List<Ingredient> getIngredients() {
        return Collections.unmodifiableList(this.ingredients);
    }

    public List<InstructionStep> getSteps() {
        return Collections.unmodifiableList(this.steps);
    }

    public Timestamps getTimestamps() {
        return this.timestamps;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) { this.description = description; }

    public void setImageResourceId(int imageResourceId) { this.imageResourceId = imageResourceId; }

    public void setServings(int servings) {
        if (servings < 0) throw new IllegalArgumentException("Servings must be non-negative");
        this.servings = servings;
    }

    public void setIngredients(List<Ingredient> ingredients) {
        this.ingredients = ingredients;
    }

    public void setSteps(List<InstructionStep> steps) {
        this.steps = steps;
    }

    // Temporary. Will remove once we dont need stubs anymore
    public void setId(int id){
        this.id = id;
    }

    @NonNull
    @Override
    public String toString() {
        return this.id + ": " + this.name + " - " + this.description;
    }
}