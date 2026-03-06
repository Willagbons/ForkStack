package com.example.forkstack.business.services;

import com.example.forkstack.business.constants.TagCatalog;
import com.example.forkstack.business.validation.TagValidator;
import com.example.forkstack.models.Tag;
import com.example.forkstack.persistence.TagPersistence;

import java.util.List;

public class TagManagerImpl implements TagManager {
    private final TagPersistence tagPersistence;
    private final TagValidator tagValidator;

    public TagManagerImpl(TagPersistence tagPersistence, TagValidator tagValidator) {
        this.tagPersistence = tagPersistence;
        this.tagValidator = tagValidator;
    }

    public List<Tag> getAllTags() {
        return tagPersistence.getAllTags();
    }

    public String normalize(String rawTagName) {
        return TagCatalog.normalizeTagName(rawTagName);
    }

    public boolean isValidTagName(String rawTagName) {
        String normalized = normalize(rawTagName);
        return tagPersistence.existsByName(normalized);
    }


    public void validateTagName(String rawTagName) {
        tagValidator.validateTagName(rawTagName);
    }
}