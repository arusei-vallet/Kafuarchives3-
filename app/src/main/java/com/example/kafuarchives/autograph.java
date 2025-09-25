package com.example.kafuarchives;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class autograph extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_autograph);

        // Find the back button
        Button backButton = findViewById(R.id.btnBack);

        // Set click listener to go back to Dashboard
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(autograph.this, dashboard.class);
                startActivity(intent);
                finish(); // Close the current activity
            }
        });
    }
}
