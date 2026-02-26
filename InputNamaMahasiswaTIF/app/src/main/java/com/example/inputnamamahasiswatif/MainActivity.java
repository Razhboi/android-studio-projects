package com.example.inputnamamahasiswatif;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Patterns;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Komponen UI
    private EditText etNama, etNIM, etHp, etEmail, etAlamat;
    private Spinner spinnerAngkatan;
    private RadioGroup rgGender;
    private Button btnSubmit, btnPilihFoto, btnLihatData;
    private ImageView ivFotoProfil;

    // Untuk database
    private DatabaseHelper dbHelper;
    private Uri uriFoto; // Untuk menyimpan lokasi foto

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi database
        dbHelper = new DatabaseHelper(this);

        // Hubungkan komponen dengan layout
        inisialisasiKomponenUI();

        // Setup dropdown angkatan
        setupSpinnerAngkatan();

        // Pulihkan data jika ada (saat rotasi layar)
        pulihkanData(savedInstanceState);

        // Atur aksi ketika tombol diklik
        aturKlikTombol();
    }

    // Method untuk menghubungkan variabel dengan komponen di layout
    private void inisialisasiKomponenUI() {
        etNama = findViewById(R.id.etNama);
        etNIM = findViewById(R.id.etNIM);
        etHp = findViewById(R.id.etHp);
        etEmail = findViewById(R.id.etEmail);
        etAlamat = findViewById(R.id.etAlamat);
        rgGender = findViewById(R.id.rgGender);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnPilihFoto = findViewById(R.id.btnPilihFoto);
        btnLihatData = findViewById(R.id.btnLihatData);
        ivFotoProfil = findViewById(R.id.ivFotoProfil);
        spinnerAngkatan = findViewById(R.id.spinnerAngkatan);
    }

    // Method untuk mengisi data dropdown angkatan
    private void setupSpinnerAngkatan() {
        String[] daftarTahun = {"2024", "2023", "2022", "2021"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, daftarTahun);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAngkatan.setAdapter(adapter);
    }

    // Method untuk memulihkan data saat rotasi layar
    private void pulihkanData(Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            etNama.setText(savedInstanceState.getString("nama"));
            etNIM.setText(savedInstanceState.getString("nim"));
            etHp.setText(savedInstanceState.getString("hp"));
            etEmail.setText(savedInstanceState.getString("email"));
            etAlamat.setText(savedInstanceState.getString("alamat"));
        }
    }

    // Method untuk mengatur aksi tombol
    private void aturKlikTombol() {
        // Tombol Pilih Foto
        btnPilihFoto.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK,
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, 1);
        });

        // Tombol Submit
        btnSubmit.setOnClickListener(v -> validasiDanSimpan());

        // Tombol Lihat Data
        btnLihatData.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AnggotaListActivity.class));
        });
    }

    // Method untuk validasi dan simpan data
    private void validasiDanSimpan() {
        // Ambil nilai dari input
        String nama = etNama.getText().toString().trim();
        String nim = etNIM.getText().toString().trim();
        String angkatan = spinnerAngkatan.getSelectedItem().toString();
        String hp = etHp.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String alamat = etAlamat.getText().toString().trim();

        // Validasi input
        if (!cekInputValid(nama, nim, email)) {
            return;
        }

        // Ambil jenis kelamin yang dipilih
        String jenisKelamin = ambilJenisKelamin();

        // Tampilkan konfirmasi
        tampilkanDialogKonfirmasi(nama, nim, angkatan, jenisKelamin, hp, email, alamat);
    }

    // Method untuk validasi input
    private boolean cekInputValid(String nama, String nim, String email) {
        if (nama.isEmpty()) {
            etNama.setError("Nama tidak boleh kosong!");
            etNama.requestFocus();
            return false;
        }

        if (nim.isEmpty() || nim.length() < 8) {
            etNIM.setError("NIM harus 8 digit");
            etNIM.requestFocus();
            return false;
        }

        if (!email.isEmpty() && !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Email tidak valid");
            etEmail.requestFocus();
            return false;
        }

        return true;
    }

    // Method untuk mendapatkan jenis kelamin yang dipilih
    private String ambilJenisKelamin() {
        int idTerpilih = rgGender.getCheckedRadioButtonId();
        if (idTerpilih == R.id.rbLaki) {
            return "Laki-laki";
        } else if (idTerpilih == R.id.rbPerempuan) {
            return "Perempuan";
        }
        return "";
    }

    // Method untuk menampilkan dialog konfirmasi
    private void tampilkanDialogKonfirmasi(String nama, String nim, String angkatan,
                                           String jenisKelamin, String hp, String email, String alamat) {
        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi Data")
                .setMessage("Nama: " + nama + "\nNIM: " + nim + "\nAngkatan: " + angkatan)
                .setPositiveButton("Simpan", (dialog, which) -> simpanKeDatabase(
                        nama, nim, angkatan, jenisKelamin, hp, email, alamat))
                .setNegativeButton("Batal", null)
                .show();
    }

    // Method untuk menyimpan data ke database
    private void simpanKeDatabase(String nama, String nim, String angkatan,
                                  String jenisKelamin, String hp, String email, String alamat) {
        String pathFoto = (uriFoto != null) ? uriFoto.toString() : "";

        // Simpan ke database dan dapatkan ID
        long id = dbHelper.tambahAnggota(
                nama, nim, angkatan, jenisKelamin, hp, email, alamat, pathFoto);

        if (id != -1) {
            Toast.makeText(this, "Data tersimpan! ID: " + id, Toast.LENGTH_SHORT).show();
            resetFormulir();
        } else {
            Toast.makeText(this, "Gagal menyimpan data!", Toast.LENGTH_SHORT).show();
        }
    }

    // Method untuk mengosongkan form setelah submit
    private void resetFormulir() {
        etNama.setText("");
        etNIM.setText("");
        etHp.setText("");
        etEmail.setText("");
        etAlamat.setText("");
        rgGender.clearCheck();
        spinnerAngkatan.setSelection(0);
        ivFotoProfil.setImageResource(R.mipmap.ic_launcher);
        uriFoto = null;
    }

    // Simpan data saat rotasi layar
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("nama", etNama.getText().toString());
        outState.putString("nim", etNIM.getText().toString());
        outState.putString("hp", etHp.getText().toString());
        outState.putString("email", etEmail.getText().toString());
        outState.putString("alamat", etAlamat.getText().toString());
    }

    // Tangani hasil pemilihan foto
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            uriFoto = data.getData();
            ivFotoProfil.setImageURI(uriFoto);
        }
    }

    // Tutup koneksi database saat activity ditutup
    @Override
    protected void onDestroy() {
        dbHelper.close();
        super.onDestroy();
    }
}