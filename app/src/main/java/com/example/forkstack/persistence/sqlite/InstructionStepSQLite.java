package com.example.forkstack.persistence.sqlite;

import android.database.Cursor;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.persistence.InstructionStepPersistence;
import com.example.forkstack.persistence.sql.InstructionStepSQL;

import java.util.ArrayList;
import java.util.List;

public class  InstructionStepSQLite implements InstructionStepPersistence {
    private final SupportSQLiteOpenHelper dbHelper;
    public InstructionStepSQLite(SupportSQLiteOpenHelper dbHelper) {
        this.dbHelper = dbHelper;
    }



    @Override
    public List<InstructionStep> getStepsForRecipe(String recipeId) {
        SupportSQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(InstructionStepSQL.GET_STEPS_BY_RECIPE,
                new Object[]{recipeId}
        );

        List<InstructionStep> steps = new ArrayList<>();
        while (cursor.moveToNext()) {
            steps.add(mapStep(cursor));
        }

        cursor.close();
        return steps;
    }

    //inserts steps into the database.
    @Override
    public void insertStep(String recipeId, int stepNumber, InstructionStep step) {
        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();
        Integer seconds = null;

        //checks if the step is timed.
        if (step instanceof TimedInstructionStep) {
            seconds = ((TimedInstructionStep) step).getSeconds();
        }

        db.execSQL(InstructionStepSQL.INSERT_STEP,
                new Object[]{
                        step.getId(),
                        recipeId,
                        stepNumber,
                        step.getDescription(),
                        seconds
                }
        );
    }



    @Override
    public void deleteStepsForRecipe(String recipeId) {
        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();
        db.execSQL(InstructionStepSQL.DELETE_STEPS_BY_RECIPE,
                new Object[]{recipeId}
        );
    }



    //maps from database to an actual object, adjusting for time conversions as well if it's a timed step.
    private InstructionStep mapStep(Cursor cursor) {
        String id = cursor.getString(cursor.getColumnIndexOrThrow(InstructionStepSQL.ID));
        String description = cursor.getString(cursor.getColumnIndexOrThrow(InstructionStepSQL.DESCRIPTION));

        int secondsIndex = cursor.getColumnIndexOrThrow(InstructionStepSQL.SECONDS);

        if (cursor.isNull(secondsIndex)) {
            return new InstructionStep(id, description);
        } else {
            int seconds = cursor.getInt(secondsIndex);
            return new TimedInstructionStep(id, description, seconds);
        }
    }
}