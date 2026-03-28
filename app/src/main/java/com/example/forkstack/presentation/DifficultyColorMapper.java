package com.example.forkstack.presentation;

import com.example.forkstack.R;
import com.example.forkstack.models.Difficulty;

public class DifficultyColorMapper {
    private DifficultyColorMapper() {}

    public static int getBgColorRes(Difficulty difficulty) {
        if (difficulty == null) return R.color.accent;
        switch (difficulty) {
            case BEGINNER: return R.color.difficulty_beginner_bg;
            case EASY:     return R.color.difficulty_easy_bg;
            case MEDIUM:   return R.color.difficulty_medium_bg;
            case HARD:     return R.color.difficulty_hard_bg;
            case EXPERT:   return R.color.difficulty_expert_bg;
            default:       return R.color.accent;
        }
    }

    public static int getTextColorRes(Difficulty difficulty) {
        if (difficulty == null) return R.color.accent;
        switch (difficulty) {
            case BEGINNER: return R.color.difficulty_beginner_text;
            case EASY:     return R.color.difficulty_easy_text;
            case MEDIUM:   return R.color.difficulty_medium_text;
            case HARD:     return R.color.difficulty_hard_text;
            case EXPERT:   return R.color.difficulty_expert_text;
            default:       return R.color.accent;
        }
    }
}
