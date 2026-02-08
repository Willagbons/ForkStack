package com.example.forkstack.models;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class TimeStamp{
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastViewedAt;

    public TimeStamp(){
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
        this.lastViewedAt = null;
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
