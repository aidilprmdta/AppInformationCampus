package com.example.campuinformationapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        Button btnSelamatDatang = findViewById(R.id.btn_selamat_datang);

        btnSelamatDatang.setOnClickListener(v -> {
            Toast.makeText(WelcomeActivity.this, "Selamat Datang di Aplikasi Campus Information", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(WelcomeActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}