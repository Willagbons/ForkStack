package com.example.forkstack.business.validation;

import com.example.forkstack.business.constants.TagCatalog;
import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.business.constants.ValidationRules;

import java.util.Set;

public class TagValidator {

    public void validateTagName(String rawTagName) {
        String normalized = TagCatalog.normalizeTagName(rawTagName);

        if (normalized.isEmpty()) {
            throw new ValidationException(ValidationMessages.TAG_REQUIRED);
        }

        if (!TagCatalog.isPrebuiltTag(normalized)) {
            throw new ValidationException(ValidationMessages.TAG_NOT_PREBUILT);
        }
    }

    public void validateCanAddTag(Set<String> existingTags, String normalizedTagName) {
        if (existingTags.size() >= ValidationRules.MAX_TAGS_PER_RECIPE) {
            throw new ValidationException(ValidationMessages.TOO_MANY_TAGS);
        }
        if (existingTags.contains(normalizedTagName)) {
            throw new ValidationException(ValidationMessages.TAG_ALREADY_ON_RECIPE);
        }
    }

    public void validateCanRemoveTag(Set<String> existingTags, String normalizedTagName) {
        if (!existingTags.contains(normalizedTagName)) {
            throw new ValidationException(ValidationMessages.TAG_NOT_ON_RECIPE);
        }
    }

    public void validateCanReplaceTag(Set<String> existingTags, String oldTag, String newTag) {
        if (!existingTags.contains(oldTag)) {
            throw new ValidationException(ValidationMessages.TAG_NOT_ON_RECIPE);
        }
        if (existingTags.contains(newTag)) {
            throw new ValidationException(ValidationMessages.TAG_ALREADY_ON_RECIPE);
        }
    }
}