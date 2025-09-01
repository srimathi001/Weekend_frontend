package com.example.weekend;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import java.io.File;

public class FullscreenMediaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fullscreen_media);

        ImageView fullscreenImage = findViewById(R.id.fullscreen_image);
        VideoView fullscreenVideo = findViewById(R.id.fullscreen_video);

        String mediaPath = getIntent().getStringExtra("mediaPath");

        if (mediaPath != null) {
            File mediaFile = new File(mediaPath);
            if (mediaFile.exists()) {
                if (mediaPath.endsWith(".mp4")) {
                    // Display video
                    fullscreenVideo.setVisibility(View.VISIBLE);
                    fullscreenImage.setVisibility(View.GONE);
                    fullscreenVideo.setVideoURI(Uri.fromFile(mediaFile));
                    fullscreenVideo.start();
                } else {
                    // Display image
                    fullscreenImage.setVisibility(View.VISIBLE);
                    fullscreenVideo.setVisibility(View.GONE);
                    Glide.with(this).load(mediaFile).into(fullscreenImage);
                }
            }
        }
    }
}