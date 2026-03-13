package com.example.forkstack.models;

import java.util.UUID;

/**
 * Represents one instruction step in a recipe
 * Time is stored only in minutes
 */
public class InstructionStep {
    private final String id;
    private String description;

    public InstructionStep(String description) {
        this.id = UUID.randomUUID().toString();
        this.description = description;
    }

    public InstructionStep(String id, String description) {
        this.id = id;
        this.description = description;
    }


    // Getters
    public String getId() { return id; }
    public String getDescription() { return description; }

    // Setters
    public void setDescription(String description) { this.description = description; }
}
