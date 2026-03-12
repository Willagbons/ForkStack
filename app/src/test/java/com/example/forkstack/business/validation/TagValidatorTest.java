package com.example.forkstack.business.validation;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;


public class TagValidatorTest {


    @Test
    void validateTagName_acceptsValidPrebuiltTag() {
        TagValidator validator = new TagValidator();
        assertDoesNotThrow(() -> validator.validateTagName("Vegetarian"));
    }

    @Test
    void validateTagName_throwsOnEmptyTag() {
        TagValidator validator = new TagValidator();
        assertThrows(ValidationException.class, () -> validator.validateTagName(""));
    }

    @Test
    void validateTagName_throwsOnNullTag() {
        TagValidator validator = new TagValidator();
        assertThrows(ValidationException.class, () -> validator.validateTagName(null));
    }

    @Test
    void validateTagName_throwsOnNonPrebuiltTag() {
        TagValidator validator = new TagValidator();
        assertThrows(ValidationException.class, () -> validator.validateTagName("My Custom Tag"));
    }


    @Test
    void validateCanAddTag_acceptsWhenUnderLimit() {
        TagValidator validator = new TagValidator();
        assertDoesNotThrow(() -> validator.validateCanAddTag(Set.of(), "Vegetarian"));
    }

    @Test
    void validateCanAddTag_throwsWhenAlreadyOnRecipe() {
        TagValidator validator = new TagValidator();
        assertThrows(ValidationException.class,
                () -> validator.validateCanAddTag(Set.of("Vegetarian"), "Vegetarian"));
    }

    @Test
    void validateCanAddTag_throwsWhenAtMaxTags() {
        TagValidator validator = new TagValidator();
        Set<String> full = new HashSet<>();
        for (int i = 0; i < 10; i++) full.add("tag" + i);

        assertThrows(ValidationException.class,
                () -> validator.validateCanAddTag(full, "Vegetarian"));
    }


    @Test
    void validateCanRemoveTag_acceptsWhenTagExists() {
        TagValidator validator = new TagValidator();
        assertDoesNotThrow(() -> validator.validateCanRemoveTag(Set.of("Vegetarian"), "Vegetarian"));
    }

    @Test
    void validateCanRemoveTag_throwsWhenTagNotOnRecipe() {
        TagValidator validator = new TagValidator();
        assertThrows(ValidationException.class,
                () -> validator.validateCanRemoveTag(Set.of(), "Vegetarian"));
    }


    @Test
    void validateCanReplaceTag_acceptsValidReplacement() {
        TagValidator validator = new TagValidator();
        assertDoesNotThrow(() ->
                validator.validateCanReplaceTag(Set.of("Vegetarian"), "Vegetarian", "Vegan"));
    }

    @Test
    void validateCanReplaceTag_throwsWhenOldTagNotPresent() {
        TagValidator validator = new TagValidator();
        assertThrows(ValidationException.class, () ->
                validator.validateCanReplaceTag(Set.of(), "Vegetarian", "Vegan"));
    }

    @Test
    void validateCanReplaceTag_throwsWhenNewTagAlreadyPresent() {
        TagValidator validator = new TagValidator();
        assertThrows(ValidationException.class, () ->
                validator.validateCanReplaceTag(Set.of("Vegetarian", "Vegan"), "Vegetarian", "Vegan"));
    }
}