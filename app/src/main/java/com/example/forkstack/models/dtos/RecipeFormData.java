package com.example.forkstack.models.dtos;

import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;

import java.util.List;
import java.util.Set;

public class RecipeFormData {
    private final String name;
    private final String description;
    private final String servingsStr;
    private final String caloriesStr;
    private final List<Ingredient> ingredientList;
    private final List<InstructionStep> stepList;
    private final Set<String> tagNames;
    private final String imageUri;

    public RecipeFormData(String name, String description, String servingsStr, String caloriesStr, String imageUri, List<Ingredient> ingredientList, List<InstructionStep> stepList, Set<String> tagNames) {
        this.name = name;
        this.description = description;
        this.servingsStr = servingsStr;
        this.caloriesStr = caloriesStr;
        this.imageUri = imageUri;
        this.ingredientList = ingredientList;
        this.stepList = stepList;
        this.tagNames = tagNames;
    }

    public double getServingsAsDouble() {
        return Double.parseDouble(servingsStr);
    }

    public int getCaloriesAsInt() { return Integer.parseInt(caloriesStr); }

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

    public boolean isImageRemoved() {
        return "".equals(imageUri);
    }

    public String getImageUri() {
        return isImageRemoved() ? null : imageUri;
    }
}
