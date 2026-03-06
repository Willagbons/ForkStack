package com.example.forkstack.application;

import android.content.Context;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;

public class DatabaseManager {

    private static SupportSQLiteDatabase database;

    public static void initialize(Context context) {

        SupportSQLiteOpenHelper.Configuration config =
                SupportSQLiteOpenHelper.Configuration.builder(context)
                        .name("forkstack.db")
                        .callback(new DatabaseCallback())
                        .build();

        SupportSQLiteOpenHelper helper =
                new FrameworkSQLiteOpenHelperFactory().create(config);

        database = helper.getWritableDatabase();
    }

    public static SupportSQLiteDatabase getDatabase() {
        return database;
    }
}