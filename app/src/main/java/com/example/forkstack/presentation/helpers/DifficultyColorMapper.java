package com.example.forkstack.presentation.helpers;

import com.example.forkstack.R;
import com.example.forkstack.models.Difficulty;

public class DifficultyColorMapper {
    private DifficultyColorMapper() {}

    public static int getBgColorRes(Difficulty difficulty) {
        if (difficulty == null) return R.color.accent;
        return switch (difficulty) {
            case BEGINNER -> R.color.difficulty_beginner_bg;
            case EASY -> R.color.difficulty_easy_bg;
            case MEDIUM -> R.color.difficulty_medium_bg;
            case HARD -> R.color.difficulty_hard_bg;
            case EXPERT -> R.color.difficulty_expert_bg;
            default -> R.color.accent;
        };
    }

    public static int getTextColorRes(Difficulty difficulty) {
        if (difficulty == null) return R.color.accent;
        return switch (difficulty) {
            case BEGINNER -> R.color.difficulty_beginner_text;
            case EASY -> R.color.difficulty_easy_text;
            case MEDIUM -> R.color.difficulty_medium_text;
            case HARD -> R.color.difficulty_hard_text;
            case EXPERT -> R.color.difficulty_expert_text;
            default -> R.color.accent;
        };
    }
}
