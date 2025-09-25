package com.example.kafuarchives;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class terms extends AppCompatActivity {

    private CheckBox checkBoxAgree, checkBoxDisagree;
    private Button btnContinue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_terms);  // Ensure this matches the XML file name

        // Find Views
        TextView termsTextView = findViewById(R.id.termsTextView);
        checkBoxAgree = findViewById(R.id.checkboxAgree);
        checkBoxDisagree = findViewById(R.id.checkboxDisagree);
        btnContinue = findViewById(R.id.btnContinue);

        // Set Terms and Conditions text
        String termsText = "Terms and Conditions\n\n"
                + "Welcome to Kafu Archives! These Terms and Conditions outline the rules and regulations for using our mobile application. By accessing and using this app, you agree to comply with and be bound by these terms.\n\n"
                + "1. Acceptance of Terms\n"
                + "By downloading, accessing, or using Kafu Archives, you confirm that you have read, understood, and agreed to these Terms and Conditions.\n\n"
                + "2. User Responsibilities\n"
                + "- You must be at least 13 years old to use this app.\n"
                + "- You agree to use the app only for lawful purposes.\n"
                + "- You shall not modify, hack, distribute, or reverse-engineer any part of the app.\n\n"
                + "3. Intellectual Property\n"
                + "- All content in Kafu Archives is protected by copyright and other intellectual property laws.\n"
                + "- You may not reproduce, distribute, or commercially exploit any content without permission.\n\n"
                + "4. Data Privacy and Security\n"
                + "- We may collect limited user data to improve the app experience.\n"
                + "- We do not share personal data without consent.\n\n"
                + "5. Content Accuracy\n"
                + "- The materials in this app are provided for educational and informational purposes.\n"
                + "- While we strive for accuracy, we do not guarantee that all content is complete or error-free.\n\n"
                + "6. Limitation of Liability\n"
                + "- Kafu Archives is provided 'as is' without warranties.\n"
                + "- We are not liable for any direct, indirect, incidental, or consequential damages arising from the use of this app.\n\n"
                + "7. Changes to Terms\n"
                + "- We reserve the right to update or modify these terms at any time.\n"
                + "- Continued use of the app means you accept the revised terms.\n\n"
                + "8. Contact Information\n"
                + "For any questions or concerns, please contact us at: kafu.ac.ke\n\n";

        termsTextView.setText(termsText);

        // Initially disable continue button
        btnContinue.setEnabled(false);

        // Handle Agree checkbox
        checkBoxAgree.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                if (checkBoxDisagree.isChecked()) {
                    Toast.makeText(this, "Check only one box.", Toast.LENGTH_SHORT).show();
                    checkBoxAgree.setChecked(false);
                } else {
                    btnContinue.setEnabled(true);
                }
            } else {
                btnContinue.setEnabled(false);
            }
        });

        // Handle Disagree checkbox
        checkBoxDisagree.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                if (checkBoxAgree.isChecked()) {
                    Toast.makeText(this, "Check only one box.", Toast.LENGTH_SHORT).show();
                    checkBoxDisagree.setChecked(false);
                } else {
                    Toast.makeText(this, "You must accept the terms to use the app.", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(terms.this, login.class));
                    finish();
                }
            }
        });

        // Continue button logic
        btnContinue.setOnClickListener(v -> {
            SharedPreferences.Editor editor = getSharedPreferences("UserPrefs", MODE_PRIVATE).edit();
            editor.putBoolean("AcceptedTerms", true);
            editor.apply();

            Toast.makeText(this, "Terms Accepted!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(terms.this, dashboard.class));
            finish();
        });
    }
}
