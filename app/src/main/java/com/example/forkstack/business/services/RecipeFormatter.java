package com.example.forkstack.business.services;

import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.Unit;

import java.util.Locale;

public class RecipeFormatter {

    private RecipeFormatter() { }

    public static String formatIngredient(Ingredient ing) {
        String unit = ing.getUnit().toString() + " ";
        if (unit.equals(Unit.NONE + " ")) {
            unit = "";
        }
        return formatQuantity(ing.getQuantity()) + " " + unit + ing.getName();
    }

    public static String formatQuantity(double qty) {
        if (qty == Math.floor(qty)) return String.valueOf((int) qty);
        return String.format(Locale.getDefault(), "%.1f", qty);
    }

    public static String formatTime(int totalSeconds) {
        int min = totalSeconds / 60;
        int sec = totalSeconds % 60;

        if (min == 0) return sec + "s";
        if (sec == 0) return min + "m";

        return String.format(Locale.US, "%dm %ds", min, sec);
    }
}