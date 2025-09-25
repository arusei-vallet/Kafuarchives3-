package com.example.kafuarchives;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class rulebook extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rulebook);

        // Rulebook Content TextView
        TextView rulebookContent = findViewById(R.id.tvRulebookContent);
        rulebookContent.setText("Welcome to the Rulebook section! Here are the guidelines and regulations you need to follow...");

        // Back Button Functionality
        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Closes the activity and goes back to the previous screen
            }
        });
    }
}
