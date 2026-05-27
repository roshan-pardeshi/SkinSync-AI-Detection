package com.skinsync.ai.activities;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.skinsync.ai.R;

public class ComparisonActivity extends AppCompatActivity {

    private ImageView ivBefore, ivAfter;
    private TextView tvComparisonResult;
    private boolean isBeforeUpload = true;

    private final ActivityResultLauncher<Intent> galleryLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri imageUri = result.getData().getData();
                    if (isBeforeUpload) {
                        ivBefore.setImageURI(imageUri);
                    } else {
                        ivAfter.setImageURI(imageUri);
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comparison);

        ivBefore = findViewById(R.id.ivBefore);
        ivAfter = findViewById(R.id.ivAfter);
        tvComparisonResult = findViewById(R.id.tvComparisonResult);

        MaterialButton btnUploadBefore = findViewById(R.id.btnUploadBefore);
        MaterialButton btnUploadAfter = findViewById(R.id.btnUploadAfter);
        MaterialButton btnCompare = findViewById(R.id.btnCompare);

        btnUploadBefore.setOnClickListener(v -> {
            isBeforeUpload = true;
            openGallery();
        });

        btnUploadAfter.setOnClickListener(v -> {
            isBeforeUpload = false;
            openGallery();
        });

        btnCompare.setOnClickListener(v -> {
            // Mock logic for comparison
            tvComparisonResult.setVisibility(View.VISIBLE);
            tvComparisonResult.setText("Skin Improved by 35%");
        });
    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        galleryLauncher.launch(intent);
    }
}
