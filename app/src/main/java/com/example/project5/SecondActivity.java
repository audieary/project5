package com.example.project5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class SecondActivity extends AppCompatActivity {
    private TextView textHitung, textHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        textHitung = findViewById(R.id.textHitung);
        textHasil = findViewById(R.id.textHasil);

        Intent intent = getIntent();
        String operasi = "";
        if (intent != null) {
            if (intent.hasExtra(MainActivity.EXTRA_HITUNG)) {
                operasi = intent.getStringExtra(MainActivity.EXTRA_HITUNG);
                if (operasi != null && operasi.contains("=")) {
                    int idx = operasi.indexOf("=");
                    operasi = operasi.substring(0, idx + 1);
                }
                textHitung.setText(operasi);
            }

            if (intent.hasExtra(MainActivity.EXTRA_HASIL)) {
                double hasil = intent.getDoubleExtra(MainActivity.EXTRA_HASIL, 0);
                if (operasi != null && operasi.contains("/")) {
                    DecimalFormat df = new DecimalFormat("0.##");
                    textHasil.setText(df.format(hasil));
                } else {
                    long intHasil = Math.round(hasil);
                    textHasil.setText(String.valueOf(intHasil));
                }
            }
        }
    }
}