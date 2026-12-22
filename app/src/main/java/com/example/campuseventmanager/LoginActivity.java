
package com.example.campuseventmanager;

import android.os.Bundle;
import android.widget.*;
import android.view.View;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricPrompt;
import androidx.biometric.BiometricManager;
import androidx.core.content.ContextCompat;

import java.util.concurrent.Executor;

public class LoginActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Spinner spinnerRole;
    Button btnLogin, btnFingerprint;
    TextView tvSignup;

    BiometricPrompt biometricPrompt;
    BiometricPrompt.PromptInfo promptInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        spinnerRole = findViewById(R.id.spinnerRole);
        btnLogin = findViewById(R.id.btnLogin);
        btnFingerprint = findViewById(R.id.btnFingerprint);
        tvSignup = findViewById(R.id.tvSignup);

        setupRoleSpinner();
        setupBiometric();

        // Biometric is only enabled after real backend
        // authentication and secure session setup.
        btnFingerprint.setVisibility(View.GONE);

        btnLogin.setOnClickListener(v -> login());

        tvSignup.setOnClickListener(v -> {
            startActivity(
                    new Intent(this, SignupActivity.class)
            );
        });

        btnFingerprint.setOnClickListener(
                v -> authenticateFingerprint()
        );
    }

    private void setupRoleSpinner() {

        String[] roles = {"Student", "Admin"};

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        roles
                );

        spinnerRole.setAdapter(adapter);
    }

    private void setupBiometric() {

        Executor executor =
                ContextCompat.getMainExecutor(this);

        biometricPrompt = new BiometricPrompt(
                this,
                executor,
                new BiometricPrompt.AuthenticationCallback() {

                    @Override
                    public void onAuthenticationSucceeded(
                            BiometricPrompt.AuthenticationResult result) {

                        super.onAuthenticationSucceeded(result);

                        Toast.makeText(
                                LoginActivity.this,
                                "Device authentication successful",
                                Toast.LENGTH_SHORT
                        ).show();

                        // Validate the saved backend session
                        // before opening a dashboard.
                    }

                    @Override
                    public void onAuthenticationError(
                            int errorCode, CharSequence message) {

                        super.onAuthenticationError(
                                errorCode, message
                        );

                        Toast.makeText(
                                LoginActivity.this,
                                message,
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
        );

        promptInfo = new BiometricPrompt.PromptInfo.Builder()
                .setTitle("Campus Event Manager")
                .setSubtitle("Verify your identity")
                .setAllowedAuthenticators(
                        BiometricManager.Authenticators.BIOMETRIC_STRONG |
                                BiometricManager.Authenticators.DEVICE_CREDENTIAL
                )
                .build();
    }

    private void authenticateFingerprint() {

        biometricPrompt.authenticate(promptInfo);
    }

    private void login() {

        String email =
                etEmail.getText().toString().trim();

        String password =
                etPassword.getText().toString().trim();

        if (email.isEmpty()) {
            etEmail.setError("Email is required");
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS
                .matcher(email).matches()) {

            etEmail.setError("Enter valid email");
            return;
        }

        if (password.length() < 6) {
            etPassword.setError("Minimum 6 characters");
            return;
        }

        String role =
                spinnerRole.getSelectedItem().toString();

        Toast.makeText(
                this,
                "Login form validated. Flask API integration pending.",
                Toast.LENGTH_LONG
        ).show();

        // No fake login or local password storage.
        // Dashboard opens only after successful server authentication.
    }
}
