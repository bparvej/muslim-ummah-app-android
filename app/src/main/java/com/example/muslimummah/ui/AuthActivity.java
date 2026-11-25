package com.example.muslimummah.ui;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.muslimummah.R;

public class AuthActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("সাইন ইন / রেজিস্টার");
        }

        EditText etEmail = findViewById(R.id.et_auth_email);
        Button btnLogin = findViewById(R.id.btn_login_submit);
        Button btnRegister = findViewById(R.id.btn_register_submit);

        if (btnLogin != null) {
            btnLogin.setOnClickListener(v -> {
                String input = etEmail.getText().toString().trim();
                if (!input.isEmpty()) {
                    Toast.makeText(this, "স্বাগতম! লগইন সফল হয়েছে।", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "ইমেইল বা ফোন নম্বর দিন!", Toast.LENGTH_SHORT).show();
                }
            });
        }

        if (btnRegister != null) {
            btnRegister.setOnClickListener(v -> {
                String input = etEmail.getText().toString().trim();
                if (!input.isEmpty()) {
                    Toast.makeText(this, "রেজিস্ট্রেশন সফল হয়েছে!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "সঠিক তথ্য প্রদান করুন!", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
