package com.example.forkstack.business.services;

import com.example.forkstack.business.constants.ValidationMessages;

public class ServingScaler {
    public static int scaleServings(double baseServings, double multiplier) {
        if (multiplier <= 0) {
            throw new IllegalArgumentException(ValidationMessages.MULTIPLIER_INVALID);
        }
        return (int) Math.round(baseServings * multiplier);
    }

    /**
     * Scales an ingredient amount based on a change in servings.
     * This method preserves proportionality by calculating the ratio between the target and base
     * serving sizes, intended for use when ingredient data is present and must be adjusted alongside
     * serving changes.
     *
     * @param baseAmount the original ingredient amount.
     * @param baseServings the original number of servings.
     * @param targetServings the desired number of servings.
     * @return the scaled ingredient amount.
     * @throws IllegalArgumentException if any serving value is less than or equal to zero.
     */
    public static double scaleAmount(double baseAmount, double baseServings, double targetServings) {
        if (baseServings <= 0 || targetServings <= 0) {
            throw new IllegalArgumentException(ValidationMessages.SERVINGS_INVALID);
        }
        return baseAmount * targetServings / baseServings;
    }
}
