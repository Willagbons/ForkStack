package com.example.forkstack.persistence.fake;

import com.example.forkstack.business.constants.TagCatalog;
import com.example.forkstack.models.Tag;
import com.example.forkstack.persistence.TagPersistence;

import java.util.ArrayList;
import java.util.List;

public class TagPersistenceStub implements TagPersistence {

    public List<Tag> getAllTags() {
        List<Tag> tags = new ArrayList<>();
        for (String name : TagCatalog.PREBUILT_TAGS) {
            tags.add(new Tag(name));
        }
        return tags;
    }

    public boolean existsByName(String tagName) {
        return TagCatalog.isPrebuiltTag(tagName);
    }
}