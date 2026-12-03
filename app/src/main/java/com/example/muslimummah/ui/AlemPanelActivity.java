package com.example.muslimummah.ui;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.muslimummah.R;
import com.example.muslimummah.ui.components.MuslimToolbar;

public class AlemPanelActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alem_panel);

        MuslimToolbar.setup(this, "আলেম প্যানেল");
    }
}
