package com.example.forkstack.business.services;

import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.TimedInstructionStep;

import java.util.Locale;

public class RecipeFormatter {

    private RecipeFormatter() { }

    public static String formatIngredient(Ingredient ing) {
        String unit = ing.getUnit().toString() + " ";
        if (unit.equals("none ")) {
            unit = "";
        }
        return formatQuantity(ing.getQuantity()) + " " + unit + ing.getName();
    }

    public static String formatQuantity(double qty) {
        if (qty == Math.floor(qty)) return String.valueOf((int) qty);
        return String.format(Locale.getDefault(), "%.1f", qty);
    }

    public static String formatTime(TimedInstructionStep step) {
        int sec = step.getSeconds();
        int min = sec / 60;
        int remainingSec = sec % 60;

        if (min == 0) return remainingSec + "s";
        return min + "m " + remainingSec + "s";
    }
}