package com.example.forkstack.presentation;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.forkstack.application.DatabaseManager;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);


        DatabaseManager.initialize(this);
        // Send the user straight to the register screen.
        Intent intent = new Intent(this, RegisterActivity.class);

        startActivity(intent);
        finish();
    }
}