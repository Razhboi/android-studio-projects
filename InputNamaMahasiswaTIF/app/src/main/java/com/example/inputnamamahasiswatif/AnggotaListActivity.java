package com.example.inputnamamahasiswatif;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import androidx.appcompat.app.AppCompatActivity;

public class AnggotaListActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;
    private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_anggota_list);

        dbHelper = new DatabaseHelper(this);
        listView = findViewById(R.id.listView);

        tampilkanDataAnggota();
    }

    private void tampilkanDataAnggota() {
        Cursor cursor = dbHelper.getAllAnggota();

        String[] fromColumns = {
                DatabaseHelper.COLUMN_NAMA,
                DatabaseHelper.COLUMN_NIM,
                DatabaseHelper.COLUMN_ANGKATAN
        };

        int[] toViews = {
                R.id.tvNama,
                R.id.tvNim,
                R.id.tvAngkatan
        };

        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this,
                R.layout.item_list,
                cursor,
                fromColumns,
                toViews,
                0
        );

        listView.setAdapter(adapter);
    }

    @Override
    protected void onDestroy() {
        dbHelper.close();
        super.onDestroy();
    }
}