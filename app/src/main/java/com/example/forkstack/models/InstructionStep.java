package com.example.forkstack.models;

/**
 * Represents one instruction step in a recipe
 * Time is stored only in minutes
 */
public class InstructionStep {
    private String description;

    public InstructionStep(String description) {
        this.description = description;
    }


    // Getters
    public String getDescription() { return description; }

    // Setters
    public void setDescription(String description) { this.description = description; }
}
