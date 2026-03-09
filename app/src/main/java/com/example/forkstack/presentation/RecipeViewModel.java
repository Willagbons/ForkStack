package com.example.forkstack.presentation;

import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;

import java.util.List;
import java.util.Set;

public class RecipeViewModel {
    private final String name;
    private final String description;
    private final String servingsStr;
    private final List<Ingredient> ingredientList;
    private final List<InstructionStep> stepList;
    private final Set<String> tagNames;

    public RecipeViewModel(String name, String description, String servingsStr, List<Ingredient> ingredientList, List<InstructionStep> stepList, Set<String> tagNames) {
        this.name = name;
        this.description = description;
        this.servingsStr = servingsStr;
        this.ingredientList = ingredientList;
        this.stepList = stepList;
        this.tagNames = tagNames;
    }

    public double getServingsAsDouble() {
        return Double.parseDouble(servingsStr);
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public List<Ingredient> getIngredientList() {
        return this.ingredientList;
    }

    public List<InstructionStep> getStepList() {
        return this.stepList;
    }

    public Set<String> getTagNames(){
        return tagNames;
    }
}
