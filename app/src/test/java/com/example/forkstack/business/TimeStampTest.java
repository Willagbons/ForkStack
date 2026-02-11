package com.example.forkstack.business;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

import com.example.forkstack.models.Timestamps;

class TimestampsTest{

    @Test
    void constructorSetsCreatedAndUpdatedAt(){
        Timestamps timestamps = new Timestamps();

        assertNotNull(timestamps.getCreatedAt());
        assertNotNull(timestamps.getUpdatedAt());
        assertNull(timestamps.getLastViewedAt());

        assertEquals(timestamps.getCreatedAt(), timestamps.getUpdatedAt());
    }

    @Test
    void markUpdatedChangesUpdatedAt() throws InterruptedException{
        Timestamps timestamps = new Timestamps();
        LocalDateTime before = timestamps.getUpdatedAt();
        Thread.sleep(5);
        timestamps.markUpdated();
        assertTrue(timestamps.getUpdatedAt().isAfter(before));
    }

    @Test
    void markViewedSetsLastViewedAt(){
        Timestamps timestamps = new Timestamps();
        timestamps.markViewed();
        assertNotNull(timestamps.getLastViewedAt());
    }
}
