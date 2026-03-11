package com.example.forkstack.models;

public class TimedInstructionStep extends InstructionStep {
    private int seconds;

    public TimedInstructionStep(String description, int seconds) {
        super(description);
        this.seconds = seconds;
    }

    public TimedInstructionStep(String id, String description, int seconds) {
        super(id, description);
        this.seconds = seconds;
    }

    // Getters
    public int getSeconds() { return this.seconds; }

    // Setters
    public void setSeconds(int seconds) { this.seconds = seconds; }
}
