package com.example.forkstack.presentation.activities;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.forkstack.R;
import com.example.forkstack.application.AppServices;
import com.example.forkstack.business.services.UserService;
import com.example.forkstack.models.User;
import com.example.forkstack.models.dtos.LoginRequest;
import com.example.forkstack.models.dtos.RegisterRequest;

public class RegisterActivity extends AppCompatActivity {

    private UserService userService;

    private LinearLayout registerForm;
    private LinearLayout loginForm;

    private EditText registerUsernameField;
    private EditText loginUsernameField;
    private EditText registerEmailField;
    private EditText registerPasswordField;
    private EditText loginPasswordField;

    private Button switchToRegisterButton;
    private Button switchToLoginButton;
    private Button registerButton;
    private Button loginButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        userService = AppServices.getUserService();

        initializeViews();
        setupEventListeners();
    }

    private void initializeViews() {
        registerForm = findViewById(R.id.register_form);
        loginForm = findViewById(R.id.login_form);

        registerUsernameField = findViewById(R.id.register_username_field);
        loginUsernameField = findViewById(R.id.login_username_field);
        registerEmailField = findViewById(R.id.register_email_field);
        registerPasswordField = findViewById(R.id.register_password_field);
        loginPasswordField = findViewById(R.id.login_password_field);

        switchToRegisterButton = findViewById(R.id.switch_to_register_button);
        switchToLoginButton = findViewById(R.id.switch_to_login_button);
        registerButton = findViewById(R.id.register_button);
        loginButton = findViewById(R.id.login_button);
    }

    private void setupEventListeners() {
        switchToRegisterButton.setOnClickListener(v -> {
            registerForm.setVisibility(View.VISIBLE);
            loginForm.setVisibility(View.GONE);
        });

        switchToLoginButton.setOnClickListener(v -> {
            registerForm.setVisibility(View.GONE);
            loginForm.setVisibility(View.VISIBLE);
        });

        registerButton.setOnClickListener(v -> handleRegister());
        loginButton.setOnClickListener(v -> handleLogin());
    }

    private void handleRegister() {
        String username = registerUsernameField.getText().toString().trim();
        String email = registerEmailField.getText().toString().trim();
        String password = registerPasswordField.getText().toString().trim();

        RegisterRequest req = new RegisterRequest(username, email, password);

        try {
            userService.register(req);
            registerForm.setVisibility(View.GONE);
            loginForm.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            showErrorDialog(e.getMessage());
        }
    }

    private void handleLogin() {
        String usernameOrEmail = loginUsernameField.getText().toString().trim();
        String password = loginPasswordField.getText().toString().trim();

        LoginRequest req = new LoginRequest(usernameOrEmail, password);

        try {
            User loggedIn = userService.login(req);
            Intent intent = new Intent(this, DashboardActivity.class);
            intent.putExtra(DashboardActivity.EXTRA_USER_ID, loggedIn.getId());
            startActivity(intent);
            finish();
        } catch (Exception e) {
            showErrorDialog(e.getMessage());
        }
    }

    private void showErrorDialog(String message) {
        new AlertDialog.Builder(this)
                .setTitle("Failure")
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}
