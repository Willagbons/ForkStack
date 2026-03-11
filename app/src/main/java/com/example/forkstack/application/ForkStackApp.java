package com.example.forkstack.application;

import android.app.Application;

public class ForkStackApp extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        DatabaseManager.initialize(this);
    }
}