package com.skinsync.ai.activities;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.skinsync.ai.R;

public class DailyRoutineActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daily_routine);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle("Daily Routine");
        setSupportActionBar(toolbar);
        if(getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        TextView tvMorning = findViewById(R.id.tvMorningRoutine);
        TextView tvNight = findViewById(R.id.tvNightRoutine);

        tvMorning.setText("1. Gentle Cleanser\n" +
                "2. Toner\n" +
                "3. Serum (Vitamin C)\n" +
                "4. Moisturizer\n" +
                "5. Sunscreen SPF 30+");

        tvNight.setText("1. Makeup Remover\n" +
                "2. Double Cleanse\n" +
                "3. Exfoliate (2-3x/week)\n" +
                "4. Toner\n" +
                "5. Serum (Retinol)\n" +
                "6. Night Cream\n" +
                "7. Eye Cream");
    }
}
