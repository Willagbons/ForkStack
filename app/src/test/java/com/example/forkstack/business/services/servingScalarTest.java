package com.example.forkstack.business.services;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import com.example.forkstack.business.ServingScaler;

public class servingScalarTest{

    //scale serving test
    @Test
    void scaleServingsValidMultiplierScalesCorrectly(){
        int result = com.example.forkstack.business.ServingScaler.scaleServings(4, 2.0);
        assertEquals(8, result);
    }

    @Test
    void scaleServingsFractionalMultiplierRoundsToNearestInt(){
        int result = com.example.forkstack.business.ServingScaler.scaleServings(3, 1.5);
        assertEquals(5, result);
    }

    @Test
    void scaleServingsMultiplierLessThanOrEqualToZeroThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> com.example.forkstack.business.ServingScaler.scaleServings(4, 0));
        assertThrows(IllegalArgumentException.class, () -> com.example.forkstack.business.ServingScaler.scaleServings(4, -1.0));
    }


    //scale amount testin:

    @Test
    void scaleAmountIncreaseServingsScalesProportionally(){
        double result = com.example.forkstack.business.ServingScaler.scaleAmount(200.0, 4, 8);
        assertEquals(400.0, result);
    }

    @Test
    void scaleAmountDecreaseServingsScalesProportionally(){
        double result = com.example.forkstack.business.ServingScaler.scaleAmount(200.0, 4, 2);
        assertEquals(100.0, result);
    }

    @Test
    void scaleAmountSameServingsReturnsSameAmount(){
        double result = com.example.forkstack.business.ServingScaler.scaleAmount(150.0, 3, 3);
        assertEquals(150.0, result);
    }

    @Test
    void scaleAmountInvalidServingsThrowsException(){
        assertThrows(IllegalArgumentException.class, () -> com.example.forkstack.business.ServingScaler.scaleAmount(100.0, 0, 2));
        assertThrows(IllegalArgumentException.class, () -> com.example.forkstack.business.ServingScaler.scaleAmount(100.0, 2, 0));
        assertThrows(IllegalArgumentException.class, () -> ServingScaler.scaleAmount(100.0, -1, 2));
    }
}
