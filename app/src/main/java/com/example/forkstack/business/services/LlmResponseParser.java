package com.example.forkstack.business.services;

import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Macros;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.Unit;
import com.example.forkstack.models.dtos.RecipeRequest;

import java.util.ArrayList;
import java.util.List;

public class LlmResponseParser {
    private LlmResponseParser() {}

    public static Recipe parseRecipe(String userId, String response) {
        if (response == null || response.trim().equals("BAD_REQUEST")) return null;

        String name = null;
        String description = null;
        String servingsStr = null;
        String caloriesStr = null;
        List<Ingredient> ingredients = new ArrayList<>();
        List<InstructionStep> steps = new ArrayList<>();

        String[] lines = response.trim().split("\n");
        String section = null;

        for (String line : lines) {
            if (line.startsWith("NAME:")) {
                name = line.substring(5).trim();
            } else if (line.startsWith("DESC:")) {
                description = line.substring(5).trim();
            } else if (line.startsWith("SERVINGS:")) {
                servingsStr = line.substring(9).trim();
            } else if (line.startsWith("CALORIES:")) {
                caloriesStr = line.substring(9).trim();
            } else if (line.equals("INGREDIENTS:")) {
                section = "INGREDIENTS";
            } else if (line.equals("STEPS:")) {
                section = "STEPS";
            } else if ("INGREDIENTS".equals(section) && line.startsWith("ING_NAME:")) {
                Ingredient ingredient = parseIngredient(line);
                if (ingredient != null) ingredients.add(ingredient);
            } else if ("STEPS".equals(section) && line.startsWith("STEP_DESC:")) {
                InstructionStep step = parseStep(line);
                if (step != null) steps.add(step);
            }
        }

        if (servingsStr == null) throw new IllegalStateException(ValidationMessages.INTERNAL_ERROR);
        if (caloriesStr == null) throw new IllegalStateException(ValidationMessages.INTERNAL_ERROR);

        RecipeRequest req = new RecipeRequest(userId, name, description, Double.parseDouble(servingsStr), Integer.parseInt(caloriesStr));
        return new Recipe(req);
    }

    private static Ingredient parseIngredient(String line) {
        try {
            String ingName = extractValue(line, "ING_NAME:", "-QTY:");
            String qty = extractValue(line, "QTY:", "-UNIT:");
            String unitStr = extractAfter(line, "UNIT:");
            Unit unit = parseUnit(unitStr);

            return new Ingredient(ingName, Double.parseDouble(qty), unit);
        } catch (Exception e) {
            // No need to handle exceptions here, since we do not know or care what
            // exceptions could be thrown because of the LLMs response.
            return null;
        }
    }

    private static Unit parseUnit(String value) {
        if (value == null) return Unit.NONE;
        switch (value.trim().toLowerCase()) {
            case "g":    return Unit.GRAMS;
            case "kg":   return Unit.KILOGRAMS;
            case "cups": return Unit.CUPS;
            case "tsp":  return Unit.TEASPOONS;
            case "tbsp": return Unit.TABLESPOONS;
            case "l":    return Unit.LITERS;
            case "ml":   return Unit.MILLILITERS;
            default:     return Unit.NONE;
        }
    }

    private static InstructionStep parseStep(String line) {
        try {
            String desc = extractValue(line, "STEP_DESC:", "-STEP_TIME:");
            String timeStr = extractAfter(line, "STEP_TIME:");
            int seconds = Integer.parseInt(timeStr.trim());

            if (seconds > 0) return new TimedInstructionStep(desc, seconds);
            return new InstructionStep(desc);
        } catch (Exception e) {
            return null;
        }
    }

    public static Macros parseMacros(String response) {
        if (response == null || response.trim().isEmpty()) return null;

        try {
            String line = response.trim().split("\n")[0].trim();
            int protein = Integer.parseInt(extractValue(line, "P:", "-C:"));
            int carbs   = Integer.parseInt(extractValue(line, "C:", "-F:"));
            int fat     = Integer.parseInt(extractAfter(line, "F:"));

            return new Macros(protein, carbs, fat);
        } catch (Exception e) {
            return null;
        }
    }

    private static String extractValue(String line, String startToken, String endToken) {
        int start = line.indexOf(startToken) + startToken.length();
        int end = line.indexOf(endToken, start);
        return line.substring(start, end).trim();
    }

    private static String extractAfter(String line, String token) {
        int start = line.indexOf(token) + token.length();
        return line.substring(start).trim();
    }
}
