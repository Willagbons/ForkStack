package com.example.forkstack.business.services;

import android.content.Context;

import com.example.forkstack.business.validation.RecipeValidator;
import com.example.forkstack.models.Difficulty;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.google.mediapipe.tasks.genai.llminference.LlmInference;

import java.util.List;

public class LlmService {
    private final Context context;
    private LlmInference inference;

    private final String BASE_PROMPT = "You are a recipe assistant in a recipe collection app.\n" +
            "You only generate recipes. If the prompt is not a recipe request, respond only with: BAD_REQUEST\n" +
            "Do not add any text before or after the structured output.\n" +
            "Respond exactly in this format:\n" +
            "NAME:name\n" +
            "DESC:description\n" +
            "INGREDIENTS\n" +
            "ING_NAME:name-QTY:quantity-UNIT:unit\n" +
            "(repeat above line for each ingredient)\n" +
            "STEPS\n" +
            "STEP_DESC:description-STEP_TIME:seconds or 0 if none\n" +
            "(repeat above line for each step)\n" +
            "Do not include bullet points, numbers, or extra formatting.";

    public LlmService(Context context, RecipeValidator recipeValidator) {
        this.context = context.getApplicationContext();
    }

    public void initialize() {
        if (inference != null) return;

        LlmInference.LlmInferenceOptions options = LlmInference.LlmInferenceOptions.builder()
                .setModelPath(context.getFilesDir() + "/models/gemma2b_int4.bin")
                .setMaxTokens(1024)
                .setMaxTopK(40)
                .build();

        inference = LlmInference.createFromOptions(context, options);
    }

    public String generate(String prompt) {
        if (inference == null) throw new IllegalStateException("LlmService not initialized.");
        return inference.generateResponse(prompt);
    }

    public void close() {
        if (inference != null) {
            inference.close();
            inference = null;
        }
    }
}
