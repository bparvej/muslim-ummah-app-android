package com.example.muslimummah.ui;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.muslimummah.R;
import com.example.muslimummah.ui.components.MuslimToolbar;

public class HalalBazaarActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_halal_bazaar);

        MuslimToolbar.setup(this, "হালাল বাজার");
    }
}
