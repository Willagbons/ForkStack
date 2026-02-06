package com.example.forkstack.models;

/**
 * Represents one instruction step in a recipe
 * Time is stored only in minutes
 */
public class InstructionStep {
    private String description;
    private int minutes;

    public InstructionStep(String description, int minutes) {
        this.description = description;
        this.minutes = minutes;
    }


    // Getters
    public String getDescription() { return description; }
    public int getMinutes() { return minutes; }

    // Setters
    public void setDescription(String description) { this.description = description; }
    public void setMinutes(int minutes) { this.minutes = minutes; }
}
