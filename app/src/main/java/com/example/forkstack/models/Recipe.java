package com.example.forkstack.models;

import java.util.ArrayList;
import java.util.List;
import java.sql.Time;

public class Recipe {
    private int id;
    private final String userId;
    private String name;
    private int servings;

    private TimeStamp timeStamp;

    private List<Ingredient> ingredients = new ArrayList<>();
    private List<InstructionStep> steps = new ArrayList<>();

    public Recipe(int id, String userId, String name, int servings){
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.servings = servings;
        this.timeStamp = new TimeStamp();
    }

    // Constructor for testing before persistence assigns id
     public Recipe(String userId, String name, int servings) {
        this(-1, userId, name, servings);
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public int getServings() {
        return servings;
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public List<InstructionStep> getSteps() {
        return steps;
    }

    public int getTotalCookMinutes() {
        int total = 0;
        for (InstructionStep s : steps) {
            total += s.getMinutes();
        }
        return total;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setServings(int servings) {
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

    public TimeStamp getTimeStamp() {
        return timeStamp;
    }

    public void markViewed(){
        timeStamp.markViewed();
    }

    public void markUpdated(){
        timeStamp.markUpdated();
    }

}