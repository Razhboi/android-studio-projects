package com.example.cobasqllite;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private EditText etJudul, etPengarang, etTahun;
    private Button btnSimpan, btnLihat;
    private ListView lvBuku;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);

        etJudul = findViewById(R.id.etJudul);
        etPengarang = findViewById(R.id.etPengarang);
        etTahun = findViewById(R.id.etTahun);
        btnSimpan = findViewById(R.id.btnSimpan);
        btnLihat = findViewById(R.id.btnLihat);
        lvBuku = findViewById(R.id.lvBuku);

        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                simpanBuku();
            }
        });

        btnLihat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                lihatDaftarBuku();
            }
        });
    }

    private void simpanBuku() {
        String judul = etJudul.getText().toString().trim();
        String pengarang = etPengarang.getText().toString().trim();
        String tahunStr = etTahun.getText().toString().trim();

        if (judul.isEmpty() || pengarang.isEmpty() || tahunStr.isEmpty()) {
            Toast.makeText(this, "Harap isi semua field", Toast.LENGTH_SHORT).show();
            return;
        }

        int tahun = Integer.parseInt(tahunStr);
        Buku buku = new Buku(judul, pengarang, tahun);
        db.tambahBuku(buku);

        Toast.makeText(this, "Buku berhasil disimpan", Toast.LENGTH_SHORT).show();
        etJudul.setText("");
        etPengarang.setText("");
        etTahun.setText("");
    }

    private void lihatDaftarBuku() {
        List<Buku> bukuList = db.semuaBuku();
        if (bukuList.size() == 0) {
            Toast.makeText(this, "Belum ada data buku", Toast.LENGTH_SHORT).show();
            lvBuku.setVisibility(View.GONE);
            return;
        }

        String[] bukuArray = new String[bukuList.size()];
        for (int i = 0; i < bukuList.size(); i++) {
            Buku buku = bukuList.get(i);
            bukuArray[i] = "Judul: " + buku.getJudul() + "\nPengarang: " + buku.getPengarang()
                    + "\nTahun: " + buku.getTahun();
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, bukuArray);
        lvBuku.setAdapter(adapter);
        lvBuku.setVisibility(View.VISIBLE);
    }
}