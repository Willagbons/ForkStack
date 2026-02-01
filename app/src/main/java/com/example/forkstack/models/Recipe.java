package com.example.forkstack.models;

public class Recipe {
    private int id;
    private final String userId;
    private String name;
    private int servings;

    public Recipe(int id, String userId, String name, int servings){
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.servings = servings;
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

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setServings(int servings) {
        this.servings = servings;
    }

    // Temporary. Will remove once we dont need stubs anymore
    public void setId(int id){
        this.id = id;
    }
}