package com.skinsync.ai.activities;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.google.android.material.button.MaterialButton;
import com.skinsync.ai.R;
import com.skinsync.ai.ai.TFLiteImageClassifier;

public class SkinAnalysisActivity extends AppCompatActivity {

    private ImageView ivSkinImage;
    private CardView resultCard;
    private TextView tvResult, tvConfidence, tvRemedies;
    private Bitmap selectedBitmap;
    private TFLiteImageClassifier classifier;

    private final ActivityResultLauncher<Intent> galleryLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri imageUri = result.getData().getData();
                    try {
                        selectedBitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
                        ivSkinImage.setImageBitmap(selectedBitmap);
                        resultCard.setVisibility(View.GONE);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });

    private final ActivityResultLauncher<Intent> cameraLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    selectedBitmap = (Bitmap) result.getData().getExtras().get("data");
                    ivSkinImage.setImageBitmap(selectedBitmap);
                    resultCard.setVisibility(View.GONE);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_skin_analysis);

        try {
            classifier = new TFLiteImageClassifier(this);
        } catch (Exception e) {
            e.printStackTrace();
        }

        ivSkinImage = findViewById(R.id.ivSkinImage);
        resultCard = findViewById(R.id.resultCard);
        tvResult = findViewById(R.id.tvResult);
        tvConfidence = findViewById(R.id.tvConfidence);
        tvRemedies = findViewById(R.id.tvRemedies);

        MaterialButton btnCamera = findViewById(R.id.btnCamera);
        MaterialButton btnGallery = findViewById(R.id.btnGallery);
        MaterialButton btnAnalyze = findViewById(R.id.btnAnalyze);

        btnCamera.setOnClickListener(v -> {
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            cameraLauncher.launch(intent);
        });

        btnGallery.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            galleryLauncher.launch(intent);
        });

        btnAnalyze.setOnClickListener(v -> {
            if (selectedBitmap != null && classifier != null) {
                TFLiteImageClassifier.Prediction prediction = classifier.predict(selectedBitmap);
                resultCard.setVisibility(View.VISIBLE);
                tvResult.setText("Detected: " + prediction.label);
                tvConfidence.setText(String.format("Confidence: %.1f%%", prediction.confidence));
                
                String remedies = "Remedies: Stay hydrated, wash face twice a day.";
                if(prediction.label.equals("Acne")) {
                    remedies = "Remedies: Use salicylic acid cleanser, avoid touching face, use oil-free moisturizer.";
                } else if(prediction.label.equals("Dry Skin")) {
                    remedies = "Remedies: Use a hydrating serum (hyaluronic acid), thick moisturizer, drink 3L water.";
                }
                tvRemedies.setText(remedies);
            } else if (selectedBitmap == null) {
                android.widget.Toast.makeText(this, "Please select or capture an image first", android.widget.Toast.LENGTH_SHORT).show();
            }
        });
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if(classifier != null) {
            classifier.close();
        }
    }
}
