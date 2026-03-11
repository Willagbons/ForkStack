package com.example.forkstack.persistence.sqlite;

import android.database.Cursor;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

import com.example.forkstack.models.Tag;
import com.example.forkstack.persistence.TagPersistence;
import com.example.forkstack.persistence.sql.TagSQL;

import java.util.*;

public class TagSQLite implements TagPersistence {

    private final SupportSQLiteOpenHelper dbHelper;

    public TagSQLite(SupportSQLiteOpenHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    @Override
    public List<Tag> getAllTags() {

        SupportSQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(TagSQL.GET_ALL_TAGS);

        List<Tag> tags = new ArrayList<>();

        while (cursor.moveToNext()) {

            String name = cursor.getString(
                    cursor.getColumnIndexOrThrow("name")
            );

            tags.add(new Tag(name));
        }

        cursor.close();

        return tags;
    }

    @Override
    public boolean existsByName(String tagName) {

        SupportSQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                "SELECT name FROM tags WHERE name = ?",
                new Object[]{tagName}
        );

        boolean exists = cursor.moveToFirst();

        cursor.close();

        return exists;
    }
}