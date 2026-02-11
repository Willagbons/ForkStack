package com.example.forkstack.presentation;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // Send the user straight to the register screen.
        Intent intent = new Intent(this, DashboardActivity.class);

        startActivity(intent);
        finish();
    }
}