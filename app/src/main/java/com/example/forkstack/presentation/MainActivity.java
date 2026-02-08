package com.example.forkstack.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.forkstack.R;
import com.example.forkstack.business.services.UserServiceImpl;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.models.dtos.LoginRequest;
import com.example.forkstack.models.dtos.RegisterRequest;
import com.example.forkstack.persistence.fake.FakeUserRepository;

import javax.xml.validation.Validator;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // Send the user straight to the register screen.
        Intent intent = new Intent(this, RegisterActivity.class);

        startActivity(intent);
        finish();
    }
}