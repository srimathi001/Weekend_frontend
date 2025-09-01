package com.example.weekend;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.video.FileOutputOptions;
import androidx.camera.video.Quality;
import androidx.camera.video.QualitySelector;
import androidx.camera.video.Recorder;
import androidx.camera.video.Recording;
import androidx.camera.video.VideoCapture;
import androidx.camera.video.VideoRecordEvent;
import androidx.camera.view.PreviewView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutionException;

public class CameraActivity extends AppCompatActivity {
    private static final int PERMISSIONS_REQUEST_CODE = 10;
    private final String[] REQUIRED_PERMISSIONS = {Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO};
    private PreviewView viewFinder;
    private ImageCapture imageCapture;
    private VideoCapture<Recorder> videoCapture;
    private Recording currentRecording;
    private RadioGroup captureModeToggle;
    private Button captureButton;
    private boolean isPhotoMode = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_camera);
        viewFinder = findViewById(R.id.viewFinder);
        captureButton = findViewById(R.id.captureButton);
        captureModeToggle = findViewById(R.id.captureModeToggle);

        if (allPermissionsGranted()) {
            startCamera();
        } else {
            ActivityCompat.requestPermissions(this, REQUIRED_PERMISSIONS, PERMISSIONS_REQUEST_CODE);
        }

        captureModeToggle.setOnCheckedChangeListener((group, checkedId) -> {
            isPhotoMode = (checkedId == R.id.photoMode);
            startCamera();
        });

        captureButton.setOnClickListener(view -> {
            if (isPhotoMode) {
                takePhoto();
            } else {
                captureVideo();
            }
        });
    }

    private void startCamera() {
        ListenableFuture<ProcessCameraProvider> cameraProviderFuture = ProcessCameraProvider.getInstance(this);

        cameraProviderFuture.addListener(() -> {
            try {
                ProcessCameraProvider cameraProvider = cameraProviderFuture.get();
                Preview preview = new Preview.Builder().build();
                preview.setSurfaceProvider(viewFinder.getSurfaceProvider());
                CameraSelector cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA;
                cameraProvider.unbindAll();

                if (isPhotoMode) {
                    imageCapture = new ImageCapture.Builder().build();
                    cameraProvider.bindToLifecycle(this, cameraSelector, preview, imageCapture);
                } else {
                    Recorder recorder = new Recorder.Builder()
                            .setQualitySelector(QualitySelector.from(Quality.HIGHEST))
                            .build();
                    videoCapture = VideoCapture.withOutput(recorder);
                    cameraProvider.bindToLifecycle(this, cameraSelector, preview, videoCapture);
                }
            } catch (ExecutionException | InterruptedException e) {
                Toast.makeText(this, "Camera initialization failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        }, ContextCompat.getMainExecutor(this));
    }

    private void takePhoto() {
        if (imageCapture == null) return;

        String name = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS", Locale.US).format(System.currentTimeMillis());
        File photoFile = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), name + ".jpg");

        ImageCapture.OutputFileOptions outputOptions = new ImageCapture.OutputFileOptions.Builder(photoFile).build();

        imageCapture.takePicture(outputOptions, ContextCompat.getMainExecutor(this), new ImageCapture.OnImageSavedCallback() {
            @Override
            public void onImageSaved(@NonNull ImageCapture.OutputFileResults outputFileResults) {
                String filePath = photoFile.getAbsolutePath();
                showFolderSelectionDialog(filePath, true);
            }
            @Override
            public void onError(@NonNull ImageCaptureException exception) {
                Toast.makeText(CameraActivity.this, "Photo capture failed: " + exception.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @SuppressLint("MissingPermission")
    private void captureVideo() {
        if (videoCapture == null) return;

        if (currentRecording != null) {
            currentRecording.stop();
            currentRecording = null;
            captureButton.setText("Capture");
            captureButton.setBackgroundColor(ContextCompat.getColor(this, com.google.android.material.R.color.design_default_color_primary));
            return;
        }

        captureButton.setText("Stop Recording");
        captureButton.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_red_light));

        String name = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS", Locale.US).format(System.currentTimeMillis());
        File videoFile = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), name + ".mp4");

        FileOutputOptions outputOptions = new FileOutputOptions.Builder(videoFile).build();

        currentRecording = videoCapture.getOutput().prepareRecording(this, outputOptions)
                .withAudioEnabled()
                .start(ContextCompat.getMainExecutor(this), videoRecordEvent -> {
                    if (videoRecordEvent instanceof VideoRecordEvent.Finalize) {
                        VideoRecordEvent.Finalize finalizeEvent = (VideoRecordEvent.Finalize) videoRecordEvent;
                        if (!finalizeEvent.hasError()) {
                            String filePath = videoFile.getAbsolutePath();
                            showFolderSelectionDialog(filePath, false);
                        } else {
                            Toast.makeText(CameraActivity.this, "Video capture failed: " + finalizeEvent.getError(), Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }

    private void showFolderSelectionDialog(String filePath, boolean isPhoto) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Save to Folder");
        // Get folders from the unified pictures directory
        File appDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        List<String> folderNames = new ArrayList<>();
        if (appDir != null && appDir.exists()) {
            File[] files = appDir.listFiles(File::isDirectory);
            if (files != null) {
                for (File file : files) folderNames.add(file.getName());
            }
        }
        folderNames.add("Create New Folder");
        String[] foldersArray = folderNames.toArray(new String[0]);
        builder.setItems(foldersArray, (dialog, which) -> {
            if (which == foldersArray.length - 1) showCreateNewFolderDialog(filePath, isPhoto);
            else moveFileToFolder(filePath, foldersArray[which], isPhoto);
        });
        builder.show();
    }

    private void showCreateNewFolderDialog(String filePath, boolean isPhoto) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Create New Folder");
        final EditText input = new EditText(this);
        input.setHint("Enter folder name");
        builder.setView(input);
        builder.setPositiveButton("Create", (dialog, which) -> {
            String newFolderName = input.getText().toString().trim();
            if (!newFolderName.isEmpty()) moveFileToFolder(filePath, newFolderName, isPhoto);
            else {
                Toast.makeText(this, "Folder name cannot be empty.", Toast.LENGTH_SHORT).show();
                showFolderSelectionDialog(filePath, isPhoto);
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> {
            dialog.cancel();
            new File(filePath).delete();
            Toast.makeText(this, "Capture cancelled.", Toast.LENGTH_SHORT).show();
            finish();
        });
        builder.show();
    }

    private void moveFileToFolder(String sourceFilePath, String folderName, boolean isPhoto) {
        File sourceFile = new File(sourceFilePath);

        // Define the destination directory under the unified pictures folder
        File destinationDir = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), folderName);
        if (!destinationDir.exists()) destinationDir.mkdirs();

        File destinationFile = new File(destinationDir, sourceFile.getName());

        try {
            // Use file channels for a more robust file move operation
            FileChannel inputChannel = new FileInputStream(sourceFile).getChannel();
            FileChannel outputChannel = new FileOutputStream(destinationFile).getChannel();
            inputChannel.transferTo(0, inputChannel.size(), outputChannel);
            inputChannel.close();
            outputChannel.close();
            sourceFile.delete(); // Delete the original file
            Toast.makeText(this, (isPhoto ? "Photo" : "Video") + " saved to " + folderName, Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "Failed to save to folder: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
        finish();
    }

    private boolean allPermissionsGranted() {
        for (String permission : REQUIRED_PERMISSIONS) {
            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSIONS_REQUEST_CODE) {
            if (allPermissionsGranted()) {
                startCamera();
            } else {
                Toast.makeText(this, "Permissions not granted by the user.", Toast.LENGTH_SHORT).show();
                finish();
            }
        }
    }
}