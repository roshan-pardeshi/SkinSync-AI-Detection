package com.skinsync.ai.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.skinsync.ai.R;

public class DashboardActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private TextView tvUserName, tvSkinScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        tvUserName = findViewById(R.id.tvUserName);
        tvSkinScore = findViewById(R.id.tvSkinScore);

        CardView cardAnalysis = findViewById(R.id.cardAnalysis);
        CardView cardProfile = findViewById(R.id.cardProfile);
        CardView cardProgress = findViewById(R.id.cardProgress);
        CardView cardWater = findViewById(R.id.cardWater);
        CardView cardTips = findViewById(R.id.cardTips);
        CardView cardRemedies = findViewById(R.id.cardRemedies);
        CardView cardRoutine = findViewById(R.id.cardRoutine);
        MaterialButton btnLogout = findViewById(R.id.btnLogout);

        loadUserData();

        cardAnalysis.setOnClickListener(v -> startActivity(new Intent(this, SkinAnalysisActivity.class)));
        cardProfile.setOnClickListener(v -> startActivity(new Intent(this, SkinProfileActivity.class)));
        cardProgress.setOnClickListener(v -> startActivity(new Intent(this, ProgressActivity.class)));
        cardWater.setOnClickListener(v -> startActivity(new Intent(this, WaterReminderActivity.class)));
        cardTips.setOnClickListener(v -> startActivity(new Intent(this, AITipsActivity.class)));
        cardRemedies.setOnClickListener(v -> startActivity(new Intent(this, HomeRemediesActivity.class)));
        cardRoutine.setOnClickListener(v -> startActivity(new Intent(this, DailyRoutineActivity.class)));
        
        btnLogout.setOnClickListener(v -> {
            mAuth.signOut();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }

    private void loadUserData() {
        if(mAuth.getCurrentUser() != null) {
            String userId = mAuth.getCurrentUser().getUid();
            db.collection("Users").document(userId).get().addOnSuccessListener(documentSnapshot -> {
                if(documentSnapshot.exists()){
                    String name = documentSnapshot.getString("name");
                    Long score = documentSnapshot.getLong("score");
                    tvUserName.setText("Welcome, " + name);
                    tvSkinScore.setText("Skin Score: " + (score != null ? score : 100) + "%");
                }
            }).addOnFailureListener(e -> {
                tvUserName.setText("Welcome, User");
            });
        }
    }
}
