package com.example.forkstack.business.validation;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.example.forkstack.models.Timestamps;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

public class TimestampsValidatorTest {

    @Test
    void validate_acceptsValidTimestamps() {
        TimestampsValidator validator = new TimestampsValidator();
        Timestamps timestamps = new Timestamps();
        assertDoesNotThrow(() -> validator.validate(timestamps));
    }

    @Test
    void validate_throwsOnNullTimestamps() {
        TimestampsValidator validator = new TimestampsValidator();
        assertThrows(IllegalArgumentException.class, () -> validator.validate(null));
    }

    @Test
    void validate_throwsOnNullCreatedAt() {
        TimestampsValidator validator = new TimestampsValidator();
        Timestamps mockTimestamps = mock(Timestamps.class);
        when(mockTimestamps.getCreatedAt()).thenReturn(null);
        when(mockTimestamps.getUpdatedAt()).thenReturn(LocalDateTime.now());

        assertThrows(IllegalArgumentException.class, () -> validator.validate(mockTimestamps));
    }

    @Test
    void validate_throwsOnNullUpdatedAt() {
        TimestampsValidator validator = new TimestampsValidator();
        Timestamps mockTimestamps = mock(Timestamps.class);
        when(mockTimestamps.getCreatedAt()).thenReturn(LocalDateTime.now());
        when(mockTimestamps.getUpdatedAt()).thenReturn(null);

        assertThrows(IllegalArgumentException.class, () -> validator.validate(mockTimestamps));
    }

    @Test
    void validate_throwsWhenUpdatedAtIsBeforeCreatedAt() {
        TimestampsValidator validator = new TimestampsValidator();
        Timestamps mockTimestamps = mock(Timestamps.class);
        LocalDateTime now = LocalDateTime.now();
        when(mockTimestamps.getCreatedAt()).thenReturn(now);
        when(mockTimestamps.getUpdatedAt()).thenReturn(now.minusSeconds(1));
        when(mockTimestamps.getLastViewedAt()).thenReturn(null);

        assertThrows(IllegalArgumentException.class, () -> validator.validate(mockTimestamps));
    }

    @Test
    void validate_throwsWhenLastViewedAtIsBeforeCreatedAt() {
        TimestampsValidator validator = new TimestampsValidator();
        Timestamps mockTimestamps = mock(Timestamps.class);
        LocalDateTime now = LocalDateTime.now();
        when(mockTimestamps.getCreatedAt()).thenReturn(now);
        when(mockTimestamps.getUpdatedAt()).thenReturn(now.plusSeconds(1));
        when(mockTimestamps.getLastViewedAt()).thenReturn(now.minusSeconds(1));

        assertThrows(IllegalArgumentException.class, () -> validator.validate(mockTimestamps));
    }

    @Test
    void validate_acceptsNullLastViewedAt() {
        TimestampsValidator validator = new TimestampsValidator();
        Timestamps mockTimestamps = mock(Timestamps.class);
        LocalDateTime now = LocalDateTime.now();
        when(mockTimestamps.getCreatedAt()).thenReturn(now);
        when(mockTimestamps.getUpdatedAt()).thenReturn(now.plusSeconds(1));
        when(mockTimestamps.getLastViewedAt()).thenReturn(null);

        assertDoesNotThrow(() -> validator.validate(mockTimestamps));
    }

    @Test
    void validate_acceptsLastViewedAtAfterCreatedAt() {
        TimestampsValidator validator = new TimestampsValidator();
        Timestamps mockTimestamps = mock(Timestamps.class);
        LocalDateTime now = LocalDateTime.now();
        when(mockTimestamps.getCreatedAt()).thenReturn(now);
        when(mockTimestamps.getUpdatedAt()).thenReturn(now.plusSeconds(1));
        when(mockTimestamps.getLastViewedAt()).thenReturn(now.plusSeconds(2));

        assertDoesNotThrow(() -> validator.validate(mockTimestamps));
    }
}