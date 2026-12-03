package com.bparvej.muslimummah.ui;

import android.app.Activity;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.bparvej.muslimummah.R;
import com.bparvej.muslimummah.ui.components.MuslimToolbar;

public class RestrictedTimesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restricted_times);

        MuslimToolbar.setup((Activity) this, "নিষিদ্ধ ও মাকরূহ সময়");
    }
}
