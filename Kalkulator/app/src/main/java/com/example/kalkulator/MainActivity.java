package com.example.kalkulator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    // Deklarasi
    EditText angka_pertama, angka_kedua;
    Button tambah, kurang, kali, bagi, bersihkan;
    TextView hasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Perbaikan typo

        // Inisialisasi elemen UI
        angka_pertama = findViewById(R.id.angka_pertama);
        angka_kedua = findViewById(R.id.angka_kedua);
        tambah = findViewById(R.id.button_tambah);
        kurang = findViewById(R.id.button_kurang);
        kali = findViewById(R.id.button_kali);
        bagi = findViewById(R.id.button_bagi);
        bersihkan = findViewById(R.id.bersihkan);
        hasil = findViewById(R.id.hasil_value);

        // Event untuk tombol tambah
        tambah.setOnClickListener(v -> hitung('+'));

        // Event untuk tombol kurang
        kurang.setOnClickListener(v -> hitung('-'));

        // Event untuk tombol kali
        kali.setOnClickListener(v -> hitung('*'));

        // Event untuk tombol bagi
        bagi.setOnClickListener(v -> hitung('/'));

        // Event untuk tombol bersihkan
        bersihkan.setOnClickListener(v -> {
            angka_pertama.setText("");
            angka_kedua.setText("");
            hasil.setText("0");
            angka_pertama.requestFocus();
        });
    }

    // Metode untuk perhitungan
    private void hitung(char operator) {
        if (angka_pertama.getText().length() > 0 && angka_kedua.getText().length() > 0) {
            double angka1 = Double.parseDouble(angka_pertama.getText().toString());
            double angka2 = Double.parseDouble(angka_kedua.getText().toString());
            double result = 0;

            switch (operator) {
                case '+':
                    result = angka1 + angka2;
                    break;
                case '-':
                    result = angka1 - angka2;
                    break;
                case '*':
                    result = angka1 * angka2;
                    break;
                case '/':
                    if (angka2 == 0) {
                        Toast.makeText(this, "Error: Tidak bisa membagi dengan nol", Toast.LENGTH_LONG).show();
                        return;
                    }
                    result = angka1 / angka2;
                    break;
            }

            // Format hasil agar lebih rapi
            hasil.setText(String.format("%.2f", result));
        } else {
            Toast.makeText(this, "Mohon masukkan Angka pertama & Kedua", Toast.LENGTH_LONG).show();
        }
    }
}
