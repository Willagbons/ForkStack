package com.example.forkstack.persistence;

import com.example.forkstack.models.Tag;

import java.util.List;

public interface TagPersistence {
    List<Tag> getAllTags();
    boolean existsByName(String tagName);
}