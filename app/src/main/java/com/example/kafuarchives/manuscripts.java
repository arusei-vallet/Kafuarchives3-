package com.example.kafuarchives;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class manuscripts extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manuscripts);

        // Find the TextView and set sample content
        TextView manuscriptsContent = findViewById(R.id.tvManuscriptsContent);
        manuscriptsContent.setText("1. Ancient Manuscript A\n\n"
                + "2. Historical Document B\n\n"
                + "3. Medieval Writing C\n\n"
                + "More manuscripts will be added...");

        // Back button functionality
        Button backButton = findViewById(R.id.btnBack);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Closes the activity and returns to the previous screen
            }
        });
    }
}
