package com.example.forkstack.business.services;

import android.content.Context;

import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.models.Ingredient;
import com.google.mediapipe.tasks.genai.llminference.LlmInference;

import java.util.List;

public class LlmService {
    private final Context context;
    private LlmInference llmInference;

    private static final String MODEL_PATH = "gemma2-2b-it.task";

    private final String BASE_PROMPT = "You are a recipe assistant in a recipe collection app.\n" +
            "You only generate recipes. If the prompt is not a recipe request, respond only with: BAD_REQUEST\n" +
            "Do not add any text before or after the structured output.\n" +
            "Respond exactly in this format:\n" +
            "NAME:name\n" +
            "DESC:description\n" +
            "SERVINGS:servings\n" +
            "CALORIES:calories\n" +
            "INGREDIENTS\n" +
            "ING_NAME:name-QTY:quantity-UNIT:g|kg|cups|tsp|tbsp|l|ml|none\n" +
            "(repeat above line for each ingredient)\n" +
            "STEPS\n" +
            "STEP_DESC:description-STEP_TIME:seconds or 0 if none\n" +
            "(repeat above line for each step)\n" +
            "Do not include bullet points, numbers, or extra formatting.\n" +
            "User input: ";

    private final String MACROS_PROMPT = "You are a nutrition assistant.\n" +
            "Do not add any text before or after the structured output.\n" +
            "Estimate macros for these ingredients: %s\n" +
            "Respond exactly in this format:\n" +
            "P:protein-C:carbs-F:fat\n" +
            "Values are integers in grams. No units in the response.";

    public LlmService(Context context) {
        this.context = context.getApplicationContext();
    }

    public void initialize() {
        if (llmInference != null) return;

        LlmInference.LlmInferenceOptions options = LlmInference.LlmInferenceOptions.builder()
                .setModelPath(MODEL_PATH)
                .setMaxTokens(512)
                .build();

        llmInference = LlmInference.createFromOptions(context, options);
    }

    public String generateRecipe(String prompt) {
        if (llmInference == null) throw new IllegalStateException(ValidationMessages.LLM_NOT_INITIALIZED);
        return llmInference.generateResponse(BASE_PROMPT + prompt);
    }

    public String generateMacros(List<Ingredient> ingredients) {
        if (llmInference == null) throw new IllegalStateException(ValidationMessages.LLM_NOT_INITIALIZED);
        return llmInference.generateResponse(String.format(MACROS_PROMPT, ingredients.toString()));
    }

    public void close() {
        if (llmInference != null) {
            llmInference.close();
            llmInference = null;
        }
    }
}