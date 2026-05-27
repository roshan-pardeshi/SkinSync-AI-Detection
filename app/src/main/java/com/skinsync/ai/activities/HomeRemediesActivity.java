package com.skinsync.ai.activities;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.skinsync.ai.R;

public class HomeRemediesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_remedies);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle("Home Remedies");
        setSupportActionBar(toolbar);
        if(getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        android.widget.LinearLayout container = findViewById(R.id.remediesContainer);
        String[] remedies = {
                "🍯 Honey Face Mask - Natural moisturizer",
                "🥒 Cucumber Slices - Reduces puffiness",
                "🍋 Lemon Juice - Brightens skin tone",
                "🌿 Aloe Vera Gel - Soothes irritation",
                "🥥 Coconut Oil - Deep moisturizing",
                "☕ Green Tea - Antioxidant rich toner"
        };

        for (String remedy : remedies) {
            addRemedyCard(container, remedy);
        }
    }

    private void addRemedyCard(android.widget.LinearLayout container, String remedy) {
        androidx.cardview.widget.CardView card = new androidx.cardview.widget.CardView(this);
        android.widget.LinearLayout.LayoutParams params = new android.widget.LinearLayout.LayoutParams(
                android.widget.LinearLayout.LayoutParams.MATCH_PARENT,
                android.widget.LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 16);
        card.setLayoutParams(params);
        card.setRadius(32);
        card.setCardBackgroundColor(getResources().getColor(R.color.cardBackground));
        card.setCardElevation(0);

        TextView tv = new TextView(this);
        tv.setPadding(40, 40, 40, 40);
        tv.setText(remedy);
        tv.setTextColor(getResources().getColor(R.color.white));
        tv.setTextSize(16);

        card.addView(tv);
        container.addView(card);
    }
}
