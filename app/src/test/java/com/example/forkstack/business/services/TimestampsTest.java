package com.example.forkstack.business.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.forkstack.models.Timestamps;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
/**
 * Unit tests for {@link Timestamps}.
 *
 * These tests verify that the Timestamps class correctly initializes
 * and updates created, updated, and last viewed timestamps
 * throughout a recipe's life.
 */

public class TimestampsTest {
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
