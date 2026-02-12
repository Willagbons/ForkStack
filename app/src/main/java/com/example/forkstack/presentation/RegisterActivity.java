package com.example.forkstack.presentation;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.forkstack.R;
import com.example.forkstack.business.services.UserServiceImpl;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.models.User;
import com.example.forkstack.models.dtos.LoginRequest;
import com.example.forkstack.models.dtos.RegisterRequest;
import com.example.forkstack.persistence.fake.UserPersistenceStub;

public class RegisterActivity extends AppCompatActivity {
    private final UserPersistenceStub repo = new UserPersistenceStub();
    private final UserValidator validator = new UserValidator();
    private final UserServiceImpl userService = new UserServiceImpl(repo, validator);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        // Get UI elements.
        LinearLayout registerForm = findViewById(R.id.register_form);
        LinearLayout loginForm = findViewById(R.id.login_form);

        EditText registerUsernameField = findViewById(R.id.register_username_field);
        EditText loginUsernameField = findViewById(R.id.login_username_field);

        EditText registerEmailField = findViewById(R.id.register_email_field);

        EditText registerPasswordField = findViewById(R.id.register_password_field);
        EditText loginPasswordField = findViewById(R.id.login_password_field);

        Button switchToRegisterButton = findViewById(R.id.switch_to_register_button);
        Button switchToLoginButton = findViewById(R.id.switch_to_login_button);

        Button registerButton = findViewById(R.id.register_button);
        Button loginButton = findViewById(R.id.login_button);

        switchToRegisterButton.setOnClickListener(v -> {
            registerForm.setVisibility(View.VISIBLE);
            loginForm.setVisibility(View.GONE);
        });

        switchToLoginButton.setOnClickListener(v -> {
            registerForm.setVisibility(View.GONE);
            loginForm.setVisibility(View.VISIBLE);
        });

        // Set a listener on the register button.
        registerButton.setOnClickListener(v -> {
            String username = registerUsernameField.getText().toString().trim();
            String email = registerEmailField.getText().toString().trim();
            String password = registerPasswordField.getText().toString().trim();

            RegisterRequest req = new RegisterRequest(username, email, password);

            try {
                // Go to the login screen on success.
                userService.register(req);

                // Change forms upon successful registration.
                registerForm.setVisibility(View.GONE);
                loginForm.setVisibility(View.VISIBLE);
            } catch (Exception e) {
                // Show error on failure.
                new AlertDialog.Builder(this)
                        .setTitle("Failure")
                        .setMessage(e.getMessage()).show();
            }
        });

        // Set a listener on the login button.
        loginButton.setOnClickListener(v -> {
            String usernameOrEmail = loginUsernameField.getText().toString().trim();
            String password = loginPasswordField.getText().toString().trim();

            LoginRequest req = new LoginRequest(usernameOrEmail, password);

            try {
                // Login if successful.
                User loggedIn = userService.login(req);

                Intent intent = new Intent(this, DashboardActivity.class);
                //Store userId under the key USER_ID
                intent.putExtra(DashboardActivity.EXTRA_USER_ID,loggedIn.getId());
                startActivity(intent);
                finish();
            } catch (Exception e) {
                // Show error on failure.
                new AlertDialog.Builder(this)
                        .setTitle("Failure")
                        .setMessage(e.getMessage()).show();
            }
        });
    }
}
