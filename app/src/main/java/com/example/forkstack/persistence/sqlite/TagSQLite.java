package com.example.forkstack.persistence.sqlite;

import android.database.Cursor;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

import com.example.forkstack.models.Tag;
import com.example.forkstack.persistence.TagPersistence;
import com.example.forkstack.persistence.sql.TagSQL;

import java.util.ArrayList;
import java.util.List;

public class TagSQLite implements TagPersistence {

    private final SupportSQLiteOpenHelper dbHelper;

    public TagSQLite(SupportSQLiteOpenHelper dbHelper) {
        this.dbHelper = dbHelper;
    }


    /**
     * Queries all tags then iterates the produced cursor to add to a list that can return every tag
     * in the database.
     * @return list of tags pulled from the databse.
     */
    @Override
    public List<Tag> getAllTags() {
        SupportSQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(TagSQL.GET_ALL_TAGS);
        List<Tag> tags = new ArrayList<>();

        while (cursor.moveToNext()) {
            String name = cursor.getString(
                    cursor.getColumnIndexOrThrow(TagSQL.NAME)
            );
            tags.add(new Tag(name));
        }

        cursor.close();
        return tags;
    }


}