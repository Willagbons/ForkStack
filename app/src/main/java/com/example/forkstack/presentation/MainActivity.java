package com.example.forkstack.presentation;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.forkstack.application.DatabaseManager;
import com.example.forkstack.presentation.activities.RegisterActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        DatabaseManager.initialize(this);

        startActivity(new Intent(this, RegisterActivity.class));
        finish();
    }
}