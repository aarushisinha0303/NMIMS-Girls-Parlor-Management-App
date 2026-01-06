package com.nmp.app;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Objects;

public class LoginActivity extends AppCompatActivity {

    EditText editTextEmail, editTextPassword;
    Button btnLogin;
    TextView textSignupRedirect;
    FirebaseAuth mAuth;
    ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // UI references
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        btnLogin = findViewById(R.id.btnLogin);
        textSignupRedirect = findViewById(R.id.textSignupRedirect);

        // Firebase auth instance
        mAuth = FirebaseAuth.getInstance();
        progressDialog = new ProgressDialog(this);

        // Handle Login button
        btnLogin.setOnClickListener(view -> loginUser());

        // Go back to role selection if user doesn't have account
        textSignupRedirect.setOnClickListener(view ->
                startActivity(new Intent(LoginActivity.this, SplashActivity.class))
        );
    }

    private void loginUser() {
        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

        // Validation
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editTextEmail.setError("Enter a valid email");
            editTextEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            editTextPassword.setError("Enter password");
            editTextPassword.requestFocus();
            return;
        }

        // Show progress
        progressDialog.setMessage("Logging in...");
        progressDialog.setCancelable(false);
        progressDialog.show();

        // Firebase login
        mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                // Get current user ID
                String uid = Objects.requireNonNull(mAuth.getCurrentUser()).getUid();

                // Fetch role from Firebase Realtime Database
                FirebaseDatabase.getInstance().getReference("Users")
                        .child(uid)
                        .get()
                        .addOnSuccessListener(snapshot -> {
                            progressDialog.dismiss();
                            if (snapshot.exists()) {
                                String role = snapshot.child("role").getValue(String.class);
                                if (role == null) {
                                    Toast.makeText(this, "User role not defined", Toast.LENGTH_SHORT).show();
                                    return;
                                }

                                // Redirect based on role
                                if ("user".equalsIgnoreCase(role)) {
                                    startActivity(new Intent(this, UserDashboardActivity.class));
                                } else if ("stylist".equalsIgnoreCase(role)) {
                                    startActivity(new Intent(this, StylistDashboardActivity.class));
                                } else {
                                    Toast.makeText(this, "Unknown role: " + role, Toast.LENGTH_SHORT).show();
                                }

                                finish();

                            } else {
                                Toast.makeText(this, "User data not found", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .addOnFailureListener(e -> {
                            progressDialog.dismiss();
                            Toast.makeText(this, "Error loading user data: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        });

            } else {
                progressDialog.dismiss();
                Toast.makeText(this, "Login failed: " + Objects.requireNonNull(task.getException()).getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
