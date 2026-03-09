package com.example.forkstack.models;

import java.util.UUID;

/**
 * Represents a single ingredient entry in a recipe
 */
public class Ingredient {
    private final String id;
    private String name;
    private double quantity;
    private Unit unit;

    public Ingredient(String name, double quantity, Unit unit) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
    }

    public Ingredient withQuantity(double quantity) {
        return new Ingredient(this.name, quantity, this.unit);
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public double getQuantity() { return quantity; }
    public Unit getUnit() { return unit; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setQuantity(double quantity) { this.quantity = quantity; }
    public void setUnit(Unit unit) { this.unit = unit; }
}
