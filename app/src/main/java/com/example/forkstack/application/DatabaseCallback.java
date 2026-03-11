package com.example.forkstack.application;

import androidx.annotation.NonNull;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

import com.example.forkstack.business.constants.TagCatalog;
import com.example.forkstack.persistence.sql.TagSQL;
import com.example.forkstack.persistence.sql.UserSQL;
import com.example.forkstack.persistence.sql.RecipeSQL;
import com.example.forkstack.persistence.sql.IngredientSQL;
import com.example.forkstack.persistence.sql.InstructionStepSQL;

public class DatabaseCallback extends SupportSQLiteOpenHelper.Callback {

    private static final int DB_VERSION = 4;

    public DatabaseCallback() {
        super(DB_VERSION);
    }

    @Override
    public void onCreate(@NonNull SupportSQLiteDatabase db) {
        db.execSQL("PRAGMA foreign_keys = ON;");

        //Create tables
        db.execSQL(UserSQL.CREATE_TABLE);
        db.execSQL(RecipeSQL.CREATE_TABLE);
        db.execSQL(IngredientSQL.CREATE_TABLE);
        db.execSQL(InstructionStepSQL.CREATE_TABLE);
        db.execSQL(TagSQL.CREATE_TAG_TABLE);
        db.execSQL(TagSQL.CREATE_RECIPE_TAG_TABLE);

        //creates a set of automade tags
        seedTags(db);
    }

    @Override
    public void onUpgrade(@NonNull SupportSQLiteDatabase db, int oldVersion, int newVersion) {

        //Drop tables
        db.execSQL("DROP TABLE IF EXISTS recipe_tags");
        db.execSQL("DROP TABLE IF EXISTS tags");
        db.execSQL("DROP TABLE IF EXISTS instruction_steps");
        db.execSQL("DROP TABLE IF EXISTS ingredients");
        db.execSQL("DROP TABLE IF EXISTS recipes");
        db.execSQL("DROP TABLE IF EXISTS users");

        onCreate(db);
    }

    private void seedTags(SupportSQLiteDatabase db) {

        for (String tag : TagCatalog.PREBUILT_TAGS) {
            db.execSQL(
                    "INSERT OR IGNORE INTO tags (name) VALUES (?)",
                    new Object[]{tag}
            );
        }
    }
}