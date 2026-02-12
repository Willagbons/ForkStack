package com.example.forkstack.business.services;

public class ServingScalerImpl implements ServingScaler {

    public static int scaleServings(int baseServings, double multiplier){
        if(multiplier <= 0){
            throw new IllegalArgumentException("multiplier's must be positive");
        }
        return (int)Math.round(baseServings * multiplier);
    }
    public static double scaleAmount(double baseAmount, int baseServings, int targetServings) {
        if (baseServings <= 0 || targetServings <= 0) {
            throw new IllegalArgumentException("Servings must be positive");
        }
        return baseAmount * ((double) targetServings / baseServings);
    }
}
