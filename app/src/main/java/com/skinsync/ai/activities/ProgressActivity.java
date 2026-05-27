package com.skinsync.ai.activities;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.skinsync.ai.R;

public class ProgressActivity extends AppCompatActivity {

    private com.google.firebase.auth.FirebaseAuth mAuth;
    private com.google.firebase.firestore.FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        mAuth = com.google.firebase.auth.FirebaseAuth.getInstance();
        db = com.google.firebase.firestore.FirebaseFirestore.getInstance();

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle("Progress Tracking");
        setSupportActionBar(toolbar);
        if(getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        TextView tvScore = findViewById(R.id.tvProgressScore);
        
        if (mAuth.getCurrentUser() != null) {
            db.collection("Users").document(mAuth.getCurrentUser().getUid())
                .get().addOnSuccessListener(doc -> {
                    if (doc.exists()) {
                        Long score = doc.getLong("score");
                        tvScore.setText((score != null ? score : 100) + "%");
                    }
                });
        }
    }
}
