package com.example.kafuarchives;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import android.content.SharedPreferences;

public class login extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private FirebaseAuth mAuth;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        mAuth = FirebaseAuth.getInstance();
        sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);

        etEmail = findViewById(R.id.etemail);
        etPassword = findViewById(R.id.etpassword);
        Button loginButton = findViewById(R.id.btlogin);
        TextView registerLink = findViewById(R.id.login_reg);
        TextView forgotPassword = findViewById(R.id.forgotpassword);

        // Navigate to Register Page
        registerLink.setOnClickListener(v -> {
            Intent intent = new Intent(login.this, register.class);
            startActivity(intent);
        });

        // Login Button Click
        loginButton.setOnClickListener(v -> loginUser());

        // Handle Forgot Password Click
        forgotPassword.setOnClickListener(v -> {
            Intent intent = new Intent(login.this, passwordrecovery.class);
            startActivity(intent);
        });
    }

    private void loginUser() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Validations
        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Enter your email");
            return;
        }
        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Enter your password");
            return;
        }

        // Firebase Authentication
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser user = mAuth.getCurrentUser();
                        if (user != null) {
                            boolean hasAcceptedTerms = sharedPreferences.getBoolean("AcceptedTerms", false);

                            if (!hasAcceptedTerms) {
                                // Redirect to Terms and Conditions page
                                Intent intent = new Intent(login.this, terms.class);
                                startActivity(intent);
                            } else {
                                // Redirect to Dashboard if terms were already accepted
                                startActivity(new Intent(login.this, terms.class));
                            }
                            finish();
                        }
                    } else {
                        Toast.makeText(login.this, "Authentication Failed! " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }
}
