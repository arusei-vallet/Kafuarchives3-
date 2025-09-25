package com.example.kafuarchives;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;

public class dashboard extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState); // ✅ missing in your code
        setContentView(R.layout.activity_dashboard);

        // Find ImageViews
        ImageView pastPapersImage = findViewById(R.id.imgpastpapers);
        ImageView historyImage = findViewById(R.id.imghistory);
        ImageView manuscriptsImage = findViewById(R.id.imgmanuscripts);
        ImageView biographyImage = findViewById(R.id.imgbiography);
        ImageView ruleBookImage = findViewById(R.id.imgrulebook);
        ImageView autographImage = findViewById(R.id.imgautograph);
        ImageView homeImage = findViewById(R.id.imghome);
        ImageView termsImage = findViewById(R.id.imgterms);
        ImageView profileImage = findViewById(R.id.imgprofile);

        // Set click listeners
        pastPapersImage.setOnClickListener(v -> openActivity(pastpapers.class));
        historyImage.setOnClickListener(v -> openActivity(history.class));
        manuscriptsImage.setOnClickListener(v -> openActivity(manuscripts.class));
        biographyImage.setOnClickListener(v -> openActivity(biography.class));
        ruleBookImage.setOnClickListener(v -> openActivity(rulebook.class));
        autographImage.setOnClickListener(v -> openActivity(autograph.class));

        homeImage.setOnClickListener(v -> {
            Intent intent = new Intent(dashboard.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        termsImage.setOnClickListener(v -> openActivity(terms.class));

        // ✅ Show popup menu on profile click
        profileImage.setOnClickListener(v -> {
            PopupMenu popupMenu = new PopupMenu(dashboard.this, v);
            popupMenu.getMenuInflater().inflate(R.menu.profile_menu, popupMenu.getMenu());

            popupMenu.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.action_settings) {
                    openActivity(settings.class);
                    return true;
                } else if (id == R.id.action_logout) {
                    // Handle logout
                    Toast.makeText(dashboard.this, "Logged out", Toast.LENGTH_SHORT).show();

                    // Redirect to login page
                    Intent intent = new Intent(dashboard.this, MainActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                    finish();
                    return true;
                }
                return false;
            });

            popupMenu.show();
        });
    }

    private void openActivity(Class<?> activityClass) {
        Intent intent = new Intent(dashboard.this, activityClass);
        startActivity(intent);
    }

    public void onCategoryClick(android.view.View view) {
        int id = view.getId();

        if (id == R.id.tvhistory) {
            openActivity(history.class);
        } else if (id == R.id.tvpapers) {
            openActivity(pastpapers.class);
        } else if (id == R.id.tvmanuscripts) {
            openActivity(manuscripts.class);
        } else if (id == R.id.tvbiography) {
            openActivity(biography.class);
        } else if (id == R.id.autograph) {
            openActivity(autograph.class);
        } else if (id == R.id.tvrules) {
            openActivity(rulebook.class);
        } else {
            Toast.makeText(this, "Invalid Category", Toast.LENGTH_SHORT).show();
        }
    }
}
