package com.example.forkstack.models;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

public class Timestamps {
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastViewedAt;

    public Timestamps() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
        this.lastViewedAt = null;
    }

    // Used when loading from database
    public Timestamps(long createdAt, long updatedAt, Long lastViewedAt) {
        this.createdAt = LocalDateTime.ofEpochSecond(createdAt, 0, ZoneOffset.UTC);
        this.updatedAt = LocalDateTime.ofEpochSecond(updatedAt, 0, ZoneOffset.UTC);

        if (lastViewedAt != null) {
            this.lastViewedAt = LocalDateTime.ofEpochSecond(lastViewedAt, 0, ZoneOffset.UTC);
        } else {
            this.lastViewedAt = null;
        }
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public LocalDateTime getUpdatedAt(){
        return updatedAt;
    }

    public LocalDateTime getLastViewedAt(){
        return lastViewedAt;
    }

    public void markUpdated(){
        this.updatedAt = LocalDateTime.now();
    }

    public void markViewed(){
        this.lastViewedAt = LocalDateTime.now();
    }


}
