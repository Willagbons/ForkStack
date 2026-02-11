package com.example.forkstack.business.services;

/**
 * this class provides logic for scaling recipe servings and ingredient amounts.
 *
 * this class is intentionally stateless and exposes only pure functions.it does not modify recipe
 * objects directly, instead, it calculates scaled values so callers can decide whether to preview
 * or commit changes. This is to avoid any permanant unwanted changes, likwise with recipe methods
 * the serving sizes can later be changed.
 */
public class ServingScalerImpl implements ServingScaler {

    /**calculates the new serving count by applying a multiplier to a base serving count
     *
     * @param baseServings the original number of servings
     * @param multiplier multiplier the factor by which to scale serving
     * @return scaled serving rounded to the nearest integer
     * @throws IllegalArgumentException if multiplier is less than or equal to zero
     */
    public static int scaleServings(int baseServings, double multiplier){
        if(multiplier <= 0){
            throw new IllegalArgumentException("multiplier's must be positive");
        }
        return (int)Math.round(baseServings * multiplier);
    }
    /**
     * Scales an ingredient amount based on a change in servings.
     *
     * This method preserves proportionality by calculating the ratio between the target and base
     * serving sizes, intended for use when ingredient data is present and must be adjusted alongside
     * serving changes.
     *
     * @param baseAmount the original ingredient amount
     * @param baseServings the original number of servings
     * @param targetServings the desired number of servings
     * @return the scaled ingredient amount
     * @throws IllegalArgumentException if any serving value is less than or equal to zero
     */
    public static double scaleAmount(double baseAmount, int baseServings, int targetServings) {
        if (baseServings <= 0 || targetServings <= 0) {
            throw new IllegalArgumentException("Servings must be positive");
        }
        return baseAmount * ((double) targetServings / baseServings);
    }
}
