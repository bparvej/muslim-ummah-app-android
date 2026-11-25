package com.example.muslimummah.ui;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.muslimummah.R;
import com.example.muslimummah.utils.LocaleHelper;

public class OnboardingActivity extends AppCompatActivity {

    private static final int LOCATION_PERMISSION_REQ_CODE = 301;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.onAttach(newBase));
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        Button btnBn = findViewById(R.id.btn_lang_bn);
        Button btnEn = findViewById(R.id.btn_lang_en);
        Button btnContinue = findViewById(R.id.btn_continue_musafir);

        if (btnBn != null) {
            btnBn.setOnClickListener(v -> {
                LocaleHelper.setLocale(this, "bn");
                recreate();
            });
        }

        if (btnEn != null) {
            btnEn.setOnClickListener(v -> {
                LocaleHelper.setLocale(this, "en");
                recreate();
            });
        }

        if (btnContinue != null) {
            btnContinue.setOnClickListener(v -> {
                Intent intent = new Intent(OnboardingActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            });
        }

        findViewById(R.id.btn_continue_musafir).setOnClickListener(v -> {
            requestLocationPermission();
        });
    }

    private void requestLocationPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
            }, LOCATION_PERMISSION_REQ_CODE);
        } else {
            Intent intent = new Intent(OnboardingActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQ_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "লোকেশন অনুমতি প্রাপ্ত হয়েছে!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "লোকেশন অনুমতি ছাড়াই চালনা করা হচ্ছে।", Toast.LENGTH_SHORT).show();
            }
            Intent intent = new Intent(OnboardingActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        }
    }
}
