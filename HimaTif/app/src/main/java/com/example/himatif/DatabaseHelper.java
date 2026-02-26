package com.example.himatif;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "HimaTif.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_MAHASISWA = "mahasiswa";

    // Kolom tabel
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAMA = "nama";
    private static final String COLUMN_NIM = "nim";
    private static final String COLUMN_JURUSAN = "jurusan";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_MAHASISWA + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAMA + " TEXT NOT NULL, " +
                COLUMN_NIM + " TEXT NOT NULL UNIQUE, " +
                COLUMN_JURUSAN + " TEXT NOT NULL)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MAHASISWA);
        onCreate(db);
    }

    // Insert mahasiswa
    public long insertMahasiswa(Mahasiswa mahasiswa) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAMA, mahasiswa.getNama());
        values.put(COLUMN_NIM, mahasiswa.getNim());
        values.put(COLUMN_JURUSAN, mahasiswa.getJurusan());

        long id = db.insert(TABLE_MAHASISWA, null, values);
        db.close();
        return id;
    }

    // Get semua mahasiswa
    public ArrayList<Mahasiswa> getAllMahasiswa() {
        ArrayList<Mahasiswa> mahasiswaList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_MAHASISWA + " ORDER BY " + COLUMN_NAMA;

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Mahasiswa mahasiswa = new Mahasiswa();
                mahasiswa.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                mahasiswa.setNama(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAMA)));
                mahasiswa.setNim(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NIM)));
                mahasiswa.setJurusan(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_JURUSAN)));

                mahasiswaList.add(mahasiswa);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return mahasiswaList;
    }

    // Delete mahasiswa
    public boolean deleteMahasiswa(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_MAHASISWA, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return result > 0;
    }
}