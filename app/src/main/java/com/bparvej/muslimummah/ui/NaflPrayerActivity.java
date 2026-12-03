package com.bparvej.muslimummah.ui;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.bparvej.muslimummah.R;
import com.bparvej.muslimummah.ui.components.MuslimToolbar;

public class NaflPrayerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nafl_prayer);

        MuslimToolbar.setup(this, "নফল নামায সমূহ");
    }
}
