package com.example.forkstack.models;

public class Macros {
    private final int proteins;
    private final int carbs;
    private final int fats;

    public Macros(int proteins, int carbs, int fats) {
        this.proteins = proteins;
        this.carbs = carbs;
        this.fats = fats;
    }

    public int getProteins() { return this.proteins; }
    public int getCarbs() { return this.carbs; }
    public int getFats() { return this.fats; }
}
