package com.company.jifiit;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class PostRegistrationInstructionsActivity extends AppCompatActivity {

    private CountDownTimer countDownTimer;
    private TextView tvCountdown;
    private MaterialButton btnGoToLogin;
    private boolean hasRedirected = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post_registration_instructions);

        tvCountdown = findViewById(R.id.tvCountdown);
        btnGoToLogin = findViewById(R.id.btnGoToLogin);

        // Disable system Back button so user cannot return to the registration flow
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Intentionally blocked during post-registration redirect
            }
        });

        btnGoToLogin.setOnClickListener(v -> redirectToLogin());

        startRedirectTimer();
    }

    private void startRedirectTimer() {
        countDownTimer = new CountDownTimer(10000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                long secondsRemaining = (millisUntilFinished / 1000) + 1;
                tvCountdown.setText("Redirecting to login in " + secondsRemaining + " seconds...");
            }

            @Override
            public void onFinish() {
                tvCountdown.setText("Redirecting to login...");
                redirectToLogin();
            }
        }.start();
    }

    private void redirectToLogin() {
        if (hasRedirected) return;
        hasRedirected = true;

        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        Intent intent = new Intent(PostRegistrationInstructionsActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}