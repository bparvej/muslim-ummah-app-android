package com.bparvej.muslimummah.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.bparvej.muslimummah.R;
import com.bparvej.muslimummah.ui.components.MuslimToolbar;

public class AdhkarActivity extends AppCompatActivity {

    private int count1 = 0;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adhkar);

        MuslimToolbar.setup(this, "সকাল-সন্ধ্যার আমল ও জিকির");

        Button btn1 = findViewById(R.id.btn_count_1);
        TextView tvStatus1 = findViewById(R.id.tv_status_1);

        if (btn1 != null) {
            btn1.setOnClickListener(v -> {
                count1 = (count1 < 10) ? count1 + 1 : 0;
                btn1.setText("অবস্থান: " + count1 + "/10 (জিকির করুন)");
                if (tvStatus1 != null) {
                    if (count1 >= 10) {
                        tvStatus1.setText("১০/১০ সমাপ্ত ✓");
                    } else {
                        tvStatus1.setText(count1 + "/১০ অসমাপ্ত");
                    }
                }
            });
        }
    }
}
