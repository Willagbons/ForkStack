package com.example.forkstack.integration;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.forkstack.application.AppServices;
import com.example.forkstack.business.constants.TagCatalog;
import com.example.forkstack.business.services.TagManager;
import com.example.forkstack.models.Tag;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RunWith(AndroidJUnit4.class)
public class TagManagerSQLiteIntegrationTest extends BaseSQLiteIntegrationTest {

    private TagManager tagManager;

    @Before
    public void initServices() {
        tagManager = AppServices.getTagManager();
    }

    @Test
    public void testTagsLoaded_WhenDatabaseInitialized_ThenPrebuiltTagsExist() {
        List<Tag> tags = tagManager.getAllTags();

        assertNotNull(tags);
        assertFalse(tags.isEmpty());

        Set<String> tagNames = tags.stream()
                .map(Tag::getName)
                .collect(Collectors.toSet());

        assertTrue(tagNames.contains("Vegetarian"));
        assertTrue(tagNames.contains("Vegan"));
        assertTrue(tagNames.contains("High-Calorie"));
    }

    @Test
    public void testAllPrebuiltTagsAvailable_WhenFetchedFromSQLite_ThenReturnedTagsMatchCatalog() {
        List<Tag> tags = tagManager.getAllTags();

        assertNotNull(tags);

        Set<String> actualTagNames = tags.stream()
                .map(Tag::getName)
                .collect(Collectors.toSet());

        for (String expectedTag : TagCatalog.PREBUILT_TAGS) {
            assertTrue(actualTagNames.contains(expectedTag));
        }

        assertTrue(actualTagNames.size() >= TagCatalog.PREBUILT_TAGS.size());
    }
}