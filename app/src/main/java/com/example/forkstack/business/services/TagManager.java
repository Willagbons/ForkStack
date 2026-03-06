package com.example.forkstack.business.services;

import com.example.forkstack.models.Tag;
import java.util.List;

public interface TagManager {
    List<Tag> getAllTags();
    String normalize(String rawTagName);
    boolean isValidTagName(String rawTagName);
}