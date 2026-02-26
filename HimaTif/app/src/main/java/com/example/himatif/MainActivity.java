package com.example.himatif;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText editNama, editNim, editJurusan;
    private Button btnTambah;
    private ListView listView;
    private DatabaseHelper dbHelper;
    private MahasiswaAdapter adapter;
    private ArrayList<Mahasiswa> mahasiswaList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi komponen
        editNama = findViewById(R.id.editNama);
        editNim = findViewById(R.id.editNim);
        editJurusan = findViewById(R.id.editJurusan);
        btnTambah = findViewById(R.id.btnTambah);
        listView = findViewById(R.id.listView);

        // Inisialisasi database
        dbHelper = new DatabaseHelper(this);
        mahasiswaList = new ArrayList<>();

        // Setup adapter
        adapter = new MahasiswaAdapter(this, mahasiswaList, new MahasiswaAdapter.OnDeleteClickListener() {
            @Override
            public void onDeleteClick(int position) {
                hapusMahasiswa(position);
            }
        });
        listView.setAdapter(adapter);

        // Event listener untuk tombol tambah
        btnTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tambahMahasiswa();
            }
        });

        // Load data awal
        loadMahasiswa();
    }

    private void tambahMahasiswa() {
        String nama = editNama.getText().toString().trim();
        String nim = editNim.getText().toString().trim();
        String jurusan = editJurusan.getText().toString().trim();

        if (nama.isEmpty() || nim.isEmpty() || jurusan.isEmpty()) {
            Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        Mahasiswa mahasiswa = new Mahasiswa(nama, nim, jurusan);
        long id = dbHelper.insertMahasiswa(mahasiswa);

        if (id > 0) {
            mahasiswa.setId((int) id);
            Toast.makeText(this, "Mahasiswa berhasil ditambahkan", Toast.LENGTH_SHORT).show();
            clearForm();
            loadMahasiswa();
        } else {
            Toast.makeText(this, "Gagal menambahkan mahasiswa", Toast.LENGTH_SHORT).show();
        }
    }

    private void hapusMahasiswa(int position) {
        Mahasiswa mahasiswa = mahasiswaList.get(position);
        boolean deleted = dbHelper.deleteMahasiswa(mahasiswa.getId());

        if (deleted) {
            Toast.makeText(this, "Mahasiswa berhasil dihapus", Toast.LENGTH_SHORT).show();
            loadMahasiswa();
        } else {
            Toast.makeText(this, "Gagal menghapus mahasiswa", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadMahasiswa() {
        mahasiswaList.clear();
        mahasiswaList.addAll(dbHelper.getAllMahasiswa());
        adapter.notifyDataSetChanged();
    }

    private void clearForm() {
        editNama.setText("");
        editNim.setText("");
        editJurusan.setText("");
    }
}