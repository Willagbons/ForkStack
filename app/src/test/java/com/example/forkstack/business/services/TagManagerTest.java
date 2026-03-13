package com.example.forkstack.business.services;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.example.forkstack.business.constants.TagCatalog;
import com.example.forkstack.models.Tag;
import com.example.forkstack.persistence.TagPersistence;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class TagManagerTest {
    private TagManagerImpl tagManager;
    private TagPersistence mockTagPersistence;

    @BeforeEach
    void setup() {
        mockTagPersistence = mock(TagPersistence.class);
        tagManager = new TagManagerImpl(mockTagPersistence);
    }

    @Test
    void getAllTags_returnsWhatPersistenceReturns() {
        List<Tag> expected = TagCatalog.PREBUILT_TAGS.stream()
                .map(Tag::new)
                .toList();

        when(mockTagPersistence.getAllTags()).thenReturn(expected);

        List<Tag> result = tagManager.getAllTags();

        assertNotNull(result);
        assertEquals(expected.size(), result.size());
    }

    @Test
    void getAllTags_returnsEmptyListWhenPersistenceReturnsEmpty() {
        when(mockTagPersistence.getAllTags()).thenReturn(List.of());

        List<Tag> result = tagManager.getAllTags();

        assertNotNull(result);
        assertEquals(0, result.size());
    }

    @Test
    void normalize_trimsWhitespace() {
        assertEquals("Vegetarian", tagManager.normalize("  Vegetarian  "));
    }

    @Test
    void normalize_nullReturnsEmptyString() {
        assertEquals("", tagManager.normalize(null));
    }
}

