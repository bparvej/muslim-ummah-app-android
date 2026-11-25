package com.example.muslimummah.ui;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.muslimummah.R;
import com.example.muslimummah.ui.components.MuslimToolbar;

public class FastingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fasting);

        MuslimToolbar.setup(this, "সেহরি ও ইফতার সময়সূচী");
    }
}
