package com.skinsync.ai.activities;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.skinsync.ai.R;

public class AITipsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_tips);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle("AI Skincare Tips");
        setSupportActionBar(toolbar);
        if(getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        android.widget.LinearLayout container = findViewById(R.id.tipsContainer);
        String[] tips = {
                "Always wear sunscreen with SPF 30+",
                "Stay hydrated - drink 8 glasses of water daily",
                "Cleanse your face twice a day",
                "Use moisturizer suitable for your skin type",
                "Get adequate sleep (7-9 hours)",
                "Eat a balanced diet rich in antioxidants",
                "Avoid touching your face frequently",
                "Remove makeup before sleeping"
        };

        for (String tip : tips) {
            addTipCard(container, tip);
        }
    }

    private void addTipCard(android.widget.LinearLayout container, String tip) {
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
        tv.setText(tip);
        tv.setTextColor(getResources().getColor(R.color.white));
        tv.setTextSize(16);

        card.addView(tv);
        container.addView(card);
    }
}
