package com.example.project5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText editbilangan1, editbilangan2;
    public static final String EXTRA_HITUNG = "HITUNG";
    public static final String EXTRA_HASIL = "HASIL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editbilangan1 = findViewById(R.id.editbilangan1);
        editbilangan2 = findViewById(R.id.editbilangan2);
    }

    public void kali(View view) {
        int bil1 = parseIntSafe(editbilangan1.getText().toString());
        int bil2 = parseIntSafe(editbilangan2.getText().toString());
        int hasil = bil1 * bil2;
        openSecond(bil1 + "*" + bil2 + "=", hasil);
    }

    public void kurang(View view) {
        int bil1 = parseIntSafe(editbilangan1.getText().toString());
        int bil2 = parseIntSafe(editbilangan2.getText().toString());
        int hasil = bil1 - bil2;
        openSecond(bil1 + "-" + bil2 + "=", hasil);
    }

    public void tambah(View view) {
        int bil1 = parseIntSafe(editbilangan1.getText().toString());
        int bil2 = parseIntSafe(editbilangan2.getText().toString());
        int hasil = bil1 + bil2;
        openSecond(bil1 + "+" + bil2 + "=", hasil);
    }

    public void bagi(View view) {
        int bil1 = parseIntSafe(editbilangan1.getText().toString());
        int bil2 = parseIntSafe(editbilangan2.getText().toString());
        double hasilDouble = 0;
        if (bil2 != 0) {
            hasilDouble = (double) bil1 / bil2;
        }
        Intent intent = new Intent(this, SecondActivity.class);
        intent.putExtra(EXTRA_HITUNG, bil1 + "/" + bil2 + "=");
        intent.putExtra(EXTRA_HASIL, hasilDouble);
        startActivity(intent);
    }

    private void openSecond(String operasiTanpaHasil, int hasil) {
        Intent intent = new Intent(this, SecondActivity.class);
        intent.putExtra(EXTRA_HITUNG, operasiTanpaHasil);
        intent.putExtra(EXTRA_HASIL, (double) hasil);
        startActivity(intent);
    }

    private int parseIntSafe(String s) {
        if (s == null || s.trim().isEmpty()) return 0;
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}