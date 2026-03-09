package com.example.forkstack.application;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

import com.example.forkstack.persistence.sql.UserSQL;
import com.example.forkstack.persistence.sql.RecipeSQL;
import com.example.forkstack.persistence.sql.IngredientSQL;
import com.example.forkstack.persistence.sql.InstructionStepSQL;

public class DatabaseCallback extends SupportSQLiteOpenHelper.Callback {

    public DatabaseCallback() {
        super(1);
    }

    @Override
    public void onCreate(SupportSQLiteDatabase db) {

        //Create tables
        db.execSQL(UserSQL.CREATE_TABLE);
        db.execSQL(RecipeSQL.CREATE_TABLE);
        db.execSQL(IngredientSQL.CREATE_TABLE);
        db.execSQL(InstructionStepSQL.CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SupportSQLiteDatabase db, int oldVersion, int newVersion) {

        //Drop tables
        db.execSQL("DROP TABLE IF EXISTS instruction_steps");
        db.execSQL("DROP TABLE IF EXISTS ingredients");
        db.execSQL("DROP TABLE IF EXISTS recipes");
        db.execSQL("DROP TABLE IF EXISTS users");

        onCreate(db);
    }
}