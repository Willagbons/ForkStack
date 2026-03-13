package com.example.forkstack.integration;

import android.content.Context;

import androidx.test.core.app.ApplicationProvider;

import com.example.forkstack.application.AppServices;
import com.example.forkstack.application.DatabaseManager;

import org.junit.After;
import org.junit.Before;

public abstract class BaseSQLiteIntegrationTest {

    protected Context context;
    protected static final String DB_NAME = "forkstack.db";

    @Before
    public void setUp() {
        context = ApplicationProvider.getApplicationContext();

        context.deleteDatabase(DB_NAME);
        AppServices.reset();
        DatabaseManager.reset();
        DatabaseManager.initialize(context);
    }

    @After
    public void tearDown() {
        AppServices.reset();
        DatabaseManager.reset();
        context.deleteDatabase(DB_NAME);
    }
}