package com.example.forkstack.models;


import com.example.forkstack.models.dtos.RecipeRequest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class Recipe {
    private final String id;
    private final String userId;
    private String name;
    private String description;
    private String imagePath;
    private double servings;
    private Macros macros;
    private int calories;
    private Difficulty difficulty;

    private Timestamps timestamps;

    private final List<Ingredient> ingredients = new ArrayList<>();
    private final List<InstructionStep> steps = new ArrayList<>();
    private Set<String> tagNames = new HashSet<>();


    // For creating a new recipe.
    public Recipe(RecipeRequest req) {
        this.id = String.valueOf(UUID.randomUUID());
        this.userId = req.getUserId();
        this.name = req.getName();
        this.description = req.getDescription();
        this.servings = req.getServings();
        this.calories = req.getCalories();
        this.difficulty = null;
        this.macros = null;
        this.timestamps = new Timestamps();
    }

    // For pulling recipes from the database.
    public Recipe(String id, RecipeRequest req, Difficulty difficulty, Macros macros, Timestamps timestamps) {
        this.id = id;
        this.userId = req.getUserId();
        this.name = req.getName();
        this.description = req.getDescription();
        this.servings = req.getServings();
        this.calories = req.getCalories();
        this.difficulty = difficulty;
        this.macros = macros;
        this.timestamps = timestamps;
    }

    public void addIngredient(Ingredient ingredient) {
        this.ingredients.add(ingredient);
    }

    public void clearIngredients() {
        this.ingredients.clear();
    }

    public void addStep(InstructionStep step) {
        this.steps.add(step);
    }

    public void clearSteps() {
        this.steps.clear();
    }

    // Getters
    public String getId() {
        return this.id;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() { return this.description; }

    public String getImagePath() { return this.imagePath; }

    public double getServings() {
        return this.servings;
    }

    public int getCalories() {
        return this.calories;
    }

    public Difficulty getDifficulty() { return this.difficulty; }

    public int getProteins() { return this.macros.getProteins(); }

    public int getCarbs() { return this.macros.getCarbs(); }
    public int getFats() { return this.macros.getFats(); }

    public List<Ingredient> getIngredients() {
        return Collections.unmodifiableList(this.ingredients);
    }

    public List<InstructionStep> getSteps() {
        return Collections.unmodifiableList(this.steps);
    }

    public Timestamps getTimestamps() {
        return this.timestamps;
    }

    public Set<String> getTagNames(){
        return Collections.unmodifiableSet(this.tagNames);
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) { this.description = description; }

    public void setServings(double servings) {
        this.servings = servings;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }


    public void setDifficulty(Difficulty difficulty) { this.difficulty = difficulty; }

    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public void setTagNames(Set <String> tagNames) {
        if (tagNames == null) {
            this.tagNames = new HashSet<>();
        } else{
            this.tagNames = new HashSet<>(tagNames);
        }
    }

    // Helpers
    public void addTagName(String tagName) {
        this.tagNames.add(tagName);
    }

    public void removeTagName(String tagName) {
        this.tagNames.remove(tagName);
    }
}