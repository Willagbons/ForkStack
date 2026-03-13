package com.example.forkstack.application;

import android.content.Context;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;

public class DatabaseManager {

    private static SupportSQLiteOpenHelper helper;

    public static void initialize(Context context) {

        SupportSQLiteOpenHelper.Configuration config =
                SupportSQLiteOpenHelper.Configuration.builder(context)
                        .name("forkstack.db")
                        .callback(new DatabaseCallback())
                        .build();

        helper = new FrameworkSQLiteOpenHelperFactory().create(config);

        //Ensure database is created
        helper.getWritableDatabase();
    }

    public static SupportSQLiteOpenHelper getHelper() {
        return helper;
    }

    public static SupportSQLiteDatabase getDatabase() {
        return helper.getWritableDatabase();
    }

    public static void reset() {
        if (helper != null) {
            helper.close();
            helper = null;
        }
    }
}