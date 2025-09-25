package com.example.kafuarchives;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class passwordrecovery extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_passwordrecovery);

        EditText emailInput = findViewById(R.id.etEmail);
        Button resetButton = findViewById(R.id.btnResetPassword);
        Button backButton = findViewById(R.id.btnBackToLogin);

        // Handle password reset button click
        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = emailInput.getText().toString().trim();

                if (email.isEmpty()) {
                    Toast.makeText(passwordrecovery.this, "Please enter your email", Toast.LENGTH_SHORT).show();
                } else {
                    // TODO: Implement actual password recovery logic (send reset link, OTP, etc.)
                    Toast.makeText(passwordrecovery.this, "Reset link sent to: " + email, Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Navigate back to Login page
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(passwordrecovery.this, login.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
