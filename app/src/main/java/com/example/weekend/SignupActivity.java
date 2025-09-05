package com.example.weekend;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.activity.EdgeToEdge;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;

public class SignupActivity extends AppCompatActivity {

    private static final String TAG = "GoogleSignUp";
    private GoogleSignInClient mGoogleSignInClient;
    private ActivityResultLauncher<Intent> googleSignInLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestEmail()
                .build();

        mGoogleSignInClient = GoogleSignIn.getClient(this, gso);

        googleSignInLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    Intent data = result.getData();
                    if (data == null) {
                        Log.w(TAG, "Google sign in returned with empty intent.");
                        Toast.makeText(this, "Sign-in was cancelled.", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
                    try {
                        GoogleSignInAccount account = task.getResult(ApiException.class);
                        String userName = account.getDisplayName();
                        if (userName == null || userName.trim().isEmpty()) {
                            userName = account.getGivenName() != null && !account.getGivenName().trim().isEmpty()
                                    ? account.getGivenName()
                                    : account.getEmail();
                        }

                        Log.d(TAG, "Google Sign-In successful. User: " + userName);
                        Toast.makeText(this, "Welcome, " + (userName != null ? userName : "User"), Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(SignupActivity.this, HomeActivity.class);
                        intent.putExtra("USER_NAME", userName);
                        startActivity(intent);
                        finishAffinity();

                    } catch (ApiException e) {
                        Log.w(TAG, "Google sign in failed. StatusCode=" + e.getStatusCode(), e);
                        Toast.makeText(this, "Sign-in failed (" + e.getStatusCode() + "). Please try again.", Toast.LENGTH_SHORT).show();
                    } catch (Exception e) {
                        Log.e(TAG, "Unexpected error during Google sign in.", e);
                        Toast.makeText(this, "Unexpected error. Please try again.", Toast.LENGTH_SHORT).show();
                    }
                });

        // --- Find Views and Set Click Listeners ---
        Button btnSignup = findViewById(R.id.btn_signup);
        TextView tvLogin = findViewById(R.id.tv_login);
        LinearLayout googleSignInButton = findViewById(R.id.googleSignInButton);

        btnSignup.setOnClickListener(v -> {
            Intent intent = new Intent(SignupActivity.this, HomeActivity.class);
            startActivity(intent);
        });

        tvLogin.setOnClickListener(v -> {
            Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
            startActivity(intent);
        });

        googleSignInButton.setOnClickListener(v -> signInWithGoogle());
    }

    private void signInWithGoogle() {
        Intent signInIntent = mGoogleSignInClient.getSignInIntent();
        googleSignInLauncher.launch(signInIntent);
    }
}

