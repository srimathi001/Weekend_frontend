package com.example.weekend;

import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;

public class PreviewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preview);

        ImageView imagePreview = findViewById(R.id.image_preview);
        VideoView videoPreview = findViewById(R.id.video_preview);
        Button retakeButton = findViewById(R.id.retake_button);
        Button saveButton = findViewById(R.id.save_button);

        Uri mediaUri = Uri.parse(getIntent().getStringExtra("media_uri"));
        boolean isPhoto = getIntent().getBooleanExtra("is_photo", true);

        if (isPhoto) {
            imagePreview.setVisibility(View.VISIBLE);
            imagePreview.setImageURI(mediaUri);
        } else {
            videoPreview.setVisibility(View.VISIBLE);
            videoPreview.setVideoURI(mediaUri);
            videoPreview.setOnPreparedListener(MediaPlayer::start);
            videoPreview.setOnCompletionListener(MediaPlayer::start); // Loop video
        }

        retakeButton.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });

        saveButton.setOnClickListener(v -> {
            Intent resultIntent = new Intent();
            resultIntent.putExtra("media_uri", mediaUri.toString());
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}