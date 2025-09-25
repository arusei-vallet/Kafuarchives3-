package com.example.kafuarchives;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class pastpapers extends AppCompatActivity {

    private RecyclerView recyclerView;
    private List<String> pastPapersList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pastpapers);

        recyclerView = findViewById(R.id.recyclerViewPastPapers);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Sample past papers data
        pastPapersList = new ArrayList<>();
        pastPapersList.add("SCIT PAPERS");
        pastPapersList.add("SOSCI PAPERS");
        pastPapersList.add("SOHES PAPERS");
        pastPapersList.add("SESS PAPERS");
        pastPapersList.add("SOBE PAPERS");

    }

    public void onPaperClick(String paperTitle) {
        Toast.makeText(this, "Opening " + paperTitle, Toast.LENGTH_SHORT).show();


    }
}
