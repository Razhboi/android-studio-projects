package com.example.aplikasiinputnama;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editTextNama;
    private TextView textViewHasil;
    private ArrayList<String> daftarNama = new ArrayList<>(); // Untuk menyimpan daftar nama

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Hubungkan dengan komponen di layout
        editTextNama = findViewById(R.id.TxtNama);
        textViewHasil = findViewById(R.id.LblHasil);
    }

    // Method untuk tombol TampilNama
    public void TampilNama(View view) {
        String nama = editTextNama.getText().toString().trim();
        if (!nama.isEmpty()) {
            textViewHasil.setText("Nama Anda: " + nama);
            textViewHasil.setVisibility(View.VISIBLE);
        }
    }

    // Method untuk tombol DaftarNama
    public void DaftarNama(View view) {
        String nama = editTextNama.getText().toString().trim();
        if (!nama.isEmpty()) {
            daftarNama.add(nama); // Tambahkan nama ke daftar

            // Tampilkan semua nama yang terdaftar
            StringBuilder sb = new StringBuilder();
            sb.append("Daftar Nama:\n");
            for (String n : daftarNama) {
                sb.append("- ").append(n).append("\n");
            }

            textViewHasil.setText(sb.toString());
            textViewHasil.setVisibility(View.VISIBLE);
        }
    }
}