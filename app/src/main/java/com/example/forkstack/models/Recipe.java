package com.example.forkstack.models;

import com.example.forkstack.business.constants.ValidationMessages;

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
    //private int imageResourceId; // Recipe image.
    private double servings;

    private Timestamps timestamps;

    private final List<Ingredient> ingredients = new ArrayList<>();
    private final List<InstructionStep> steps = new ArrayList<>();
    private Set<String> tagNames = new HashSet<>();


    // For creating a new recipe.
    public Recipe(String userId, String name, String description, double servings){
        this.id = String.valueOf(UUID.randomUUID());
        this.userId = userId;
        this.name = name;
        this.description = description;
        this.servings = servings;
        this.timestamps = new Timestamps();
    }

    // For pulling recipes from the database.
    public Recipe(String id, String userId, String name, String description, double servings, Timestamps timestamps){
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.description = description;
        this.servings = servings;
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

    //public int getImageResourceId() { return this.imageResourceId; }

    public double getServings() {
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

    public Set<String> getTagNames(){
        return Collections.unmodifiableSet(this.tagNames);
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) { this.description = description; }

    public void setServings(double servings) {
        if (servings < 0) throw new IllegalArgumentException("Servings must be non-negative");
        this.servings = servings;
    }

    public void setTagNames(Set <String> tagNames) {
        if (tagNames == null) {
            this.tagNames = new HashSet<>();
        } else{
            this.tagNames = new HashSet<>(tagNames);
        }
    }

    // Helpers
    public boolean hasTagName(String tagName) {
        return this.tagNames.contains(tagName);
    }

    public void addTagName(String tagName) {
        this.tagNames.add(tagName);
    }

    public void removeTagName(String tagName) {
        this.tagNames.remove(tagName);
    }
}