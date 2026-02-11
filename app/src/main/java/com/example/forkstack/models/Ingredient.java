package com.example.forkstack.models;

/**
 * Represents a single ingredient entry in a recipe
 */
public class Ingredient {
    private String name;
    private double quantity;
    private Unit unit;

    public Ingredient(String name, double quantity, Unit unit) {
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
    }

    // Getters
    public String getName() { return name; }
    public double getQuantity() { return quantity; }
    public Unit getUnit() { return unit; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setQuantity(double quantity) { this.quantity = quantity; }
    public void setUnit(Unit unit) { this.unit = unit; }
}
